var calendar;
var datepickerFormat = 'MM/DD/YYYY';

var eventStartDaterangePicker = null;

var eventEndDaterangePicker = null;

var currentSelectedCalendarEvent = "";
var currentSelectedCalendarEventID = 0;

const CALENDAR_EVENTS_DIV_ID = "eventsPanel";
const CALENDAR_EVENTS_NO_EVENT = "noUpcomingCalendarEvents";
const CALENDAR_EVENTS_STATUS_ACTIVE=1;

const CALENDAR_EVENTS_FIELD_EVENT_START_DATE_ID = "eventStartDate";
const CALENDAR_EVENTS_FIELD_EVENT_START_TIME_ID = "eventStartTime";

const CALENDAR_EVENTS_FIELD_EVENT_END_DATE_ID = "eventEndDate";
const CALENDAR_EVENTS_FIELD_EVENT_END_TIME_ID = "eventEndTime";

const CALENDAR_EVENTS_FIELD_EVENT_TOPIC_ID = "eventTopic";

function generateHoverBox(events, renderDate) {
  moment.locale(SDP_LANG);
  const DATE_FORMAT = SDP_LANG === 'en' ? 'MMMM D, YYYY' : 'D MMMM YYYY';
  const DATE_TIME_FORMAT = SDP_LANG === 'en' ? 'MMMM D, YYYY HH:mm' : 'D MMMM YYYY HH:mm';
  const filteredEvents = events.filter(event => {
    var eventStartDate = event.start;
    eventStartDate.setHours(0, 0, 0, 0);

    var eventEndDate = event.end;
    eventEndDate.setHours(0, 0, 0, 0);
    return eventStartDate <= renderDate && eventEndDate >= renderDate;
  })

  const eventsContent = [];
  for(let i = 0; i< filteredEvents.length; i++) {
    const title = filteredEvents[i].title;
    const startMoment = moment(filteredEvents[i].start);
    const endMoment = moment(filteredEvents[i].end);
    const organizer = filteredEvents[i].extendedProps.organizer;
    const location = filteredEvents[i].extendedProps.venue;
    const description = filteredEvents[i].extendedProps.topic;
    let schedule = '';
    const to = ('en'===SDP_LANG) ? "to" : "à";
    if (startMoment.format(DATE_FORMAT) === endMoment.format(DATE_FORMAT)) {
      schedule = `${startMoment.format(DATE_FORMAT)} ${startMoment.format('HH:mm')} ${to} ${endMoment.format('HH:mm')}`;
    } else {
      schedule = `${startMoment.format(DATE_TIME_FORMAT)} ${to}<br>${endMoment.format(DATE_TIME_FORMAT)}`;
    }
    let lang=filteredEvents[i].extendedProps.lang;
    let oddClass = i % 2 === 1 ? 'bg-gray-100' : '';
    let locationTranslate = ('en'===SDP_LANG) ? "Location:" : "Lieu:";
    let organizerTranslate = ('en'===SDP_LANG) ? "Organizer:" : "Organisateur:";
    let eventDescriptionTranslate = ('en'===SDP_LANG) ? "Event Description:" : "Description de l’événement:";
    let langStr="";
    if(lang && lang!=null && lang!=SDP_LANG){
      langStr=` lang='${lang}' `;
    }
    const strContent = `
      <div class='${oddClass}'>
        <div ${langStr} class='px-2 py-1 font-bold text-l bg-[#296eb3] text-white'>
          ${title}
        </div>
        <div class='px-2 pt-1'>${schedule}</div>
        <div class='px-2'>
          <span class='font-bold'>${locationTranslate} </span><span ${langStr}>${location}</span>
        </div>
        <div class='px-2'>
          <span class='font-bold'>${organizerTranslate} </span><span ${langStr}>${organizer}</span>
        </div>
        <div class='px-2'>
          <div class='font-bold'>${eventDescriptionTranslate}</div>
          <div ${langStr} class='text-wrap'>
            ${description}
          </div>
        </div>
      </div>
    `;
    eventsContent.push(strContent);
  }
  var dateStr=FullCalendar.formatDate(renderDate, {month: 'long', year: 'numeric', day:'numeric', locale: SDP_LANG});
  var ariaLabel=`${dateStr} has ${eventsContent.length} of event`;
  if(SDP_LANG!=='en') ariaLabel=`Le ${dateStr} comporte ${eventsContent.length} événements`;
  return eventsContent.length > 0 ? `
    <div class='hover-box'>
      <div class='hover-trigger'>
        <div data-count='${eventsContent.length}' role='button' tabindex=0 class='focus:outline-none w-5 h-3 fc-daygrid-event-dot-link' aria-label='${ariaLabel}'>
          <div class='h-px w-5 bg-black' aria-hidden='true'></div>
        </div>
      </div>
      <div class='hover-content' style='display:none'>
        <button
          type='button'
          class='close-button'
        >
          <span class='sr-only'>Close</span>
          <!-- Close Icon -->
          <svg
            style='height:1.5rem; width:1.5rem'
            xmlns='http://www.w3.org/2000/svg'
            fill='none'
            viewBox='1 1 24 24'
            stroke='currentColor'
            aria-hidden='true'
          >
            <path
              stroke-linecap='round'
              stroke-linejoin='round'
              stroke-width='2'
              d='M6 18L18 6M6 6l12 12'
            ></path>
          </svg>
        </button>
        
        <div class='content-wrapper' tabindex='0'>
          ${eventsContent.join('\n')}
        </div>
      </div>
    </div>` : null;
}

