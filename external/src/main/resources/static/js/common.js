//sdp lang
var SDP_LANG = jQuery('html').attr('lang');

var TABLE_ID = "";

var baseURL = window.location.href.split('?')[0];

//high charts locale messages
var totalShippedTitle = "";
var nationalEmergencyStrategicStockpile = "";
var totalShippedYaxis = "";
var totalShippedUnits = "";

var drawHighcharts = false;
	
var bulkProcurement = "";
var requestForAssistance = "";
var donations = "";

var productTypeFilter = "";

//datatable constants
var CATEGORY_COLUMN_INDEX = 3;
var thousandsSeparator = (SDP_LANG == "fr" ? "\u00A0" : ",");
var topTableInputId = '#filter_global';	

// filter json data
function filterDataByPropertyNameAndValue(data, propertyName, key, val) {
    var filteredItems = [];
    jQuery.each(data, function(index, item) {
        if (item[propertyName][key] == val) {
            filteredItems.push(item);
        }
    });
    console.log("filterDataByPropertyNameAndValue filteredItems=>" + JSON.stringify(filteredItems));
    return filteredItems;
}

// data is two-dimension
function filterDataByPropertyName(data, propertyName) {
    var filteredItems = [];
    jQuery.each(data, function(index, item) {
        jQuery.each(item, function(index2, itemElements) {
            console.log("itemElements is " + JSON.stringify(itemElements));
            var element = itemElements[propertyName];
            if (hasTruthyValue(element) && hasTruthyValue(element)) {
                filteredItems.push(element);
            }
        })
    });
    console.log("filterDataByPropertyName filteredItems=>" + JSON.stringify(filteredItems));
    console.log("before unique " + filteredItems.length);
    if (hasTruthyValue(filteredItems)) {
        var unqiue = uniqueArrayElements(filteredItems, "code");
        // sort the array by their description values
        unqiue.sort(function(a, b) {
            return a.description.localeCompare(b.description);
        });
        console.log("after sortedUnqiue " + unqiue.length);
        return unqiue;
    } else {
        return filteredItems;
    }
}

// unique array elements by comparing the specified property
function uniqueArrayElements(arr, propertyName) {
    var uniqueValues = [],
        unique = [];
    jQuery.each(arr, function(index, element) {
        if (jQuery.inArray(element[propertyName], uniqueValues) == -1) {
            uniqueValues.push(element[propertyName]);
            unique.push(element);
        }
    });
    return unique;
}

function hasTruthyValue(value) {
    return (typeof value !== 'undefined' && value);
}

function isEmptyValue(value) {
    return (value == null || value === '');
}

function removeEmptySpaces(str) {
    return str.split(' ').join('');
}

// clear all children input/select fields value
function clearChildrenElementsValue(containerId) {
    jQuery("#" + containerId).find("input, select").each(function() {
        var myTag = jQuery(this).prop('tagName');
        // console.log(myTag);
        var myType = jQuery(this).prop('type');
        clearElementValue(jQuery(this), myTag, myType);
    })
}

function clearElementValue(el, myTag, myType) {
    switch (myTag) {
        case "SELECT":
            el.find(":selected").prop("selected", false)

        case "INPUT":
            // console.log(myType);
            if (myType == "radio" || myType == "checkbox") {
                el.prop('checked', false);
            }
            if (myType == "text" || myType == "number" || myType == "tel" || myType == "email") {
                el.val('');
            }
    }
}

function clearElementsContent(elIds) {
    console.log("clear " + elIds + " content");
    for (i = 0; i < elIds.length; i++) {
        jQuery("#" + elIds[i]).html('');
    }
}

function disableChildrenElements(containerId) {
    jQuery('#' + containerId).find("input, select, button").each(function() {
        jQuery(this).attr("disabled", "disabled");
    })
}

function enableChildrenElements(containerId) {
    jQuery('#' + containerId).find("input, select, button").each(function() {
        jQuery(this).removeAttr("disabled");
    })
}

function disableElements(elIds) {
     jQuery.each(elIds, function(index, elId) {
    	jQuery('#' + elId).attr("disabled", "disabled");
     })
}

function enableElements(elIds) {
     jQuery.each(elIds, function(index, elId) {
    	jQuery('#' + elId).removeAttr("disabled");
     })
}

function toggleElement(elId, show) {
    if (show)
        jQuery('#' + elId).removeClass('hidden');
    else
        jQuery('#' + elId).addClass('hidden');
}

