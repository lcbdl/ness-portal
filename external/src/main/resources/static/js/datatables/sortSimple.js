const sortableColumns = new Map();

function buildDataTablesSorting(dataTablesId) {
  var headers = jQuery("#"+dataTablesId+" thead tr");
  var columnIndex = 0;
  headers.children('th').each(function () {
    var id = jQuery(this).attr('data-name');
    if(typeof id === "undefined") 
      id = jQuery(this).attr('id');
    if(typeof id !== 'undefined' && id !== false) {
      sortableColumns.set(id, columnIndex);
     }
    columnIndex++;
        
      }
  );

  if (typeof sortingField !== 'undefined') var col = sortableColumns.get(sortingField);
  if(typeof col == 'undefined' || col === false) {
    col = sortableColumns.get('shippedDate');
  }
  initSortingField(col, dataTablesId);
}

jQuery(document).on('keydown click', 'th.sorting', function(e) {
  e.stopPropagation();
  e.stopImmediatePropagation();
  var keycode = (e.keyCode ? e.keyCode : e.which);
  var column = jQuery(e.target).attr('data-name');
  if(typeof column === 'undefined') column = getSelectorId(e.target);
  var order = getSortingOritentation(e.target)
  sortBy = column + "," + order;
  if(keycode == '13' || 'click' === e.type) {
	  if(!ajaxMode) {
	    window.location.href = prepareURI(pageNo, pageSize, sortBy);
	   } else {
	   	refreshRows(getDataTableId(e.target), generateRequestorBaseURL(baseURL)+"/dashboard");
	  }
  }
});

function getSortingOritentation(target) {
  var sortingOrientation = "asc";
  var sortingClass = jQuery(target).attr('class').match(/sorting_[a-z]{3,4}/g)
  if(sortingClass != null && sortingClass.length == 1) 
    sortingOrientation = sortingClass[0].split('_')[1];
  return sortingOrientation;
}

function initSortingField(col, dataTablesId) {
  var table = jQuery('#'+dataTablesId).DataTable();
  table.order([col, sortingOrder]);
  if('id'===sortingField)
     jQuery('#shippeddate').addClass("sorting_"+sortingOrder);
  else
    jQuery("#"+sortingField).addClass("sorting_"+sortingOrder);
}

