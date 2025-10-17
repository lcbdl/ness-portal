var ajaxMode = true;
var ajaxPOST = false;
var ajaxFilter = false;
var TIMER_2000 = 2000;
var BACKEND_SORT = true;
var PAGE_MODE_ID = 'mode';
var pageNo = jQuery('#page_no').data("page_no");
var pageSize = jQuery('#page_size').data("page_size");
var sortBy = jQuery('#sort_by').data("sort_by");

var sortByArray = sortBy.split(',');
var sortingField = sortByArray[0];
var sortingOrder = (sortByArray.length==2)?sortByArray[1]:'asc';

var totalFilteredElements = jQuery('#total_filtered_elements').data("total_filtered_elements");
var totalElements = jQuery('#total_elements').data("total_elements");
var totalPages = jQuery('#total_pages').data("total_pages");
var crid = jQuery('#current_requestor_id').data("current_requestor_id");
var classToFocus = "";

var customDateMostRecent = false;

const dateKeyMapping = {
  dropDownStartDate: 'startDate',
  dropDownEndDate: 'endDate',
  customStartDate: 'startDate',
  customEndDate: 'endDate',
};

jQuery.urlParam = function (name) {
    var results = new RegExp('[\?&]' + name + '=([^&#]*)')
                      .exec(window.location.search);
    return (results !== null) ? results[1] || 0 : false;
}

function buildAjaxData(dataTablesId) {
  var settings = jQuery("#" + dataTablesId).dataTable().fnSettings();
  var parameters = {
    "draw": settings.iDraw,
    "start": pageNo,
    "length": settings._iDisplayLength,
    "columns": [],
    "order": [],
    "search": []
  };
  var columns = new Array();
  for(var i=0; i < settings.aoColumns.length-1; i++) {
    var col = {
        "data": settings.aoColumns[i].data,
        "name": settings.aoColumns[i].sName,
        "searchable": settings.aoColumns[i].bSearchable,
        "orderable": settings.aoColumns[i].bSortable,
        "search": {
            "value": filterMap.get(settings.aoColumns[i].sName),
            "regex": false
        }
    };
    columns.push(col);
  }
  var order = [{
    "column": settings.aoColumns[settings.aLastSort[0].col].name,
    "dir": settings.aLastSort[0].dir
  }];
  var search = {
    "value": jQuery('#global_filter').val(),
    "regex": false
  };
  parameters.columns = columns;
  parameters.order = order;
  parameters.search = search;
  return parameters;
}

function buildDataTablesInfo(dataTablesId, filteredFromTxt) {
  var info = jQuery("#"+dataTablesId+"_info");
  var text = info.text().split(' ');
  var il = jQuery("#" + dataTablesId).dataTable().fnSettings().oLanguage;
  var tn = Number(totalElements);
  var startNum = 0;
  var endNum = -1;
  let folderName = jQuery("#eventFolderName").text();
  if (folderName) {
    folderName = SDP_LANG === 'en' ? 'in ' + folderName + ' folder' : 'dans le dossier ' + folderName
  }
  if(tn > 0)
    startNum = pageNo * pageSize + 1;
  endNum = pageNo * pageSize + Number(text[3]);
  var txtInfo = il.info.replace(/_START_/g, startNum).replace(/_END_/g, endNum).replace(/_TOTAL_/g, tn).replace(/_FOLDER_/g, folderName);
  if ( filteredFromTxt && tn < Number(totalFilteredElements))
    txtInfo = txtInfo + ' ' + il.infoFiltered.replace(/_MAX_/g, totalFilteredElements);
  info.html(txtInfo);
}

