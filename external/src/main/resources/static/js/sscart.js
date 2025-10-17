jQuery('#stopShipmentReqCartForm').on('click', '#submitReqs', function(){
	jQuery('#action').val("SUBMIT");
	jQuery('#stopShipmentReqCartForm').submit();
});

jQuery('#stopShipmentReqCartForm').on('click', 'span[id^="deleteReq"]', function(){
	var spanId = jQuery(this).attr('id');
	var reqId = spanId.replace("deleteReq", "").trim();
	jQuery('#ids').val(reqId);
	jQuery('#action').val("DELETE");
	jQuery('#stopShipmentReqCartForm').submit();
});

jQuery('#stopShipmentReqCartForm').on('click', '#cancelAllReqs', function(){
	jQuery('#action').val("CANCEL");
	jQuery('#stopShipmentReqCartForm').submit();
});