// Update aria label attribute for table control buttons without updating row number
function getUpdatedControlLabel(t, label) {
    var currentLabel = t.attr('aria-label');
    var updatedLabel = label;
    if (currentLabel != undefined) updatedLabel += currentLabel.substr(currentLabel.indexOf(','));
    return updatedLabel;
}

function expandIcon(dataTablesId) {
  var titleText=jQuery("#" + dataTablesId).dataTable().fnSettings().oLanguage.svgExpandTitle ?? (SDP_LANG == "fr" ? "Développer la rangée" : "expand row");
  const pathElement='<path fill="currentColor"'
      +' d="M416 208H272V64c0-17.67-14.33-32-32-32h-32c-17.67 0-32 14.33-32 32v144H32c-17.67 0-32 14.33-32 32v32c0 17.67 14.33 32 32 32h144v144c0 17.67 14.33 32 32 32h32c17.67 0 32-14.33 32-32V304h144c17.67 0 32-14.33 32-32v-32c0-17.67-14.33-32-32-32z"'
      +'>'
      +'</path>';
  var titleElement='<title>'
      +titleText
      +'</title>';
  var svgElement = '<svg focusable="false"'
      +' role="img"'
      +' xmlns="http://www.w3.org/2000/svg"'
      +' viewBox="0 0 448 512"'
      +' class="h-3 w-3 m-0.5 text-white"'
      +'>'
      +titleElement
      +pathElement
      +'</svg>';
   var aElement='<a aria-expanded="false"'
      +' role="button"'
      +' class="toggle-row inline-flex items-center p-1 border border-transparent rounded-full shadow-sm text-white bg-green-600 hover:bg-green-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-600 transition ease-in-out"'
      +'>'
      +svgElement
      +'</a>';
  return aElement;
}

function updateExpandOrCollapseTitleText(dataTableId, svg, expanded) {
  var il=jQuery("#" + dataTableId).dataTable().fnSettings().oLanguage;
  var eTitle = svg.children(":first");
  if(expanded)
    eTitle.text(il.svgCollapseTitle);
  else 
    eTitle.text(il.svgExpandTitle);
}

function rowExpandOrCollapse(tbody, dataTable) {
  var tr = tbody.closest('tr');
  var row = dataTable.row(tr);
  var $btn = tr.find(".toggle-row");
  var $svg = $btn.find('svg');

	// If row details are expanded, we should show the red "Collapse" button
	// DataTable Responsive shows/hides the row details after this check is executed,
	// so we are checking for the opposite value of what is expected
  if (!row.child.isShown()) {
    $btn.attr('aria-expanded', 'true');
    updateExpandOrCollapseTitleText(dataTable.tables().nodes().to$().attr('id'), $svg, true);
	// Update the aria-label attribute for the td.control element
    $btn.attr('aria-label', getUpdatedControlLabel($btn, messageButtonCollapserow+' '+messageButtonRow+' '+ (row.index()+1)));
	
	// Update button style
	$btn.removeClass('bg-green-600 hover:bg-green-700 focus:ring-green-600')
	    .addClass('bg-red-600 hover:bg-red-700 focus:ring-red-600');
	$svg.addClass('transform rotate-45');
  }
	// otherwise, we should show the green "Expand" button
  else {
    $btn.attr('aria-expanded', 'false');
    updateExpandOrCollapseTitleText(dataTable.tables().nodes().to$().attr('id'), $svg, false);
	// Update the aria-label attribute for the td.control element
	$btn.attr('aria-label', getUpdatedControlLabel($btn, messageButtonExpandrow+' '+messageButtonRow+' '+ (row.index()+1)));
	
	// Update button style
	$btn.removeClass('bg-red-600 hover:bg-red-700 focus:ring-red-600')
	    .addClass('bg-green-600 hover:bg-green-700 focus:ring-green-600')
	
	$svg.removeClass('transform rotate-45');
  }
}

function booleanToYesOrNo(value) {
  var v = jQuery('#lbl_no').data("lbl_no");
  if( value ) {
    v = jQuery('#lbl_yes').data("lbl_yes");
    }
  return v;
}

