const filterMap = new Map();

function buildDataTablesFiltering(dataTablesId) {
  TABLE_ID = dataTablesId;
  jQuery("#table-filter > div > div > div > select").each(function () {
      var id = jQuery(this).attr('id');
      var selectedOptionValue = jQuery(this).find(":selected").val();
      if(typeof id !== 'undefined' && id !== false) {
        filterMap.set(id.split("-")[0], selectedOptionValue);
      }
    });

  jQuery("#dateRangePicker input[type='date']").each(function () {
      var id = jQuery(this).attr('id');
      var selectedOptionValue = jQuery(this).val();

      if (typeof id !== 'undefined' && id !== false) {
          filterMap.set(id.split("-")[0], selectedOptionValue);
      }
  });

  jQuery(".table-filter > label > input[type='checkbox']").each(function () {
      var name = jQuery(this).parent().attr('class');
      var checkedInputValue = (jQuery(this).is(":checked"))?jQuery(this).val():'';
      if(typeof name !== 'undefined' && name !== false) {
	    filterMap.set(name, checkedInputValue);
	  }
   });

  updateClearAllFiltersButtonVisibility();
}

function initPageNo() {
  jQuery('#page_no').data('page_no', 0);
  pageNo = parseInt(jQuery('#page_no').data("page_no"));
}

function resetFilters(filterElementIds) {
  if(Array.isArray(filterElementIds)) {
    for(var i = 0; i < filterElementIds.length; i++) {
      var filterPrefix = getFilterPrefix(filterElementIds[i]);
      filterMap.set(filterPrefix,'');
      setSelectedFilterValue(filterPrefix,'');
      jQuery('#'+filterPrefix).val('');
    }
  }
}

function resetCheckboxes(chkBoxId, array) {
  jQuery("#"+chkBoxId+" > div > label > input[type='checkbox']").each(function () {
      jQuery(this).off('change');
      var v = jQuery(this).attr('value');
      if(array.includes(v)) {
        if(!jQuery(this).is(":checked")) jQuery(this).prop('checked', true);
      } else {
        jQuery(this).prop('checked', false);
      }
  });
}

function resetSelects(selId, array) {
  jQuery("#"+selId + " > option").each(function () {
      var t = jQuery(this).text();
      if(array.includes(t)) {
        if(!jQuery(this).is(":selected")) {
          jQuery(this).prop('selected', true);
          jQuery("#"+selId).change();
        }
      }
  });
}

function checkFilters(filterElementIds) {
  var hasValue = false;
  if(Array.isArray(filterElementIds)) {
    for(var i = 0; i < filterElementIds.length; i++) {
      var filterPrefix = getFilterPrefix(filterElementIds[i]);
      var v = jQuery('#'+filterPrefix).val();
      if(typeof v !== 'undefined' && v > 0) {
        hasValue = true;
        break;
      }
    }
  }
  return hasValue;
}

function getFilterPrefix(filterElementId) {
  return filterElementId.split("-")[0];
}

function getSelectedFilterData(filterElementId) {
  var selector = getFilterPrefix(filterElementId)+'_selected';
  return jQuery('#'+selector).data(selector);
}

function setSelectedFilterValue(filterPrefix, value) {
  var selector = filterPrefix+'_selected';
  jQuery('#'+selector).data(selector,value);
}

function setSelectedFilterData(filterElementId, value) {
  var selector = getFilterPrefix(filterElementId)+'_selected';
  jQuery('#'+selector).data(selector,value);
}