const CALENDAR_EVENT_INPUT_ERROR_CLASS= "flex flex-row p-2 mb-2 mt-2 text-sm text-red-800 rounded-lg bg-red-50 dark:bg-gray-800 dark:text-red-400";

jQuery(document).keydown(function(event){
  if(event.keyCode==27){
    if(!jQuery("#calendarEventAddArea").hasClass("hidden")){
      event.preventDefault();
      resetAddCalendarEventForm();
      jQuery("#calendarEventAddArea").addClass("hidden");
      jQuery('#calendarEventAdd').focus();
    }
    if(!jQuery("#deleteCalendarEventConfirmation").hasClass("hidden")){
      jQuery("#deleteCalendarEventConfirmation").addClass("hidden");
      jQuery("#"+currentSelectedCalendarEvent.id).focus();
    }
    jQuery("#rhCalendar").find("div.hover-content").each(function(idx, ele){
      ele.style.display="none";
    });
  }
});
var calendar;
jQuery(document).ready(function() {
    loginUsername = jQuery('#loginusername').data('loginusername');
    jQuery('#eventStatus').val(CALENDAR_EVENTS_STATUS_ACTIVE);    
    var eventList=[];
    var params = jQuery.extend({}, doAjax_params_default);
    
    params['url']=getResponseHubURL(baseURL) + "/calendarEvents/status/"+CALENDAR_EVENTS_STATUS_ACTIVE;
    params['async'] = false;
    doAjax(params).then(function(json) {
      if(jQuery.isArray(json) && json.length >= 0) {
        jQuery.each(json, function(i,e) {
          let eve={
            title: ('en'===SDP_LANG) ? e.eventTitleEng : e.eventTitleFrc,
            start: moment.utc(e.startTime).format("YYYY-MM-DDTHH:mm:ss"),
            end: moment.utc(e.endTime).format("YYYY-MM-DDTHH:mm:ss"),
            jurisdiction: e.requestorId,
            eventId: e.eventId,    
            extendedProps:
              {
                topic: e.eventDescription,
                organizer: e.eventOrganizer,
                venue: e.eventLocation,
                owner: e.firstName + ' ' + e.lastName,
                lang: e.locale
              }
          };
          eventList.push(eve);
        });
        calendar=getCalendarInstance(eventList);
        updateCalendar();
      }            
    }).catch(function(err) {
      console.log(params['url']);
      console.log(params);
      console.log(err);
      calendar=getCalendarInstance([]);
      updateCalendar();
    });

    
    //updateCalendarDates(calendar, CALENDAR_EVENTS_STATUS_ACTIVE);

    // force date picker value to be empty
    //jQuery('#eventStart').val('');
    //jQuery('#eventEnd').val('');

    jQuery('#addEvent_submitBtn').click(async function() {
        var title = '';
        if('en'===SDP_LANG) {
          title = jQuery('#eventTitleEng').val();
          jQuery('#eventTitleFrc').val(title);
        }
        else {
          title = jQuery('#eventTitleFrc').val();
          jQuery('#eventTitleEng').val(title)
        }
        var start = new Date(
          jQuery('#'+CALENDAR_EVENTS_FIELD_EVENT_START_DATE_ID).val() + " " +
          jQuery('#'+CALENDAR_EVENTS_FIELD_EVENT_START_TIME_ID).val()
        );
        var end = new Date(
          jQuery('#'+CALENDAR_EVENTS_FIELD_EVENT_END_DATE_ID).val() + " " + 
          jQuery('#'+CALENDAR_EVENTS_FIELD_EVENT_END_TIME_ID).val()
        );

        if(await validateCalendarEvent()){
          saveCalendarEvent(title,loginUsername,start,end);
        } else {
          showGeneralFormError();
          return false;
        }
    });

    //jQuery('.fc-daygrid-day-frame').addClass('hover:bg-gray-100');
});

