function validateDateRange(startDate, endDate) {
  clearAllErrors();
  var isValid = true;
  var msg = '';
  // Regular Expression 'YYYY-MM-DD'
  const regEx = /^(\d{4})-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$/; 
  if(!startDate.match(regEx)) {
    jQuery("#customStartDate").addClass("border-red-500");
    msg = SDP_LANG === 'en' ? "Invalid date format" : "Format de date non valide";
    isValid = false;  // Invalid format
  }
  if(!endDate.match(regEx)) {
    jQuery("#customEndDate").addClass("border-red-500");
    msg = SDP_LANG === 'en' ? "Invalid date format" : "Format de date non valide";
    isValid = false
  }
  
  if (isValid && new Date(startDate) >= new Date(endDate)) {
    jQuery("#customStartDate").addClass("border-red-500");
    jQuery("#customEndDate").addClass("border-red-500");
    msg = SDP_LANG === 'en' ? "The end date must be later than the start date" : "La date de fin doit être postérieure à la date de début";
    isValid = false;
  }

  if (!isValid) {
    const errorMsg = jQuery("#calendarErrorMSG");
    errorMsg.html(msg);
    errorMsg.show();
  }
  return isValid;
}

function clearAllErrors() {
  jQuery("#calendarErrorMSG").hide();
  jQuery("#customStartDate").removeClass("border-red-500");
  jQuery("#customEndDate").removeClass("border-red-500");
  jQuery("#yearSelectErrorMSG").hide();
  jQuery("#customTimeRange").removeClass("border-red-500");
}

jQuery("#dateRange").change(function (event) {
  if (
    event.target.value !== "custom" &&
    event.target.value !== "custom_placeholder"
  ) {
    jQuery('#dateRange option[value="custom_placeholder"]').remove();
    handleDateChange(event.target);
  } else {
    if (event.target.value === "custom") {
      const customOption = document.querySelector(
        '#dateRange option[value="custom"]'
      );
      handleDateChange(event.target);
      if (jQuery('#dateRange option[value="custom_placeholder"]').length === 0) {
        jQuery("#dateRange").append(
          jQuery("<option>", {
            value: "custom_placeholder",
            text: "",
          })
        );
      }
      event.target.value = "custom_placeholder";
    } else {
      handleDateChange(event.target);
    }
  }
});

jQuery("#cancel-date-apply-btn").keydown(function (event) {
  if (event.keyCode == 9) {
    event.preventDefault();
    jQuery("#applyFullYearOption").focus();
  }
});
jQuery("#applyFullYearOption").keydown(function (event) {
  if (event.shiftKey && event.keyCode == 9) {
    event.preventDefault();
    jQuery("#cancel-date-apply-btn").focus();
  }
});

window.onkeydown = function(evt){
  if(document.getElementById("customDateDialogue").style.display === "block") {
    evt = evt || window.event;
    var isEscape = false;
    if ("key" in evt) {
      isEscape = (evt.key === "Escape" || evt.key === "Esc");
    } else {
      isEscape = (evt.keyCode === 27);
    }
    if (isEscape) {
      cancelCustomDate();
    }
  }
};

function handleDateChange(select) {
  const customDateDialogue = document.getElementById("customDateDialogue");
  const customStartDate = document.getElementById("customStartDate").value;
  const customEndDate = document.getElementById("customEndDate").value;
  const customOption = document.querySelector(
    '#dateRange option[value="custom"]'
  );
  customDateDialogue.style.display = select.value === "custom" ? "block" : "none";
  if (select.value === "custom") {
    customDateDialogue.querySelector("#applyFullYearOption").focus();
  }
  customDateMostRecent = select.value === "custom" ? true : false;
  updateClearAllFiltersButtonVisibility();
}