function yNToYesOrNo(value) {
  var v = jQuery('#lbl_no').data("lbl_no");
  if( "Y" === value ) {
    v = jQuery('#lbl_yes').data("lbl_yes");
    }
  return v;
}

 // Handle escape key
  document.onkeydown = function (evt) {
    evt = evt || window.event;
    var isEscape = false;
    if ("key" in evt) {
      isEscape = (evt.key === "Escape" || evt.key === "Esc");
    } else {
      isEscape = (evt.keyCode === 27);
    }

    // If the ESC button is pressed, hide all the flyout menus.
    var targetRole = jQuery(evt.target).attr('role');
    var targetType = jQuery(evt.target).attr('type');
    if (isEscape && (typeof targetType !== 'undefined' && targetType !== false && 'button'=== targetType)) {
      flyoutOnly();
      jQuery(evt.target).focus();
    }
    if (isEscape && (typeof targetRole !== 'undefined' && targetRole !== false && 'menuitem'=== targetRole)) {
      flyoutOnly();
      var btnFlyout = jQuery(evt.target).closest('div.flyout').siblings(":last");
      btnFlyout.focus();
    }
    if (isEscape && (typeof targetRole !== 'undefined' && targetRole !== false && 'option' === targetRole)) {
      flyoutOnly();
      jQuery('#requestorsBtn').focus();
    }
  };

  function clickMenuItem(a) {
    var relativeLink = generateMenuURL(jQuery(a).attr('href'));
    jQuery(a).attr('href', relativeLink);
    return true;
  }
  
  function viewRequestorData(requestorId, requestorName){
    jQuery('#current_requestor_id').data("current_requestor_id", requestorId);

	  window.location.href = generateMenuURL(baseURL);

    //jQuery("#requestorsBtn").click();
    //updateRequestor();
  }

  function selRequestorData(event, requestorId, requestorName){
    //console.log(event);
    event.preventDefault();
    var parent=event.target.parentNode;
    if(event.key==='Enter' || event.key==='Space'){
      let reqId=event.target.firstElementChild.id.split('_')[2];
      viewRequestorData(reqId);
    }else if(event.key==='ArrowUp' || (event.shiftKey && event.key=='Tab')){
      if(event.target==parent.firstElementChild){
        parent.lastElementChild.focus();
      }else{
        event.target.previousElementSibling.focus();
      }
    }else if(event.key==='ArrowDown' || (!event.shiftKey && event.key==='Tab')){
      if(event.target==parent.lastElementChild){
        parent.firstElementChild.focus();
      }else{
        event.target.nextElementSibling.focus();
      }
    }else if(event.key==='Escape'){
      jQuery("#requestorsList").addClass('hidden');
    }
  }
  
  jQuery(document).ready(function(){
    if("totalShipped" != TABLE_ID)
      updateRequestor();
  });
  
  function updateRequestor() {
    var r_id = jQuery('#current_requestor_id').data('current_requestor_id');
    var flag_id = jQuery('#requestor_flag_' + r_id).data('requestor_flag_'+r_id);
    var flag_default =  jQuery('#requestor_flag_default').data('requestor_flag_default');
    var r_e = jQuery('#requestor_ddl_'+r_id).last();
    if(flag_id)
      jQuery("#currentRequestorImg").attr("src", "img/flag-" + flag_id + ".svg");
    else
      jQuery("#currentRequestorImg").attr("src",flag_default);
    var currentRequestorText = r_e.text();
    if(currentRequestorText.length > 0) {
      jQuery("#currentRequestorText").text(currentRequestorText);
      updateRFAAuthorizationJuridiction(currentRequestorText);
    }
  }
  
  function updateRFAAuthorizationJuridiction(currentRequestorText) {
    var rfaAuthorizationJuridiction = jQuery('.rfaAuthorizationJuridiction');
    if(rfaAuthorizationJuridiction !== 'undefined')
       rfaAuthorizationJuridiction.text(currentRequestorText);
  }
    
  function generateMenuURL(bURL) {
    var homeRequestorId = jQuery('#home_requestor_id').data('home_requestor_id');
    var currentRequestorId = jQuery('#current_requestor_id').data('current_requestor_id');
    if(currentRequestorId === homeRequestorId)
      return bURL;
    return bURL + "?crid=" + currentRequestorId;
  }
  
  function generateRequestorBaseURL(bURL) {
    var homeRequestorId = jQuery('#home_requestor_id').data('home_requestor_id');
    var currentRequestorId = jQuery('#current_requestor_id').data('current_requestor_id');
    if(currentRequestorId === homeRequestorId)
      return bURL;
    var lastIndex = bURL.lastIndexOf('/') + 1;
    var page = bURL.substring(lastIndex);
    var contextPath = bURL.substring(0, lastIndex);
    return contextPath + "requestors/" + currentRequestorId + "/" + page
  }

  function flyoutOnly(){
    jQuery('.flyout').addClass('hidden');
    jQuery('.flyout-btn').blur();
    jQuery('.flyout-btn').attr('aria-expanded','false');
  }

  //Used in portal layout to give user warning about session timing out
  function sessionTimeout(){

    //Used to keep track of the setInterval timer
    let timerOn;
    //Four variables below used to determine how long the modal gives the user to continue session
    //IMPORTANT -- need to modify #min and #sec text in portalLayout.html as well when modifying initialMinutes and initialSeconds
    const initialMinutes = 3;
    const initialSeconds = 0;
    let liveMinutes = initialMinutes;
    let liveSeconds = initialSeconds;
    //How long it takes for the modal to show up (in ms)
    let warnAfter = 1200000; // 20 minutes

    jQuery(document).ready(function(){
        //Onclick to extend session
        jQuery(".continue_btn").click(function(){keepAlive();})

        //Variables below used for focus trapping
        // add all the elements inside modal which you want to make focusable
        const  focusableElements = 'button, [href], input, select, textarea, [tabindex]:not([tabindex="-1"])';
        const modal = document.querySelector('#session_timeout'); // select the modal by it's id

        let firstFocusableElement = modal.querySelectorAll(focusableElements)[0]; // get first element to be focused inside modal
        let focusableContent = modal.querySelectorAll(focusableElements);
        let lastFocusableElement = focusableContent[focusableContent.length - 2]; // get last element to be focused inside modal
        const afterTimeOut =  focusableContent[focusableContent.length - 1]; //Leave portal button

        //Handles escape key. If timer still on, escape continues session. If not, escape refreshes the page.
        //Also handles tab key, focus traps user into modal
        jQuery(document).keydown(function(e){
            if(e.key == "Escape" && !(jQuery("#session_timeout").hasClass("hidden"))){
                if(!(jQuery(".continue_btn").hasClass("hidden"))){
                    keepAlive();
                }
                else if(jQuery(".continue_btn").hasClass("hidden")){
                    location.reload();
                    return false;
                }
            }
            let isTabPressed = e.key === 'Tab' || e.keyCode === 9;
            if(isTabPressed){
                if(jQuery(".continue_btn").hasClass("hidden")){
                    firstFocusableElement = afterTimeOut;
                    lastFocusableElement = afterTimeOut;
                }

                if (e.shiftKey) { // if shift key pressed for shift + tab combination
                  if (document.activeElement === firstFocusableElement) {
                    lastFocusableElement.focus(); // add focus for the last focusable element
                    e.preventDefault();
                  }
                } else { // if tab key is pressed
                  if (document.activeElement === lastFocusableElement) { // if focused has reached to last focusable element then focus first focusable element after pressing tab
                    firstFocusableElement.focus(); // add focus for the first focusable element
                    e.preventDefault();
                  }
                }
            }
        })
        setTimeout(init_sessionTimeout, warnAfter);
    })
    //Shows modal and starts timer
    function init_sessionTimeout(){
        jQuery("#session_timeout").removeClass("hidden");
        document.getElementById("continue_session").focus();
        timer();
    }

    //handles the timer and modifies the modal when needed
    function timer(){
        timerOn = setInterval(function(){
            if(liveMinutes == 0 && liveSeconds == 0){
                 jQuery("#session_text").addClass("hidden");
                 jQuery("#session_text_login").removeClass("hidden");
                 jQuery(".continue_btn").removeClass("inline-flex").addClass("hidden");
                 jQuery("#logOut").removeClass("inline-flex").addClass("hidden");
                 jQuery("#leavePortal").removeClass("hidden").addClass("inline-flex");
                 document.getElementById("leavePortal").focus();
                 clearInterval(timerOn);
            }
            else if(liveSeconds == 0){
                 liveSeconds = 59;
                 jQuery("#sec").text(liveSeconds);
                 liveMinutes -= 1;
                 jQuery("#min").text(liveMinutes);
            }
            else{
                 liveSeconds -= 1;
                 jQuery("#sec").text(liveSeconds);
            }
        }, 1000)
    }

  //Sends XMLHttp request to extend session with secure gateway
    function keepAlive(){
        const url = "/keep-alive?time=" + Date.now();
        const req = new XMLHttpRequest();
        req.open("POST", url)
        req.send();

        jQuery("#session_timeout").addClass("hidden");
        jQuery("#sec").text(initialSeconds);
        jQuery("#min").text(initialMinutes);
        liveMinutes = initialMinutes;
        liveSeconds = initialSeconds;
        clearInterval(timerOn);

        setTimeout(init_sessionTimeout, warnAfter);
    }

  }