function getCalendarInstance(eventList){
  var calendarEl = document.getElementById('rhCalendar');
  var calendarInst = new FullCalendar.Calendar(calendarEl, {
          locale: SDP_LANG,
          dayCellClassNames: 'hover:bg-gray-100',
          dayHeaderContent: (args) => { return moment.utc(args.date).locale(SDP_LANG).format('dd') },
          initialView: 'dayGridMonth',
          headerToolbar: {
              start: 'prev',
              center: 'title',
              end: 'next'
            },
          displayEventTime: false,
          height: 'auto',
          fixedWeekCount: false,
          firstDay : 1,
          eventDisplay: 'none',
          viewDidMount: (args) => {
            jQuery('#rhCalendar').find("button[aria-pressed='false']").each(function(){
                this.removeAttribute('aria-pressed');
            });
            jQuery('#rhCalendar').find("td.fc-day-today").each(function(idx, ele){
              ele.firstChild.style.border="0.1rem solid";
            });
            jQuery('#rhCalendar').find("td.fc-day-today a").each(function(idx, ele){              
              ele.setAttribute("aria-current", "date");
            });
            jQuery('#rhCalendar').find("h2.fc-toolbar-title").each(function(){
              this.setAttribute('aria-live', 'polite');
            });
            jQuery('#rhCalendar').find("th[role='columnheader']").each(function(idx, ele){
              ele.setAttribute('scope', 'col');
              ele.setAttribute('aria-label', ele.firstChild.firstChild.getAttribute('aria-label'));
              ele.setAttribute('abbr', ele.firstChild.firstChild.getAttribute('aria-label'));
            }); 
            jQuery("#rhCalendar").find("button.fc-prev-button").each(function(idx, ele){
              let prev=(SDP_LANG==='en'?'Previous month':'Le mois précédent');
              ele.setAttribute('title', prev);
              ele.setAttribute('aria-label', prev);
            });
            jQuery("#rhCalendar").find("button.fc-next-button").each(function(idx, ele){
              let next=(SDP_LANG==='en'?'Next month':'Le mois prochain');
              ele.setAttribute('title', next);
              ele.setAttribute('aria-label', next);
            });
            jQuery("#rhCalendar").find("th a.fc-col-header-cell-cushion").each(function(idx, ele){
              let dayName=ele.getAttribute("aria-label");
              var span1=document.createElement("span");
              span1.classList.add("sr-only");
              span1.innerText=dayName.substring(2);
              ele.append(span1);
            });
            jQuery('.content-wrapper').on('focusout', e => closeResponseHubWindow(e.target))
          },          
          
          dayCellDidMount: (args) => {
            jQuery(args.el).find("a.fc-daygrid-day-number").each(function(idx, ele){
              
              var dateStr=ele.getAttribute('aria-label').split(" ");
              
              if(SDP_LANG==='en'){
                var span1=document.createElement("span");
                span1.classList.add("sr-only");
                span1.innerText=dateStr[0];
                var span2=document.createElement("span");
                span2.classList.add("sr-only");
                span2.innerHTML="&nbsp;"+dateStr[2];
                ele.prepend(span1);                
                ele.append(span2);  
              }else{
                var span1=document.createElement("span");
                span1.classList.add("sr-only");
                span1.innerText=`${dateStr[1]} ${dateStr[2]}`;
                ele.append(span1);
              }
            });
            var events = calendar.getEvents().sort(function (a, b) {
              return a.start - b.start;
            });

            const hoverBoxContent = generateHoverBox(events, args.date);
            if (hoverBoxContent) {
              jQuery(args.el).find(".fc-daygrid-day-events").append(`<div class="flex justify-center"><hover-box html="${hoverBoxContent}" /></div>`);
            }
          },
          
          events: eventList
        });
        return calendarInst;
}

function closeResponseHubWindow(container){
  let previousEle = container.previousSibling;
  previousEle.previousSibling.click();
}

/*redirect last tab to first input for add calendar event modal*/
jQuery('#addEvent_cancelBtn').on('keydown', function (e) {
   if ((e.which === 9 && !e.shiftKey)) {
       e.preventDefault();
       jQuery('#addEvent_dismissBtn').focus();
   }
});

/*redirect first shift+tab to last input for add calendar event modal*/
jQuery('#addEvent_dismissBtn').on('keydown', function (e) {
    if ((e.which === 9 && e.shiftKey)) {
        e.preventDefault();
        jQuery('#addEvent_cancelBtn').focus();
    }
});

