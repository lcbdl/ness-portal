jQuery( document ).on( "wb-ready.wb-tables", ".wb-tables", function( event ) {
	var tableId = jQuery(".wb-tables").attr("id");

    jQuery('#'+tableId + ' thead tr').clone(true).appendTo( '#'+tableId +' thead' );
    jQuery('#'+tableId + ' thead tr:eq(1) th').each( function (i) {
//    	if (i==0) {
//    		// for WET
//    		jQuery(this).html('<span class="wb-inv">search</span>');
//    	} else {
	        var title = jQuery(this).text();
	        var inputId = 'search'+removeEmptySpaces(title);
	        var placeholder = searchLabel+ ' ' + title;
	        jQuery(this).html( '<label for="'+inputId+'"><span class="wb-inv">'+inputId+'</span><input type="text" placeholder="'+placeholder+'" id='+inputId+' /></label>' );
	 
	        jQuery( 'input', this ).on( 'keyup change', function () {
	        	var table = jQuery('#'+tableId).DataTable();
	            if ( table.column(i).search() !== this.value ) {
	                table
	                    .column(i)
	                    .search( this.value )
	                    .draw();
	            }
	        } );
//    	}
    } );
    
    jQuery('#loadingImgContainer').remove();
    jQuery('#dataTableContainer').removeClass('hidden');
});

//Handle click on "Select all" control
jQuery('#productItemForm').on('click', '#selectAll', function(){
	var table = jQuery('#produtMasterListTable').DataTable();
//	 alert(table.data().count());
   // Get all rows with search applied
   var rows = table.rows({ 'search': 'applied' }).nodes();
   // Check/uncheck checkboxes for all rows in the table
   jQuery('input[type="checkbox"]', rows).prop('checked', this.checked);
   
   countSelectedRows(table);
});

// Handle click on checkbox to set state of "Select all" control
//jQuery('#produtMasterListTable tbody').on('change', 'input[type="checkbox"]', function(){
jQuery('#productItemForm').on('change', '#produtMasterListTable tbody input[type="checkbox"]', function(){

   // If checkbox is not checked
   if(!this.checked){
      var el = jQuery('#selectAll').get(0);
      // If "Select all" control is checked and has 'indeterminate' property
      if(el && el.checked && ('indeterminate' in el)){
         // Set visual state of "Select all" control
         // as 'indeterminate'
         el.indeterminate = true;
      }
   }
   var table = jQuery('#produtMasterListTable').DataTable();
   countSelectedRows(table);
});

function countSelectedRows(_table){
   // count the total of selected
	var count = _table.jQuery('input[type="checkbox"]:checked').length;
   jQuery('#selectionCount').text(count);
   // enable the submit button if at least row is selected
   if (count > 0) {
	   enableElements(['addReq']);
   } else {
	   disableElements(['addReq']);   
   }
}

//Handle form submission event
jQuery('#productItemForm').on('submit', function(e){
   var form = this;
   var table = jQuery('#produtMasterListTable').DataTable();
   //alert(table.jQuery('input[type="checkbox"]').length);
   //alert(table.data().count());
   //alert(table.jQuery('input[type="checkbox"]:checked').length);
   
   // Iterate over all checkboxes in the table
   table.jQuery('input[type="checkbox"]').each(function(){
	   console.log('in');
      // If checkbox doesn't exist in DOM
      if(!jQuery.contains(document, this)){
    	  console.log("not in dom");
         // If checkbox is checked
         if(this.checked){
            // Create a hidden element
            jQuery(form).append(
               jQuery('<input>')
                  .attr('type', 'hidden')
                  .attr('name', this.name)
                  .val(this.value)
            );
         }
      }
   });
});