//call back function of individual data table
var isTableInitialized = false;
var tableCaption = null;
function dataTableCallback() {
  isTableInitialized = true;
  tableCaption = getTableCaption();
}

function  getTableCaption() {
  var caption = jQuery('caption.sr-only');
  if(caption) {
    var div = jQuery('#tableCaption');
    if(caption.children().length == 0)
      div.text(caption.text());
    caption.children().each(function () {
      div.append(this.cloneNode(true));
    });
    //caption.remove();
  }
  return caption;
}

//Handle navigation of requestor selection dropdown and hover state
var li = jQuery('.requestor-item');
var liSelected;
var selectedRequestorColor = "bg-indigo-100";

jQuery(".requestor-item").hover(function(e){
    jQuery(this).addClass(selectedRequestorColor);
  },
  function(e){
    jQuery(this).removeClass(selectedRequestorColor);
});


jQuery("#requestorsBtn").on("keyup", function(e){
  var keycode = (e.keyCode ? e.keyCode : e.which);
  if(keycode == "13" || keycode == "32"){
  setTimeout(function(){//to ensure requestor ul is visible before trying to give focus to li
    li.removeClass(selectedRequestorColor);
    liSelected = li.eq(0).addClass(selectedRequestorColor);
    liSelected.focus();}, 50);
  }
});