jQuery('#calendarEventAdd').on('click', event => {
  event.preventDefault();
  jQuery("#calendarEventAddArea").removeClass("hidden");
  if (SDP_LANG === 'en') {
    jQuery('#eventTitleEng').focus();
  } else {
    jQuery('#eventTitleFrc').focus();
  }
});

jQuery('#addEvent_cancelBtn').on('click', async event => {
  event.preventDefault();
  resetAddCalendarEventForm();
  await clearAddCalendarEventErrors();
  jQuery("#calendarEventAddArea").addClass("hidden");
  jQuery('#calendarEventAdd').focus();
});

jQuery('#addEvent_dismissBtn').on('click', async event => {
  event.preventDefault();
  resetAddCalendarEventForm();
  await clearAddCalendarEventErrors();
  jQuery("#calendarEventAddArea").addClass("hidden");
  jQuery('#calendarEventAdd').focus();
});

function resetAddCalendarEventForm(){
  jQuery("#addCalendarEventForm")[0].reset();
}

async function clearAddCalendarEventErrors() {
  await clearGeneralFormError();
  const errorSpans = jQuery("#addCalendarEventForm").find("span.error-msg");
  errorSpans.each((i, errorSpan) => {
    jQuery(errorSpan).html('');
    jQuery(errorSpan).removeClass(CALENDAR_EVENT_INPUT_ERROR_CLASS);
  });
  jQuery("#addCalendarEventForm").find("[aria-invalid]").each((i, field) => {
    jQuery(field).removeAttr('aria-invalid');
  });
}

function updateCalendarDates(calendar,status) {
  var params = jQuery.extend({}, doAjax_params_default);
  params['url']=getResponseHubURL(baseURL) + "/calendarEvents/status/"+status;
  params['async'] = false;
  doAjax(params).then(function(json) {
    if(jQuery.isArray(json) && json.length >= 0) {
      //jQuery('#'+EVENT_BUTTONS_PARENT_ID).empty();
      renderCalendarEvents(json, calendar);
      updateCalendar();
    }
  }).catch(function(err) {
    console.log(params['url']);
    console.log(params);
    console.log(err);
  });
  
}

function renderCalendarEvents(events, calendar) {
  jQuery.each(events, function(i,e) {
    renderCalendarEvent(e, calendar);
  });
}

function renderCalendarEvent(e, calendar) {
  let title = ('en'===SDP_LANG) ? e.eventTitleEng : e.eventTitleFrc;
  var eve=calendar.addEvent({
    title: title,
    start: moment.utc(e.startTime).format("YYYY-MM-DDTHH:mm:ss"),
    end: moment.utc(e.endTime).format("YYYY-MM-DDTHH:mm:ss"),
    jurisdiction: e.requestorId,
    eventId: e.eventId,    
    extendedProps:
      {
        topic: e.eventDescription,
        organizer: e.eventOrganizer,
        venue: e.eventLocation,
        owner: e.firstName + ' ' + e.lastName,
        lang: e.locale
      }
  });  
}

function updateEventPanel() {
  var currDateTime=moment();  
  var sortedEvents = calendar.getEvents().filter(e=> moment(e.end)>=currDateTime);
  sortedEvents.sort(function (a, b) {
    return a.start - b.start;
  });
  jQuery('#' + CALENDAR_EVENTS_DIV_ID).empty();
  sortedEvents.forEach((cEvent, i) => addToEventPanel(cEvent, i));
  if(sortedEvents.length === 0){
    let lanText = "";
    if('en'===SDP_LANG)
      lanText = "No Upcoming Events";
    else
      lanText = "Aucun événement à venir";
    let eventStr = "<div id=\"noUpcomingCalendarEvents\" class=\"p-2 flex justify-between\">";
    eventStr += "<p class=\"px-1 text-sm font-semibold\">"+lanText+"</p>";
    eventStr += "</div>";
    jQuery('#'+CALENDAR_EVENTS_DIV_ID).append(eventStr);
  }
  if(sortedEvents.length >= 1){
    jQuery('#'+CALENDAR_EVENTS_NO_EVENT).addClass("hidden");
  }
  if(sortedEvents.length <= 3)
    jQuery('#'+CALENDAR_EVENTS_DIV_ID).addClass("border-2 border-solid border-gray-400");
  if(sortedEvents.length > 3){
    jQuery('#'+CALENDAR_EVENTS_DIV_ID).addClass("border-2 border-solid border-gray-400");
    jQuery('#' + CALENDAR_EVENTS_DIV_ID).css("overflow-y", "auto");
    let eventDivHeight=document.getElementById("event0").clientHeight+20;
    jQuery('#' + CALENDAR_EVENTS_DIV_ID).css("height", eventDivHeight*3+"px");
  }
  jQuery("#calendarEventAdd").focus();
}