function buildDataTablesPaginate(dataTablesId, filteredFromTxt=false) {
  TABLE_ID = dataTablesId;
  var NUMBERS_LENGTH = 5;
  var paginate = jQuery("#"+dataTablesId+"_paginate");
  var numberSpan = paginate.children('span');
  var current = initCurrentPaginateButton(numberSpan);

  buildDataTablesInfo(dataTablesId, filteredFromTxt);

  if(totalPages > 1) {
	  if(pageNo < NUMBERS_LENGTH - 1) {
	    var maxNumber = (NUMBERS_LENGTH < totalPages)?NUMBERS_LENGTH:(totalPages - 1);
	    for(var i = 1; i < maxNumber; i ++) {
	      var currentClone = current.clone().attr('class', 'paginate_button');
        currentClone.removeAttr('aria-current');
	      numberSpan.append(paginateNumberButton(currentClone, i));
	    }
	    if(NUMBERS_LENGTH < totalPages)
	      numberSpan.append('<span class="ellipsis">...</span>');
	  } else {
	    if(pageNo <= (totalPages - NUMBERS_LENGTH)) {
	      numberSpan.append('<span class="ellipsis">...</span>');

	      var leftClone = current.clone().attr('class', 'paginate_button');
	      numberSpan.append(paginateNumberButton(leftClone, pageNo-1));

	      var currentClone = current.clone().attr('class', 'paginate_button');
        currentClone.removeAttr('aria-current');
	      numberSpan.append(paginateNumberButton(currentClone, pageNo));

	      var rightClone = current.clone().attr('class', 'paginate_button');
        rightClone.removeAttr('aria-current');
	      numberSpan.append(paginateNumberButton(rightClone, pageNo+1));

	      numberSpan.append('<span class="ellipsis">...</span>');
	    } else {
	      numberSpan.append('<span class="ellipsis">...</span>');
	      for(var j = (totalPages - NUMBERS_LENGTH); j < totalPages-1; j ++) {
	        var jClone = current.clone().attr('class', 'paginate_button');
	        jClone.removeAttr('aria-current');
          numberSpan.append(paginateNumberButton(jClone, j));
	      }
	    }

	  }

   var lastClone = paginateNumberButton(
       current.clone().attr('class', 'paginate_button'),
       totalPages-1
    );
    if(pageNo!=maxNumber)
      lastClone.removeAttr('aria-current');
   numberSpan.append(lastClone);

   initPaginatePrevButton(jQuery("#"+dataTablesId+"_previous"))

   initPaginateNextButton(jQuery("#"+dataTablesId+"_next"));

   if(classToFocus) jQuery(classToFocus).focus();
   classToFocus = "";
  }
}

function initCurrentPaginateButton(numberSpan) {
  var current = numberSpan.children('a.paginate_button.current');
  current.text(1);
  current.attr('aria-label', 'page 1');
  current.attr('aria-current', 'page');
  if(!ajaxMode)
    current.attr("href", baseURL);
  if(pageNo != 0){
    current.removeClass("current");
    current.removeAttr('aria-current');
  }
  return current;
}

function paginateNumberButton(node, idx) {
  if(!ajaxMode)
    node.attr("href", prepareURI(idx, pageSize, sortBy));
  else{
    node.attr("href","javascript:void(0)");
  }
    node.attr('tabindex', 0);
    node.attr('data-dt-idx', (idx+1));
    node.text('' + (idx+1));
    node.attr("aria-label", 'page '+(idx+1));
  if(idx == pageNo){
    node.addClass("current");
    node.attr('aria-current', 'page');
  }
  return node;
}

function lastPaginateNumberButton(node) {
  node.attr("href", prepareURI(totalPages-1, pageSize, sortBy));
  node.text(totalPages);
  return node;
}

function prepareURI(pageNo, pageSize, sortBy) {
  return prepareBaseURI(prepareFilterURI( baseURL + "?", filterMap) + "&", pageNo, pageSize, sortBy);
}

function prepareBaseURI(baseURL, pageNo, pageSize, sortBy) {

  // baseURL defaults to total shipped page
  baseURL = baseURL.split('/');
  if (baseURL[baseURL.length-2] === '') baseURL[baseURL.length-2] = "total-shipped";
  baseURL = baseURL.join('/');

  return baseURL
      + "pageNo=" + pageNo
      + "&pageSize=" + pageSize
      + "&sortBy=" + sortBy;
}

function prepareFilterURI(baseURL, map) {
  var searchBy = jQuery("#global_filter").val();
  var searchByURL = baseURL;
  if (typeof searchBy !== 'undefined')
    searchByURL = searchByURL + "searchBy=" + encodeURIComponent(searchBy) + "&";
  var q = "filters=";
  for(const entry of map.entries()) {
  if ((["dropDownStartDate", "dropDownEndDate"].includes(entry[0]) && customDateMostRecent) || (["customStartDate", "customEndDate"].includes(entry[0]) && !customDateMostRecent)) continue;
    const key = dateKeyMapping[entry[0]] || entry[0];
    q += key + '= ' + encodeURIComponent(entry[1]) + ',';
  }
  return searchByURL + q.substr(0, q.length-1);
}

function initPaginatePrevButton(prev) {
  prev.attr('class', 'paginate_button previous');
  prev.attr('tabindex', 0);
  if(SDP_LANG=='en'){
    prev.attr('aria-label', 'previous page');
  }else{
    prev.attr('aria-label', 'page précédente');
  }
  prev.attr('aria-l')
  if(pageNo == 0) {
    prev.addClass("disabled");
    prev.attr('tabindex', -1);
  }
  else {
    if(!ajaxMode)
      prev.attr('href', prepareURI(pageNo-1, pageSize, sortBy));
  }
}

