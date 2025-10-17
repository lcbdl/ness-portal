function handleAuthRadioClick(radio) {
  var nextButton = jQuery("#pg3AuthNext");
  var submitAuthorized =  jQuery("#submitAuthorized");
  if (radio.value === "yes") {
    submitAuthorized.val('true');
    nextButton.prop("disabled", false);
  } else {
    submitAuthorized.val('false');
    nextButton.prop("disabled", true);
  }
}