function addToEventPanel(calendarEvent, i) {  
  var startTime = moment(calendarEvent.start).format("MMMM D, YYYY HH:mm z");
  var endTime = moment(calendarEvent.end).format("MMMM D, YYYY HH:mm z");
  var title = calendarEvent.title;
  var topic = calendarEvent.extendedProps.topic;
  var organizer = calendarEvent.extendedProps.organizer;
  var venue = calendarEvent.extendedProps.venue;
  var owner = calendarEvent.extendedProps.owner;
  let jurisdiction = calendarEvent.extendedProps.jurisdiction;
  let id = calendarEvent.extendedProps.eventId;
  let lang=calendarEvent.extendedProps.lang;
  let ariaLabel = ('en'===SDP_LANG) ? "Delete Upcoming Event: " + title : "Supprimer l’événement à venir: " + title;
  let langStr="";
  if(lang && lang!=null && lang!=SDP_LANG){
    langStr=` lang='${lang}' `;
  }
  //var timezone = new Date().toLocaleTimeString(undefined, {timeZoneName:'short'}).split(' ')[2];
  var timezone = getLocalTimeZone();

  var eventStr = "<div id=\"event"+i +"\" class=\"p-2 mt-1 mb-3 flex justify-between\"><div>";
  eventStr += "<p class=\"text-xs font-semibold mb-1\">" + startTime + " - " + endTime + " " + timezone + "</p>";
  eventStr += "<p "+langStr+ " class=\"text-sm font-semibold\">" + title + "</p>";
  eventStr += "<p "+langStr+ " class=\"text-xs mt-1\">" + topic
    + "<span "+langStr+ " class=\"text-gray-400 mx-.5\"> &bull; </span>" + organizer
    + "<span "+langStr+ " class=\"text-gray-400 mx-.5\"> &bull; </span>" + venue + "</p>"
    + "<p class=\"text-xs mt-1\">" + owner + "</p></div>";

  if(jurisdiction == crid || isAdmin){
    eventStr += "<button id=\"deleteCalendarEvent-" + jurisdiction + "-" + id + "\" onclick=\"openDeleteCalendarEvent(this)\"";
    eventStr += "aria-label=\"" + ariaLabel + "\"";
    eventStr += "class=\"ml-1 mr-1 h-4 w-4 my-auto text-gray-500 hover:text-red-700 flex flex-row text-gray-500 hover:text-red-700\">";
    eventStr += "<svg aria-hidden=\"true\" class=\"-ml-1 mr-1 h-4 w-4 my-auto\" fill=\"currentColor\"";
    eventStr += "viewBox=\"0 0 512 512\" xmlns=\"http://www.w3.org/2000/svg\">";
    eventStr += "<path clip-rule=\"evenodd\"";
    eventStr += "d=\"M0 84V56c0-13.3 10.7-24 24-24h112l9.4-18.7c4-8.2 12.3-13.3 21.4-13.3h114.3c9.1 0 17.4 5.1 21.5 13.3L312 32h112c13.3 0 24 10.7 24 24v28c0 6.6-5.4 12-12 12H12C5.4 96 0 90.6 0 84zm415.2 56.7L394.8 467c-1.6 25.3-22.6 45-47.9 45H101.1c-25.3 0-46.3-19.7-47.9-45L32.8 140.7c-.4-6.9 5.1-12.7 12-12.7h358.5c6.8 0 12.3 5.8 11.9 12.7z\"";
    eventStr += "fill-rule=\"evenodd\"></path>";
    eventStr += "</svg></button>";
  }
  //eventStr += "<div class=\"form-check form-switch self-start scale-90\"><label class=\"relative inline-flex items-center cursor-pointer\"><input type=\"checkbox\" class=\"sr-only peer\"><div class=\"w-11 h-6 bg-gray-400 peer-focus:outline-none peer-focus:ring-4 peer-focus:ring-blue-300 dark:peer-focus:ring-blue-800 rounded-full peer dark:bg-gray-700 peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-gray-300 after:border after:rounded-full after:h-5 after:w-5 after:transition-all dark:border-gray-600 peer-checked:bg-green-700\"></div></label></div></div>"

  jQuery('#'+CALENDAR_EVENTS_DIV_ID).append(eventStr);
}