function applyCustomDate(event) {
  const customDateDialogue = document.getElementById("customDateDialogue");
  const customOption = document.querySelector(
    '#dateRange option[value="custom_placeholder"]'
  );
  //const radios = document.getElementsByName('dateRangeOption');
  dataTablesId = getDataTableId(event.target);
  var eRadio = jQuery("input[name='dateRangeOption']:checked");
  if (eRadio.attr("id") === "applyStartEndOption") {
    const customStartDate = document.getElementById("customStartDate").value;
    const customEndDate = document.getElementById("customEndDate").value;
    customOption.textContent = `(${customStartDate} - ${customEndDate})`;
    filterMap.set("customStartDate", customStartDate);
    filterMap.set("customEndDate", customEndDate);
    if (validateDateRange(customStartDate, customEndDate)) {
      clearAllErrors();
      document.getElementById("customDateDialogue").style.display = "none";
      refreshRows(dataTablesId, generateRequestorBaseURL(baseURL) + "/dashboard");
      updateClearAllFiltersButtonVisibility();
      return;
    }
  } else if (eRadio.attr("id") === "applyFullYearOption") {
    const year = document.getElementById("customTimeRange").value;
    customOption.textContent = year;
    const dates = getStartEndDateFromFullYear(year);
    if (dates) {
      clearAllErrors();
      filterMap.set("customStartDate", dates[0]);
      filterMap.set("customEndDate", dates[1]);
      document.getElementById("customDateDialogue").style.display = "none";
      refreshRows(
        dataTablesId,
        generateRequestorBaseURL(baseURL) + "/dashboard"
      );
      updateClearAllFiltersButtonVisibility();
    } else {
      jQuery("#customTimeRange").addClass("border-red-500");
      jQuery("#yearSelectErrorMSG").show();
    }
  }
}
jQuery(document).on("change", "select#customTimeRange", function(e) {
  jQuery("#applyFullYearOption").prop('checked', true);
});
jQuery(document).on("change", "input#customStartDate", function(e) {
  jQuery("#applyStartEndOption").prop('checked', true);
});
jQuery(document).on("change", "input#customEndDate", function(e) {
  jQuery("#applyStartEndOption").prop('checked', true);
});
jQuery(document).on("change", "select#dateRange", function (e) {
  const prevCustomValue = jQuery("#dateRange option[value='custom_placeholder']").text();
  if (prevCustomValue) {
    if (prevCustomValue.startsWith('(')) {
      // Custom date range
      jQuery('#applyStartEndOption').prop('checked', true);
      var [fromDate, toDate] = prevCustomValue.replace('(', '').replace(')', '').split(' - ');
      jQuery("#customStartDate").val(fromDate);
      jQuery("#customEndDate").val(toDate);
    } else {
      // full year selected
      jQuery("#applyFullYearOption").prop('checked', true);
      jQuery("#customTimeRange").val(prevCustomValue);
    }
  } else {
    const year = document.getElementById("customTimeRange").value;
    const dates = getStartEndDateFromFullYear(year);
    var eRadio = jQuery("input[name='dateRangeOption']:checked");
    if (eRadio.attr("id") === "applyStartEndOption") {
      jQuery("input[name=dateRangeOption][value=startEnd]").prop("checked", false);
      jQuery("input[name=dateRangeOption][value=timeRange]").prop("checked", true);
    } else if (eRadio.attr("id") === "applyFullYearOption") {
      if (dates) {
        clearAllErrors();
        jQuery("#customStartDate").val(dates[0]);
        jQuery("#customEndDate").val(dates[1]);
      }
    }
  }
});

jQuery(".custom-date-input").change(function () {
  jQuery("input[name=dateRangeOption][value=startEnd]").prop("checked", true);
});

function cancelCustomDate() {
  if(jQuery('#dateRange option[value="custom_placeholder"]').text() === '') {
    jQuery('#dateRange option[value="custom_placeholder"]').remove();
  }
  // keep last state
  document.getElementById("customDateDialogue").style.display = "none";
}

function getDropdownStartDateFromString(value) {
  var currentDate = new Date();
  var startDate;
  switch (value) {
    case "This calendar year":
      startDate = new Date(currentDate.getFullYear(), 0, 1);
      break;

    case "Last 12 months":
      startDate = new Date(currentDate);
      startDate.setMonth(currentDate.getMonth() - 11);
      break;

    case "Last 6 months":
      startDate = new Date(currentDate);
      startDate.setMonth(currentDate.getMonth() - 5);
      break;

    case "Last 30 days":
      startDate = new Date(currentDate);
      startDate.setDate(currentDate.getDate() - 29);
      break;
  }
  return startDate.toISOString().split("T")[0];
}

function getStartEndDateFromFullYear(year) {
  if (year == "") {
    return null;
  }
  const formattedDate = (date) =>
    new Date(year, date[0] - 1, date[1]).toISOString().split("T")[0];
  return [formattedDate([1, 1]), formattedDate([12, 31])];
}

function getCurrentDate() {
  var today = new Date();
  return today.toISOString().split("T")[0];
}

jQuery("#clear-filters-btn").click(function () {
  jQuery(".date-filter").val(jQuery(".date-filter option:last").val());
});