function initPaginateNextButton(next) {
  next.attr('class', 'paginate_button next');
  next.attr('tabindex', 0);
  next.attr('data-dt-idx', totalPages+1);
  if(SDP_LANG=='en'){
    next.attr('aria-label', 'next page');
  }else{
    next.attr('aria-label', 'page suivante');
  }
  if(pageNo == totalPages-1) {
    next.addClass("disabled");
    next.attr('tabindex', -1);
  }
  else {
    if(!ajaxMode)
     next.attr('href', prepareURI(pageNo+1, pageSize, sortBy));
   }
}

jQuery(document).on('change', 'select', function(e) {
  let validSelector = true;
  var selector = e.target;
  var dataTablesId = getDataTableId(selector);
  var selectedEle = getSelectorName(selector);
  if(selectedEle === undefined)
    return;
  let selectedEleSplit = selectedEle.split("_");
  if(selectedEleSplit.length < 2)
    return;
  var selectedName = selectedEleSplit[1];
  var selectedValue = jQuery(this).val();
  switch(selectedName) {
    case "filter":
      filterMap.set(getSelectorId(selector).split("-")[0],selectedValue);
      pageNo=0;
      if(dataTablesId != "totalShipped-table")
          updateClearAllFiltersButtonVisibility();
      break;
    case "startEndDateString" :
      if (selectedValue !== "custom" && selectedValue !== 'custom_placeholder' && selectedValue !== '') {
        filterMap.set("dropDownStartDate", getDropdownStartDateFromString(selectedValue))
        filterMap.set("dropDownEndDate", getCurrentDate());
      } else if (selectedValue === '') {
        filterMap.delete('dropDownStartDate');
        filterMap.delete('dropDownEndDate');
		    filterMap.delete('customStartDate');
        filterMap.delete('customEndDate');
      } else {
        return;
      }
      break;
    case "length":
      if(jQuery.isNumeric(selectedValue)) {
        pageNo=0;
        jQuery('#page_size').data("page_size", selectedValue);
        pageSize = selectedValue;
      }
      break;
    case "searchBy":
      jQuery("#global_filter").val(selectedValue);
      break;
    case "select2":
      return;
    default:
      validSelector = false;
  }
  if(validSelector){
    if(!ajaxMode) {
      window.location.href = prepareURI(pageNo, pageSize, sortBy);
    } else{
      refreshRows(dataTablesId, generateRequestorBaseURL(baseURL) + "/dashboard");
    }
  }
});


jQuery(document).on("change", ".table-filter > label > input[type='checkbox']", function(e) {
  var filterValue = "";
  var filterName = "";
  var selector = e.target;
  var dataTablesId = getDataTableId(selector);

  var filter = getSelectorParent(getSelectorParent(getSelectorParent(selector)))
  filterName = getSelectorId(getSelectorParent(filter).children("span")[0]);

  filter.children("div").each(function() {
        var eLabel = jQuery(this).children("label")[0];
        var eInput = jQuery(eLabel).children("input")[0];

        if(jQuery(eInput).is(":checked")) {
          var v = encodeURIComponent(jQuery.trim(getSelectorValue(eInput)));
          if(filterValue.length > 0 )
            filterValue = filterValue + "," + v;
          else
            filterValue = v;
        }
      }
  );

  filterMap.set(filterName,filterValue);
  if(!ajaxMode) {
   window.location.href = prepareURI(pageNo, pageSize, sortBy);
  }
  else
    refreshRows(dataTablesId, generateRequestorBaseURL(baseURL)+"/dashboard");
});

jQuery(document).on('change', 'input.global_filter', function(e) {
  var keycode = (e.keyCode ? e.keyCode : e.which);
  var t = jQuery("#to_search_in").data("to_search_in");
  pageNo=0;
  if((keycode == '13' && t == 0) || (t == 0) && toSearchIn(TIMER_2000, e)) {

    toSearch(e);
    }
});

function toSearchIn(ms, e) {
  jQuery("#to_search_in").data("to_search_in", ms);
  jQuery(document).ready(function() {
      setTimeout(function() {
        toSearch(e);
        jQuery("#to_search_in").data("to_search_in", 0);
        updateClearAllFiltersButtonVisibility();
        return false;
      }, ms);
    }
  );
}

function toSearch(e) {
  var selector = e.target;
  var dataTablesId = getDataTableId(selector);
  if(!ajaxMode)
    window.location.href = prepareURI(pageNo, pageSize, sortBy);
  else
	refreshRows(dataTablesId, generateRequestorBaseURL(baseURL)+"/dashboard");
  e.stopPropagation();
  e.stopImmediatePropagation();
}