function openDeleteCalendarEvent(button){
 currentSelectedCalendarEvent = button;
 populateDeleteCalendarEvent(button);
 jQuery("#deleteCalendarEventConfirmation").removeClass("hidden");
 //jQuery("#selectedCalendarEvent").focus();
 jQuery("#deleteCalendarEventConfirmation").focus();
}

function populateDeleteCalendarEvent(button){
  let text = "";
  let calendarEventID = currentSelectedCalendarEvent.id.split("-")[2];
  let currentCalendarEvent = calendar.getEvents().filter(e=> e.extendedProps.eventId==calendarEventID)[0]._def;
  currentSelectedCalendarEventID = calendarEventID;
  let fixedEng = ["Duration: ","Title: ","Event Topic: ","Event Owner: "];
  let fixedFrc = ["Durée : ","Titre : ","Sujet de l’événement : ","Propriétaire de l’événement : "];
  let div = button.parentElement.firstChild;
  for(let i = 0; i < div.children.length; i++){
    if('en'===SDP_LANG){
      if(i === 2)
        text += fixedEng[i] + currentCalendarEvent.extendedProps.topic + "\n";
      else
        text += fixedEng[i] + div.children[i].innerText + "\n";
    }else{
      if(i === 2)
        text += fixedFrc[i] + currentCalendarEvent.extendedProps.topic + "\n";
      else
        text += fixedFrc[i] + div.children[i].innerText + "\n";
    }
  }
  jQuery("#selectedCalendarEvent").val(text);  
  document.getElementById("event-desc").innerText=text;  
}

/*redirect last tab to first input for delete calendar event modal*/
jQuery('#deleteCalendarEvent_cancelBtn').on('keydown', function (e) {
   if ((e.which === 9 && !e.shiftKey)) {
       e.preventDefault();
       jQuery('#deleteCalendarEvent_dismissBtn').focus();
   }
});

/*redirect first shift+tab to last input for delete calendar event modal*/
jQuery('#deleteCalendarEvent_dismissBtn').on('keydown', function (e) {
    if ((e.which === 9 && e.shiftKey)) {
        e.preventDefault();
        jQuery('#deleteCalendarEvent_cancelBtn').focus();
    }
});

jQuery('#deleteCalendarEvent_cancelBtn').on('click', event => {
  jQuery("#deleteCalendarEventConfirmation").addClass("hidden");
  jQuery("#"+currentSelectedCalendarEvent.id).focus();
});

jQuery('#deleteCalendarEvent_dismissBtn').on('click', event => {
  jQuery("#deleteCalendarEventConfirmation").addClass("hidden");
  jQuery("#"+currentSelectedCalendarEvent.id).focus();
});

jQuery('#deleteCalendarEvent_confirmBtn').on('click', event => {
  deleteCalendarEvent();
  jQuery("#deleteCalendarEventConfirmation").addClass("hidden");
});

function deleteCalendarEvent(){
  let id = currentSelectedCalendarEvent.id;
  let split = currentSelectedCalendarEvent.id.split("-");
  let calendarEventID = split[2];
  let token = jQuery('#_csrf').val();

  jQuery.ajax({
    url: baseURL + "/calendarEvents/" + calendarEventID,
    type: "delete",
    async: true,
    beforeSend: function (xhr) {
      xhr.setRequestHeader('X-CSRF-Token', token);
    },
    success: function(data) {
        console.log("Deleted calendar event");
        currentSelectedCalendarEvent = "";
        calendar.getEvents().filter(e=> e.extendedProps.eventId==currentSelectedCalendarEventID)[0].remove();
        jQuery("#"+id).parent().remove();
        updateCalendar();
    },
    error: function(e) {
        console.log("ERROR : ", e);
    },
  });
}

function getDates (from, to) {

    var daysArr = [from];
    var tempDate = from;

    while (tempDate < to) {
        tempDate.setUTCDate(tempDate.getUTCDate() + 1);
        daysArr.push(new Date(tempDate));
    }

    return daysArr;
}