jQuery(".requestor-item").on("keydown", function(e){
  var keycode = (e.keyCode ? e.keyCode : e.which);
  var tabkey = e.key === 'Tab' || e.keyCode === 9;
  if(liSelected){
    if(keycode=="38" || keycode == "40" || tabkey){
      var isKeydown = (keycode == "40" || (tabkey && !e.shiftKey));
      e.preventDefault();
      liSelected.removeClass(selectedRequestorColor);
      next = (isKeydown ? liSelected.next() : liSelected.prev());
      if(next.length > 0) {
          liSelected = next.addClass(selectedRequestorColor).focus();
      } else {
          liSelected = (isKeydown ? li.eq(0).addClass(selectedRequestorColor).focus() : li.last().addClass(selectedRequestorColor).focus());
      }
    }
    else if(keycode == "13" || keycode == "32"){
      e.preventDefault();
      liSelected.find(".onClickDiv").click();
    }
  }
});

function getSelectorClass(target) {
  return jQuery(target).attr('class');
}

function getSelectorId(target) {
  return jQuery(target).attr('id');
}

function getSelectorName(target) {
  return jQuery(target).attr('name');
}

function getSelectorType(target) {
  return jQuery(target).attr('type');
}

function setSelectorType(target, type) {
  return jQuery(target).attr('type', type);
}

function getSelectorValue(target) {
  return jQuery(target).val();
}

function getSelectorText(target) {
  return jQuery(target).text();
}

function getSelectorParent(target) {
  return jQuery(target).parent();
}

function checkDateTime(i) {
  if(i < 10) i = '0' + i;
  return i;
}
function getExportFileName() {
    var exportFileName = jQuery('head > title').text();
    var dNow = new Date(jQuery.now());
    var d = checkDateTime(dNow.getDate());
    var m = dNow.getMonth() + 1;
    var mnth = dNow.toLocaleString(SDP_LANG+'-CA', {month: 'short'});
    var y = dNow.getFullYear();
    var hh = checkDateTime(dNow.getHours());
    var mm = checkDateTime(dNow.getMinutes());
    var dt = '(';
    if(SDP_LANG == "fr")
      dt = dt + mnth + '-' + d + '-' + y + ', ' + hh + ':' + mm + ')';
    else
      dt = dt + mnth + '-' + d + '-' + y + ', ' + hh + ':' + mm + ')';
    exportFileName = exportFileName + dt;
    return exportFileName;
}

function isNumber(value) {
  return typeof value === 'number';
}

function delay(millis) {
  return new Promise((resolve, reject) => {
    setTimeout(_ => resolve(), millis)
  });
}