jQuery(document).on('keydown', 'td.control', function(e) {
  if(!ajaxMode) return;
  e.stopPropagation();
  e.stopImmediatePropagation();
  var selector = e.target;
  var keycode = (e.keyCode ? e.keyCode : e.which);
  if(keycode == '32') {
    e.preventDefault();
    var clickEvent = new MouseEvent("click", {
      "view": window,
      "bubbles": true,
      "cancelable": false
    });
    selector.dispatchEvent(clickEvent);
  }
});


jQuery(document).on('keydown click', '.paginate_button', function(e) {
  if(!ajaxMode) return;
  e.stopPropagation();
  e.stopImmediatePropagation();
  var selector = e.target;
  var which = getPaginateClass(selector);
  var keycode = (e.keyCode ? e.keyCode : e.which);
  var tabindex = -2;
  switch(which) {
    case "previous":
      tabindex = parseInt(jQuery('#page_no').data("page_no"))-1;
      break;
    case "next":
      tabindex = parseInt(jQuery('#page_no').data("page_no"))+1;
      break
    case "N":
      tabindex = parseInt(jQuery(selector).attr('data-dt-idx'))-1;
      break;
    default:
      ;
  }
  if(tabindex < 0 || tabindex >= totalPages) return;
  if(keycode == '13' || 'click' === e.type) {
    jQuery('#page_no').data("page_no", tabindex);
    pageNo = parseInt(jQuery('#page_no').data("page_no"));
    var dataTablesId = getDataTableId(selector);
    startDate = filterMap.get('startDate') && filterMap.get('startDate') !== "" ? new Date(filterMap.get('startDate').replace(/--/, '-')) : null;
    endDate = filterMap.get('endDate') && filterMap.get('endDate') !== "" ? new Date(filterMap.get('endDate').replace(/--/, '-')) : null;
    validDates = !(startDate && endDate && startDate > endDate)
    if (validDates) {
    refreshRows(dataTablesId, generateRequestorBaseURL(baseURL)+"/dashboard");
    }
    classToFocus = ".paginate_button.current";
  }
});

jQuery(document).on('click', '#clear-filters-btn', function(e) {
  e.stopPropagation();
  e.stopImmediatePropagation();
  jQuery('.table-filter').val('');
  jQuery('input.global_filter').val('');
  jQuery('#dateRange').val('');
  jQuery('#dateRange option[value="custom_placeholder"]').remove();
  for(const entry of filterMap.entries()) {
    filterMap.set(entry[0],'');
    var filterElementId = entry[0] + "_selected";
    jQuery("#" + filterElementId).data(filterElementId.toLowerCase(),'');
  }
  pageNo=0;
  var selector = e.target;
  var dataTablesId = getDataTableId(selector);
  jQuery("#" + PAGE_MODE_ID).data(PAGE_MODE_ID,'/full');
  if(!ajaxMode) {
    window.location.href = prepareURI(pageNo, pageSize, sortBy);
  }
  else {
    refreshRows(dataTablesId, generateRequestorBaseURL(baseURL)+"/dashboard");
  }
  updateClearAllFiltersButtonVisibility();
});

function downloadFullData(e){
  var dataTablesId = jQuery(e).data('download');
  refreshRows(dataTablesId, generateRequestorBaseURL(baseURL)+"/full/download");
}

function downloadFilteredData(e){
  var dataTablesId = jQuery(e).data('download');
  //if(jQuery('#'+PAGE_MODE_ID).data(PAGE_MODE_ID) === '/full')
    //refreshRows(dataTablesId, generateRequestorBaseURL(baseURL)+"/findAll/download");
  //else
    refreshRows(dataTablesId, generateRequestorBaseURL(baseURL)+"/filtered/download");
}

function renderSpinner(dataTablesId) {
  jQuery('#'+dataTablesId+' > tbody').html(
            '<tr>' +
                '<td valign="top" colspan="10"> <div class="spinner spinner-table pt-2">	<div class="bounce1"></div>	<div class="bounce2"></div>'+
                        	'<div class="bounce3"></div>  </div> 	<div class="text-center"><span aria-live="assertive" class="text-sm text-gray-500 pt-2 mb-1 block">'+messageLoading+'</span>'+
              	'</div></td>' +
            '</tr>'
  );
}

function addDashboardMode(requestorBaseURL) {
  var url = requestorBaseURL;
  if(jQuery('#'+PAGE_MODE_ID+'').length) {
    if(typeof jQuery('#'+PAGE_MODE_ID+'').data(PAGE_MODE_ID) !== 'undefined')
      url = url + jQuery('#'+PAGE_MODE_ID+'').data(PAGE_MODE_ID) + '/dashboard'; 
    else
      url = url + '/full/dashboard'; 
  } 
  return url
}