function saveCalendarEvent(title,loginUsername,start,end) {
    var form_data = jQuery('#addCalendarEventForm').serialize();
    jQuery.ajax({
        url: getResponseHubURL(baseURL) + "/calendarEventCreate",
        type: "post",
        data: form_data,
        dataType: "json",
        processData: false,
        async: true,
        beforeSend: function (xhr) {
          xhr.setRequestHeader('X-CSRF-Token', jQuery('#_csrf').val());
        },
        statusCode: {
          406: async function(xhr) {
            await processCalendarFieldErrors(
                jQuery.parseJSON(xhr.responseText)
            );
          }
        },
    }).done(function (data) {
          const objon = jQuery.parseJSON(JSON.stringify(data));
          if (objon !== undefined) {
            //processEventFolders(objon);
            resetAddCalendarEventForm();
            jQuery("#calendarEventAddArea").addClass("hidden");
            var addedEvent = calendar.addEvent({
                title: title,
                start: start,
                end: end,
                jurisdiction: crid,
                eventId: objon.eventId,
                extendedProps:
                  {
                    topic: objon.eventTopic,
                    organizer: objon.eventOrganizer,
                    venue: objon.eventLocation,
                    owner: loginUsername
                  }
            });
            updateCalendar();            
           }
      })
      .fail(function (xhr) {
          if(isNumber(xhr.status) && xhr.status == 406);
          else console.log("Failure! Please contact your System Administrator.");
      });
}

function updateCalendar() {
  calendar.destroy();
  calendar.render();
  calendar.setOption('locale', SDP_LANG);
  updateEventPanel();
}

function getTimeDifference() {
    var offset = new Date().getTimezoneOffset(), o = Math.abs(offset);
    return (offset < 0 ? "+" : "-") + ("00" + Math.floor(o / 60)).slice(-2) + ":" + ("00" + (o % 60)).slice(-2);
}

function getLocalTimeZone() {
  var timezone = '';
  var ianaZone = Intl.DateTimeFormat().resolvedOptions().timeZone;
  var timeDifference = getTimeDifference();
  var tzId = ianaZone+timeDifference;
  if(timeZoneMap.has(tzId))
    timezone = timeZoneMap.get(tzId);
  else
    timezone = timeZoneMap.get('UTC') + timeDifference;
  return timezone;
}

function displayCalendarFieldError(fieldError) {
  if(fieldError.fieldName) {
    const label = jQuery('#' + fieldError.fieldName).closest('form').find("label[for='" + fieldError.fieldName + "']");
    const errorSpan = label?.find('span.error-msg');
    errorSpan?.children("span:first").remove();
    errorSpan?.removeClass(CALENDAR_EVENT_INPUT_ERROR_CLASS);
    errorSpan?.addClass(CALENDAR_EVENT_INPUT_ERROR_CLASS);
    errorSpan?.append('<span class="font-medium">' + fieldError.message + '</span>');
    jQuery('#' + fieldError.fieldName).removeAttr('aria-invalid');
    if(fieldError.defaultMessage !== 'NotBlank' &&
        fieldError.defaultMessage !== 'NotNull' &&
        fieldError.defaultMessage !== 'NotEmpty') {
      jQuery('#' + fieldError.fieldName).attr('aria-invalid', 'true');
    }
  }
}

function showGeneralFormError() {
  const msg = SDP_LANG === "fr" ? "Veuillez corriger toutes les erreurs avant de pouvoir ajouter un événement": "Please fix all errors before you may Add Event";
  jQuery("#addCalendarEventForm-error").text(msg);
  jQuery("#addCalendarEventForm-error").removeClass('hidden');
  jQuery("#addCalendarEventForm-error").addClass('flex');
}

async function clearGeneralFormError() {
  jQuery("#addCalendarEventForm-error").text('');
  jQuery("#addCalendarEventForm-error").addClass('hidden');
  jQuery("#addCalendarEventForm-error").removeClass('flex');
  await delay(100);
}

async function processCalendarFieldErrors(fieldErrors) {
  if (Object.keys(fieldErrors).length > 0) {
    showGeneralFormError()
    Object.keys(fieldErrors).forEach(id => {
      const errors = fieldErrors[id];
      const requiredError = errors.find(err => err.defaultMessage === 'NotBlank'
        || err.defaultMessage === 'NotNull'
        || err.defaultMessage === 'NotEmpty');
      if (requiredError) {
        displayCalendarFieldError(requiredError);
      } else {
        displayCalendarFieldError(errors[0]);
      }
    });
  } else {
    await clearGeneralFormError();
  }
}

const dateRegex = /^(0[1-9]|1[0-2])\/(0[1-9]|[12][0-9]|3[01])\/(\d{4})$/;
const timeRegex = /^([01][0-9]|2[0-3]):([0-5][0-9])$/;

async function validateCalendarEvent() {
  await clearAddCalendarEventErrors();
  let validationFailed = false;
  
  let eventTitle;
  if('en'===SDP_LANG) {
    eventTitle = jQuery('#eventTitleEng').val();
    jQuery('#eventTitleFrc').val(eventTitle);
  }
  else {
    eventTitle = jQuery('#eventTitleFrc').val();
    jQuery('#eventTitleEng').val(eventTitle);
  }
  if (eventTitle.trim() === "") {
    let msg = SDP_LANG === 'en' ? "Event Title is required" : "Le titre de l'événement est obligatoire";
    displayCalendarFieldError({fieldName: 'eventTitleEng', defaultMessage: 'NotBlank', message: msg})
    displayCalendarFieldError({fieldName: 'eventTitleFrc', defaultMessage: 'NotBlank', message: msg})
    validationFailed = true;
  }

  if(jQuery('#eventLocation').val().trim() === "") {
    let msg = SDP_LANG === 'en' ? "Event Location is required" : "Le lieu de l'événement est requis";
    displayCalendarFieldError({fieldName: 'eventLocation', defaultMessage: 'NotBlank', message: msg})
    validationFailed = true;
  }

  if(jQuery('#eventOrganizer').val().trim() === "") {
    let msg = SDP_LANG === 'en' ? "Event Organizer is required" : "L'organisateur de l'événement est requis";
    displayCalendarFieldError({fieldName: 'eventOrganizer', defaultMessage: 'NotBlank', message: msg})
    validationFailed = true;
  }

  if(jQuery('#eventStartDate').val().trim() === "") {
    let msg = SDP_LANG === 'en' ? "Event Start Date is required" : "La date de début est requise";
    displayCalendarFieldError({fieldName: 'eventStartDate', defaultMessage: 'NotBlank', message: msg})
    validationFailed = true;
  }

  if(jQuery('#eventEndDate').val().trim() === "") {
    let msg = SDP_LANG === 'en' ? "Event End Date is required" : "La date de fin est requise";
    displayCalendarFieldError({fieldName: 'eventEndDate', defaultMessage: 'NotBlank', message: msg})
    validationFailed = true;
  }

  if(jQuery('#eventTopic').val().trim() === "") {
    let msg = SDP_LANG === 'en' ? "Event Description is required" : "La description de l'événement est obligatoire";
    displayCalendarFieldError({fieldName: 'eventTopic', defaultMessage: 'NotBlank', message: msg})
    validationFailed = true;
  }

  if (jQuery("#eventStartDate").val().trim() !== '' && !dateRegex.test(jQuery("#eventStartDate").val())) {
    const msg = ('en' === SDP_LANG) ? "Invalid date format" : "Format de date invalide.";
    displayCalendarFieldError({fieldName: 'eventStartDate', message: msg});
    validationFailed = true;
  }

  if (jQuery("#eventEndDate").val().trim() !== '' && !dateRegex.test(jQuery("#eventEndDate").val())) {
    const msg = ('en' === SDP_LANG) ? "Invalid date format" : "Format de date invalide.";
    displayCalendarFieldError({fieldName: 'eventEndDate', message: msg});
    validationFailed = true;
  }

  
  let start = jQuery("#eventStartDate").val().trim() + " " + jQuery("#eventStartTime").val();
  let end = jQuery("#eventEndDate").val().trim() + " " + jQuery("#eventEndTime").val();

  let startDate = new Date(start);
  let endDate   = new Date(end);
  if (start.trim().length > 0 && end.trim().length>0 && startDate >= endDate) {
    if (jQuery("#eventStartDate").val().trim() === jQuery("#eventEndDate").val().trim()) {
      let msg = ('en'===SDP_LANG) ? "End time cannot be before or exactly at the start time." : "L'heure de fin ne peut pas être antérieure ou exactement à l'heure de début.";
      displayCalendarFieldError({fieldName: 'eventEndTime', message: msg});
    } else {
      let msg = ('en'===SDP_LANG) ? "End date cannot be before or exactly at the start date." : "La date de fin ne peut pas être antérieure ou exactement à la date de début.";
      displayCalendarFieldError({fieldName: 'eventEndDate', message: msg});
    }
    if (jQuery("#eventStartDate").val().trim() === jQuery("#eventEndDate").val().trim()) {
      let msg = ('en'===SDP_LANG) ? "Start time cannot be after or exactly at the end time." : "L'heure de début ne peut pas être postérieure ou exactement à l'heure de fin.";
      displayCalendarFieldError({fieldName: 'eventStartTime', message: msg});
    } else {
      let msg = ('en'===SDP_LANG) ? "Start date cannot be after or exactly at the end date." : "La date de début ne peut pas être postérieure ou exactement à la date de fin.";
      displayCalendarFieldError({fieldName: 'eventStartDate', message: msg});
    }
    validationFailed = true;
  }
  return !validationFailed;
}