function refreshRows(dataTablesId, ajaxURL, fromAction, rownum, colnum) {
  var actionIndex = ajaxURL.lastIndexOf('/')+1;
  var action = ajaxURL.substring(actionIndex);
  var dashboard = ("dashboard" === action);
  if(dashboard) ajaxURL = addDashboardMode(ajaxURL.substring(0,actionIndex-1));
  var downloadFullData = ("download" === action);
  var params = jQuery.extend({}, doAjax_params_default);
  if(ajaxPOST) {
    params['url'] = ajaxURL;
    params['requestType'] = "POST";
    params['data'] = JSON.stringify(buildAjaxData(dataTablesId));
  }
  else {
    if (typeof filterMap !== 'undefined') params['url'] = prepareBaseURI(prepareFilterURI( ajaxURL + "?", filterMap) + "&", pageNo, pageSize, sortBy);
    else params['url'] = prepareBaseURI(ajaxURL + "?", pageNo, pageSize, sortBy);
  }
  params['async'] = false;
  renderSpinner(dataTablesId);
  startDate = filterMap.get('startDate') && filterMap.get('startDate') !== "" ? new Date(filterMap.get('startDate').replace(/--/, '-')) : null;
  endDate = filterMap.get('endDate') && filterMap.get('endDate') !== "" ? new Date(filterMap.get('endDate').replace(/--/, '-')) : null;
  validDates = !(startDate && endDate && startDate > endDate)

  var table = jQuery('#'+dataTablesId).DataTable();
  tableState = jQuery('#'+dataTablesId).DataTable().state();
  tableData = table.rows().data().toArray();

  if (validDates) {
    doAjax(params).then(function(json) {
  	  jQuery('#total_pages').data("total_pages", json.totalPages);
  	  totalPages = jQuery('#total_pages').data("total_pages");
      jQuery('#total_elements').data("total_elements", json.recordsTotal);
      totalElements = jQuery('#total_elements').data("total_elements");
  	  for(var item in json.tableFilters) {
  	    rebuildTableFilter(item, json.tableFilters[item]);
  	  }

  	  for(filter of json.filters) {
  	    var filterElementId = filter.key +'_selected';
  	    jQuery('#' + filterElementId).data(filterElementId.toLowerCase(), filter.value);
  	  }
  	  table.clear();
  	  drawHighcharts = true;
  	  table.rows.add(json.data).draw();
      setTimeout(()=>{
        if (fromAction === 'selectFolder') {
		      jQuery('#attachmentTable_wrapper').focus();
		    } else if(fromAction!==undefined && rownum!==undefined && colnum !==undefined){
          if(fromAction==='DELFILE'){
            var td=document.getElementById('td'+rownum+'-'+colnum);
            if(!td){
              jQuery('#attachmentTable_wrapper').focus();
            }else{
              let id='#td'+rownum+'-'+colnum+' > div > a';
              jQuery(id).first().focus();
            }
          }else if (fromAction === 'ADDFILE'){
            jQuery("#addFile").focus();
          }
        }
      },600);
      if(BACKEND_SORT && (dashboard || downloadFullData)) {
        buildDataTablesPaginate(dataTablesId);
      }
      if(downloadFullData) {
        download(null);
      }
    }).catch(function(err) {
      console.log(params['url']);
      console.log(params);
      console.log(err);
    });
  }
  else {
    if (tableState && tableData) {
      table.clear().draw();
      table.state.clear();
      table.state(tableState);
      table.rows.add(tableData).draw();
    }
  }
}

function rebuildTableFilter(prefix, options) {
  var selectedValue = filterMap.get(prefix);
  var select = jQuery('#'+prefix+'-filter');
  select.off('change');
  select.find('option').remove()
  select.append('<option value="">' + jQuery("#label_js_all").data("label_js_all") + '</option>');
  for(var index in options) {
    if(selectedValue === options[index])
      select.append('<option value="' + options[index] + '" selected>'+options[index]+'</option>');
    else
      select.append('<option value="' + options[index] + '">'+options[index]+'</option>');
  }
}

function getPaginateClass(target) {
  var c2 = "N";
  var classes = jQuery(target).attr('class').split(' ');
  if(classes.length > 1)
    c2 = classes[1];
  return c2;
}

function getDataTableId(target) {
  var tid = jQuery(target).attr('aria-controls');
  if(tid === undefined)
    tid = TABLE_ID;
  return tid;
}





