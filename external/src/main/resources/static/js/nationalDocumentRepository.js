const EVENT_BUTTONS_PARENT_ID = "eventFolderButtons";
const ST_SELECTED_ACTIVE_EVENT = "border-2 border-green-600 shadow-md";
const PATH_D_ATTR_VALUE_OPEN =
  "M527.95 224H480v-48c0-26.51-21.49-48-48-48H272l-64-64H48C21.49 64 0 85.49 0 112v288c0 26.51 21.49 48 48 48h385.057c28.068 0 54.135-14.733 68.599-38.84l67.453-112.464C588.24 264.812 565.285 224 527.95 224zM48 96h146.745l64 64H432c8.837 0 16 7.163 16 16v48H171.177c-28.068 0-54.135 14.733-68.599 38.84L32 380.47V112c0-8.837 7.163-16 16-16zm493.695 184.232l-67.479 112.464A47.997 47.997 0 0 1 433.057 416H44.823l82.017-136.696A48 48 0 0 1 168 256h359.975c12.437 0 20.119 13.568 13.72 24.232z";
const PATH_D_ATTR_VALUE_CLOSE =
  "M194.74 96l54.63 54.63c6 6 14.14 9.37 22.63 9.37h192c8.84 0 16 7.16 16 16v224c0 8.84-7.16 16-16 16H48c-8.84 0-16-7.16-16-16V112c0-8.84 7.16-16 16-16h146.74M48 64C21.49 64 0 85.49 0 112v288c0 26.51 21.49 48 48 48h416c26.51 0 48-21.49 48-48V176c0-26.51-21.49-48-48-48H272l-54.63-54.63c-6-6-14.14-9.37-22.63-9.37H48z";

const EVENT_BUTTON_CLASS_ARCHIVED =
  "flex-shrink-0  md:ml-3 inline-flex items-center px-4 py-1.5 border border-transparent rounded-md shadow-sm text-sm font-medium text-white bg-sky-700 hover:bg-sky-800 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-offset-gray-800 focus:ring-white transition ease-in-out";
const EVENT_BUTTON_CLASS_ACTIVE =
  "flex-shrink-0  md:ml-3 inline-flex items-center px-4 py-1.5 border border-transparent rounded-md shadow-sm text-sm font-medium text-white bg-green-700 hover:bg-green-800 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-offset-gray-800 focus:ring-white transition ease-in-out";

const EVENT_STATUS_ACTIVE = 1;
const EVENT_STATUS_ARCHIVED = 2;
var folderIdsForActive = "";
var folderIdsForArchived = "";
var lastRefreshedDate = 0;

const EVENT_INPUT_ERROR_CLASS =
  "flex flex-row p-2 mb-2 mt-2 text-sm text-red-800 rounded-lg bg-red-50 dark:bg-gray-800 dark:text-red-400";

const BYTES_PER_GIGABYTE = 1073741824;
const BYTES_PER_KILOBYTE = 1024;
const BYTES_PER_MEGABYTE = 1048576;
const DIGITS_WHEN_ROUNDED = 1;

var eventInitial = jQuery("#defaulteventfolderid").data("defaulteventfolderid"); //1
var currentEventFolder;
var firstLoad = true;
var incomingGetRequest = false;
var currentSelection = "";

var DEFAULT_EVENT_FOLDER_ID = "";
var summaryFieldsMap = new Map();
var defaultEventId;
function getInitialSummaryFieldsMapFileInfo() {
  var params = jQuery.extend({}, doAjax_params_default);
  params["url"] = getResponseHubURL(baseURL) + "/eventFolders/summaryFields";
  params["async"] = false;
  //populates the map with both active and archived folders
  doAjax(params)
    .then(function (json) {
      if (jQuery.isArray(json) && json.length >= 0) {
        jQuery.each(json, function (i, e) {
          summaryFieldsMap.set(e.folderId, e);
        });
      }
      eventInitial = getFirstEventFolderId();
      if (eventInitial) {
        defaultEventId = eventInitial;
        enableAllActiveEvents(eventInitial);

        jQuery("#" + EVENT_BUTTONS_PARENT_ID + " > a").on(
          "keydown",
          handleEventFolderKeydownOrClick
        );
        jQuery("#" + EVENT_BUTTONS_PARENT_ID + " > a").on(
          "click",
          handleEventFolderKeydownOrClick
        );
      }
    })
    .catch(function (err) {
      console.log(params["url"]);
      console.log(params);
      console.log(err);
    });
}

function getSummaryFieldsMapFileInfo(eventId, action, rownum, colnum) {
  var params = jQuery.extend({}, doAjax_params_default);
  params["url"] =
    getResponseHubURL(baseURL) +
    "/eventFolders/summaryField/" +
    String(eventInitial);
  params["async"] = false;
  //populates the map with both active and archived folders
  doAjax(params)
    .then(function (json) {
      if (jQuery.isArray(json) && json.length >= 0) {
        jQuery.each(json, function (i, e) {
          summaryFieldsMap.set(e.folderId, e);
        });
      }
      eventSelect(eventId, action, rownum, colnum);
    })
    .catch(function (err) {
      console.log(params["url"]);
      console.log(params);
      console.log(err);
    });
}

var currentActiveEventId;
function eventSelect(eventId, action, rownum, colnum) {
  currentActiveEventId = eventId;
  if (0 === eventId) {
    if (jQuery("#eventFolderButtons").children().length === 0) {
      setEventFolderName("");
      return;
    }
    var defaultActiveEvents = jQuery("#defaultactiveevents").data(
      "defaultactiveevents"
    );
    var eventFolderButton;
    if (defaultActiveEvents) {
      eventFolderButton = jQuery("#eventFolderButtons").children().first();
    } else {
      eventFolderButton = jQuery("#eventFolderButtons").children().last();
    }
    eventFolderButton.trigger("click");
    return;
  }
  jQuery("#addFile").val(eventId);
  jQuery("#addFolder").val(eventId);
  enableSelectedActiveEvent(eventId, action, rownum, colnum);
  return false;
}

function filterFiles(eventId) {
  jQuery("#attachmentTable").DataTable().draw();
  setEventId(eventId);
}

function setEventId(eventId) {
  eventInitial = eventId;
  filterMap.set("eventId", eventInitial);
}

function setEventFolderName(name) {
  jQuery("#eventFolderName").text(name);
}

function getFirstEventFolderId() {
  let id = jQuery("#eventFolderButtons").children().first().attr("id");
  if (id) {
    let actionIndex = id.lastIndexOf("_") + 1;
    id = id.substring(actionIndex);
  }
  return id;
}

function enableSelectedActiveEvent(eventId, action, rownum, colnum) {
  let eventFolder = jQuery("#eventFolder_" + eventId);

  updateFolderButtonsSummaryFields(eventId);
  getLatestRefreshedDate(eventId);

  removeSelectedActiveEvent();
  eventFolder.addClass(ST_SELECTED_ACTIVE_EVENT);
  eventFolder.attr("aria-pressed", "true");
  currentEventFolder = eventFolder;

  setEventId(eventId);
  pageNo = 0;
  refreshRows(
    "attachmentTable",
    generateRequestorBaseURL(baseURL) + "/dashboard",
    action,
    rownum,
    colnum
  );

  let folderButtonName = jQuery("#folderButtonName_" + eventId).text();
  setEventFolderName(folderButtonName);
}

function removeSelectedActiveEvent() {
  if (!!currentEventFolder) {
    jQuery(currentEventFolder).removeClass(ST_SELECTED_ACTIVE_EVENT);
    jQuery(currentEventFolder).attr("aria-pressed", "false");
  }
}

function enableAllActiveEvents(eventId) {
  var n = 1;
  var folderButtonName;
  jQuery("#eventFolderButtons > a").each(function () {
    n = jQuery(this).attr("id");
    var actionIndex = n.lastIndexOf("_") + 1;
    n = n.substring(actionIndex);
    updateFolderButtonsSummaryFields(n);
    getLatestRefreshedDate(n);
    if (Number(n) == eventId) {
      removeSelectedActiveEvent();
      jQuery(this).addClass(ST_SELECTED_ACTIVE_EVENT);
      jQuery(this).attr("aria-pressed", "true");
      currentEventFolder = jQuery(this);
      setEventId(eventId);
      pageNo = 0;
      refreshRows(
        "attachmentTable",
        generateRequestorBaseURL(baseURL) + "/dashboard"
      );
      setEventFolderName(jQuery("#folderButtonName_" + eventId).text());
    }
  });
  refreshTimestamp();
}

function getLatestRefreshedDate(eventId) {
  var folderId = Number(eventId);
  if (folderId != null || folderId != undefined) {
    if (summaryFieldsMap.get(folderId) != undefined) {
      if (summaryFieldsMap.get(folderId).lastUpdateDate > lastRefreshedDate) {
        lastRefreshedDate = summaryFieldsMap.get(folderId).lastUpdateDate;
      }
    }
  }
}

function refreshTimestamp() {
  let options = {
    timeZone: "UTC",
    year: "numeric",
    month: "long",
    day: "numeric",
    hour: "numeric",
    minute: "numeric",
  };
  let latest =
    "en" === SDP_LANG
      ? new Date(lastRefreshedDate).toLocaleDateString("en-CA", options)
      : new Date(lastRefreshedDate).toLocaleDateString("fr-CA", options);
  let text = "en" === SDP_LANG ? "Last Updated " : "Dernière mise à jour ";
  text += latest;
  jQuery("#nationalDocumentRepositoryLatestRefresh").text(text);
}

function updateFolderButtonsSummaryFields(eventId) {
  var folderId = Number(eventId);
  var filesSizeText = "";
  var totalFileSizeInBytes = 0;
  var lastModifiedText = "";
  var options = { year: "numeric", month: "long", day: "numeric" };
  let lan = "en" === SDP_LANG;

  filesSizeText = lan ? "0 Files" : "0 Dossiers";
  if (summaryFieldsMap.has(folderId)) {
    lastModifiedText = lan ? "Modified " : "Modifié ";
    filesSizeText =
      summaryFieldsMap.get(folderId).totalCount +
      (lan ? " Files" : " Dossiers");
    totalFileSizeInBytes = Number(summaryFieldsMap.get(folderId).totalFileSize);
    if (totalFileSizeInBytes > 0) {
      if (totalFileSizeInBytes >= BYTES_PER_GIGABYTE)
        filesSizeText =
          filesSizeText +
          " - " +
          parseFloat(totalFileSizeInBytes / BYTES_PER_GIGABYTE).toFixed(
            DIGITS_WHEN_ROUNDED
          ) +
          "GB";
      if (
        totalFileSizeInBytes >= BYTES_PER_MEGABYTE &&
        totalFileSizeInBytes < BYTES_PER_GIGABYTE
      )
        filesSizeText =
          filesSizeText +
          " - " +
          parseFloat(totalFileSizeInBytes / BYTES_PER_MEGABYTE).toFixed(
            DIGITS_WHEN_ROUNDED
          ) +
          "MB";
      if (
        totalFileSizeInBytes >= BYTES_PER_KILOBYTE &&
        totalFileSizeInBytes < BYTES_PER_MEGABYTE
      )
        filesSizeText =
          filesSizeText +
          " - " +
          parseFloat(totalFileSizeInBytes / BYTES_PER_KILOBYTE).toFixed(
            DIGITS_WHEN_ROUNDED
          ) +
          "KB";
      if (totalFileSizeInBytes > 0 && totalFileSizeInBytes < BYTES_PER_KILOBYTE)
        filesSizeText = filesSizeText + " - " + totalFileSizeInBytes + "B";
    }
    if (lan)
      lastModifiedText =
        lastModifiedText +
        new Date(
          summaryFieldsMap.get(folderId).lastUpdateDate
        ).toLocaleDateString("en-CA", options);
    else
      lastModifiedText =
        lastModifiedText +
        new Date(
          summaryFieldsMap.get(folderId).lastUpdateDate
        ).toLocaleDateString("fr-CA", options);
  }

  jQuery("#filesSummaryField_" + folderId).text(filesSizeText);
  jQuery("#lastModifiedSummaryField_" + folderId).text(lastModifiedText);
}

jQuery(document).ready(function () {
  jQuery("#addFile_submitBtn").click(async function () {
    let valid = await validateEventFile();
    if (valid) {
      await clearAddFileErrors();
      jQuery("#fileUploadSubmit").submit();
    } else {
      return false;
    }
  });

  jQuery("#addEventFolder_submitBtn").click(function () {
    if (validateEventFolder()) saveEventFolder();
    else return false;
  });

  DEFAULT_EVENT_FOLDER_ID = jQuery("#defaulteventfolderid").data(
    "defaulteventfolderid"
  );
  getInitialSummaryFieldsMapFileInfo();
});

jQuery(document).keydown(async function (event) {
  if (event.keyCode == 27) {
    if (!jQuery("#eventFolderPanel").hasClass("hidden")) {
      event.preventDefault();
      resetAddEventFolderForm();
      clearAddEventFolderErrors();
    }
    if (!jQuery("#fileUploadArea").hasClass("hidden")) {
      event.preventDefault();
      await clearAddFile();
      jQuery("#fileUploadArea").addClass("hidden");
      jQuery("#addFile").focus();
    }
    if (!jQuery("#eventFolderList").hasClass("hidden")) {
      event.preventDefault();
      jQuery("#eventFolderList").addClass("hidden");
      jQuery("#manageEventFolder").focus();
    }
    if (!jQuery("#deleteFileConfirmation").hasClass("hidden")) {
      jQuery("#deleteFileConfirmation").addClass("hidden");
      jQuery("#" + currentSelection.id).focus();
    }
  }
});
async function submitForm(form) {
  var formData = new FormData(form[0]);
  let token = jQuery("#_csrf").val();
  jQuery.ajax({
    url: form.attr("action"),
    type: form.attr("method"),
    data: formData,
    dataType: "text",
    contentType: "multipart/form-data",
    async: true,
    processData: false,
    contentType: false,
    success: function (response) {
      toggleGetRequest(true);
      if (form[0].name === "fileUploadSubmit") {
        let eventValue = jQuery("#responseEvent")[0].value;
        setEventId(Number(eventValue));
        //clearAddFile();
      }
      refreshTable("ADDFILE", -1, -1);
    },
    error: async function (xhr) {
      await clearAddFile();
      console.log(
        "Request Status: " +
          xhr.status +
          " Status Text: " +
          xhr.statusText +
          " " +
          xhr.responseText
      );
    },
  });
}

function showGeneralAddFileError(errorMsg) {
  jQuery("#fileUploadForm-error").text(errorMsg);
  jQuery("#fileUploadForm-error").removeClass("hidden");
  jQuery("#fileUploadForm-error").addClass("flex");
}

async function validateEventFile() {
  await clearAddFileErrors();
  let msg = "";
  let eventValue = jQuery("#responseEvent")[0].value;
  let checked = jQuery("#addFile_checkbox").prop("checked");
  let isValid = true;
  if (uploadedFiles.length == 0) {
    msg =
      "en" === SDP_LANG
        ? "You must upload at least a file"
        : "Vous devez télécharger au moins un fichier";
    showGeneralAddFileError(msg);
    isValid = false;
  }
  let scanned = true;
  if (areScannedFilesClean() === 1) {
    msg =
      "en" === SDP_LANG
        ? "You must remove malicous files before uploading."
        : "Vous devez supprimer les fichiers malveillants avant de les télécharger";
    showGeneralAddFileError(msg);
    scanned = false;
  } else if (areScannedFilesClean() === 2) {
    msg =
      "en" === SDP_LANG
        ? "You must wait for all files to be uploaded."
        : "Vous devez attendre que tous les fichiers soient téléchargés";
    showGeneralAddFileError(msg);
    scanned = false;
  }
  let needToShowGeneralError = isValid && scanned;
  if (eventValue === "") {
    msg =
      "en" === SDP_LANG
        ? "You must select an event folder"
        : "Vous devez sélectionner un dossier d’événements";
    displayFieldError({
      fieldName: "responseEvent",
      defaultMessage: "NotNull",
      message: msg,
    });
    isValid = false;
  }

  if (!checked) {
    msg =
      "en" === SDP_LANG
        ? "You must agree to the terms provided"
        : "Vous devez accepter les conditions fournies";
    displayFieldError({ fieldName: "addFile_checkbox", message: msg });
    isValid = false;
  }
  if (!isValid && needToShowGeneralError) {
    const msg =
      SDP_LANG === "fr"
        ? "Veuillez corriger toutes les erreurs avant de pouvoir télécharger des fichiers"
        : "Please fix all errors before you may Upload Files";
    showGeneralAddFileError(msg);
  }
  return isValid && scanned;
}

async function clearAddFileErrors() {
  const errorSpans = jQuery("#fileUploadSubmit").find("span.error-msg");
  errorSpans.each((i, errorSpan) => {
    jQuery(errorSpan).html("");
    jQuery(errorSpan).removeClass(EVENT_INPUT_ERROR_CLASS);
  });
  jQuery("#fileUploadSubmit")
    .find("[aria-invalid]")
    .each((i, field) => {
      jQuery(field).removeAttr("aria-invalid");
    });
  jQuery("#fileUploadForm-error").text("");
  jQuery("#fileUploadForm-error").addClass("hidden");
  jQuery("#fileUploadForm-error").removeClass("flex");
  await delay(100);
}

async function clearAddFile() {
  removeAllFiles();
  await clearAddFileErrors();
  jQuery("#fileUploadSubmit")[0].reset();
}

function setCurrentSelection(button, fileName) {
  currentSelection = button;
  jQuery("#deleteFileConfirmation").removeClass("hidden");
  jQuery("#currentSelectedFile").focus();
  jQuery("#currentSelectedFile").val(fileName);
}

function showDeleteFolderMessage(buttonHTML, folderId) {
  currentSelection = buttonHTML;
  jQuery("#deleteFolder_confirmBtn").attr(
    "onClick",
    "deleteEventFolder(this," + "'" + folderId + "'" + ")"
  );
  jQuery("#deleteEventFolderConfirmation").removeClass("hidden");
  //jQuery("#deleteFolder_confirmBtn").focus();
  jQuery("#deleteEventFolderConfirmation").focus();
}

function hideDeleteFolderMessage() {
  jQuery("#" + currentSelection.id).focus();
  jQuery("#deleteEventFolderConfirmation").addClass("hidden");
  jQuery("#deleteFolder_cancelBtn").removeClass("hidden");
  jQuery("#deleteFolder_confirmBtn").removeClass("hidden");
  jQuery("#deleteFolder_okBtn").addClass("hidden");
  jQuery("#deleteEventFolder-warning").addClass("hidden");
  jQuery("#deleteEventFolder-desc").removeClass("hidden");
}

function displayDeleteFolderMessageError() {
  jQuery("#deleteFolder_okBtn").removeClass("hidden");
  jQuery("#deleteFolder_cancelBtn").addClass("hidden");
  jQuery("#deleteFolder_confirmBtn").addClass("hidden");
  jQuery("#deleteEventFolder-desc").addClass("hidden");
  jQuery("#deleteEventFolder-warning").removeClass("hidden");
  jQuery("#deleteFolder_okBtn").focus();
}

jQuery("#deleteFolder_dismissBtn").on("click", (event) => {
  hideDeleteFolderMessage();
});

jQuery("#deleteFolder_cancelBtn").on("click", (event) => {
  hideDeleteFolderMessage();
});

jQuery("#deleteFolder_okBtn").on("click", (event) => {
  hideDeleteFolderMessage();
});

jQuery("#responseEvent").on("change", function (e) {
  jQuery("#addFile_submitBtn").attr("aria-disabled", false);
});

jQuery("#responseEvent").on("keypress", function (e) {
  jQuery("#addFile_submitBtn").attr("aria-disabled", false);
});

jQuery("form#fileUploadSubmit").on("submit", function (e) {
  e.preventDefault();
  jQuery("#fileUploadArea").addClass("hidden");
  submitForm(jQuery("form#fileUploadSubmit"));
  return false;
});

function changeCheckboxAriaChecked() {
  const item = document.getElementById("addFile_checkbox");
  const checked = item.getAttribute("aria-checked");

  if (checked === "true") {
    item.setAttribute("aria-checked", "false");
  } else {
    item.setAttribute("aria-checked", "true");
  }
}

/*redirect last tab to first input for delete event folder modal*/
jQuery("#deleteFolder_cancelBtn").on("keydown", function (e) {
  if (e.which === 9 && !e.shiftKey) {
    e.preventDefault();
    jQuery("#deleteFolder_dismissBtn").focus();
  }
});

/*redirect last tab to first input for delete event folder modal*/
jQuery("#deleteFolder_okBtn").on("keydown", function (e) {
  if (e.which === 9 && !e.shiftKey) {
    e.preventDefault();
    jQuery("#deleteFolder_dismissBtn").focus();
  }
});

/*redirect first shift+tab to last input for delete event folder modal*/
jQuery("#deleteFolder_dismissBtn").on("keydown", function (e) {
  if (e.which === 9 && e.shiftKey) {
    e.preventDefault();
    if (jQuery("#deleteFolder_okBtn").is(":visible"))
      jQuery("#deleteFolder_okBtn").focus();
    else jQuery("#deleteFolder_cancelBtn").focus();
  }
});

/*redirect last tab to first input for delete file modal*/
jQuery("#deleteFile_cancelBtn").on("keydown", function (e) {
  if (e.which === 9 && !e.shiftKey) {
    e.preventDefault();
    jQuery("#deleteFile_dismissBtn").focus();
  }
});

/*redirect first shift+tab to last input for delete file modal*/
jQuery("#deleteFile_dismissBtn").on("keydown", function (e) {
  if (e.which === 9 && e.shiftKey) {
    e.preventDefault();
    jQuery("#deleteFile_cancelBtn").focus();
  }
});

jQuery("#deleteFile_cancelBtn").on("click", (event) => {
  jQuery("#deleteFileConfirmation").addClass("hidden");
  jQuery("#" + currentSelection.id).focus();
});

jQuery("#deleteFile_dismissBtn").on("click", (event) => {
  jQuery("#deleteFileConfirmation").addClass("hidden");
  jQuery("#" + currentSelection.id).focus();
});

jQuery("#deleteFile_confirmBtn").on("click", (event) => {
  deleteEventFolderFile();
  jQuery("#currentSelectedFile").val("");
  currentSelection = "";
  jQuery("#deleteFileConfirmation").addClass("hidden");
});

/*redirect last tab to first input for add file modal*/
jQuery("#addFile_cancelBtn").on("keydown", function (e) {
  if (e.which === 9 && !e.shiftKey) {
    e.preventDefault();
    jQuery("#addFile_dismissBtn").focus();
  }
});

/*redirect first shift+tab to last input for add file modal*/
jQuery("#addFile_dismissBtn").on("keydown", function (e) {
  if (e.which === 9 && e.shiftKey) {
    e.preventDefault();
    jQuery("#addFile_cancelBtn").focus();
  }
});

jQuery("#addFile").on("click", async (event) => {
  event.preventDefault();
  await clearAddFile();
  jQuery("#fileUploadArea").removeClass("hidden");
  getEventFoldersByStatus(
    EVENT_STATUS_ACTIVE + "," + EVENT_STATUS_ARCHIVED,
    "fileUploadPanel"
  );
  jQuery("#file-upload").focus();
});

jQuery("#addFile_cancelBtn").on("click", async (event) => {
  event.preventDefault();
  await clearAddFile();
  jQuery("#fileUploadArea").addClass("hidden");
  jQuery("#addFile").focus();
});

jQuery("#addFile_dismissBtn").on("click", async (event) => {
  event.preventDefault();
  await clearAddFile();
  jQuery("#fileUploadArea").addClass("hidden");
  jQuery("#addFile").focus();
});

/*redirect last tab to first input for add event modal*/
jQuery("#addEventFolder_cancelBtn").on("keydown", function (e) {
  if (e.which === 9 && !e.shiftKey) {
    e.preventDefault();
    jQuery("#addEventFolder_dismissBtn").focus();
  }
});

/*redirect first shift+tab to last input for add event modal*/
jQuery("#addEventFolder_dismissBtn").on("keydown", function (e) {
  if (e.which === 9 && e.shiftKey) {
    e.preventDefault();
    jQuery("#addEventFolder_cancelBtn").focus();
  }
});

jQuery("#addEventFolder").on("click", (event) => {
  event.preventDefault();
  jQuery("#eventFolderPanel").removeClass("hidden");
  jQuery("#folderNameEng").focus();
});

jQuery("#addEventFolder_cancelBtn").on("click", (event) => {
  event.preventDefault();
  resetAddEventFolderForm();
  clearAddEventFolderErrors();
});

jQuery("#addEventFolder_dismissBtn").on("click", (event) => {
  event.preventDefault();
  resetAddEventFolderForm();
  clearAddEventFolderErrors();
});

function resetAddEventFolderForm() {
  jQuery("#eventFolderPanel").addClass("hidden");
  jQuery("#addEventFolder").focus();
  jQuery("#addEventFolderForm").trigger("reset");
}

function showGeneralAddEventFolderError() {
  const msg =
    SDP_LANG === "fr"
      ? "Veuillez corriger toutes les erreurs avant de pouvoir ajouter un dossier"
      : "Please fix all errors before you may Add Folder";
  jQuery("#addEventFolder-error").text(msg);
  jQuery("#addEventFolder-error").removeClass("hidden");
  jQuery("#addEventFolder-error").addClass("flex");
}

async function clearGeneralAddEventFolderError() {
  jQuery("#addEventFolder-error").text("");
  jQuery("#addEventFolder-error").addClass("hidden");
  jQuery("#addEventFolder-error").removeClass("flex");
  await delay(100);
}

function clearAddEventFolderErrors() {
  clearGeneralAddEventFolderError();
  const errorSpans = jQuery("#addEventFolderForm").find("span.error-msg");
  errorSpans.each((i, errorSpan) => {
    jQuery(errorSpan).html("");
    jQuery(errorSpan).removeClass(EVENT_INPUT_ERROR_CLASS);
  });
  jQuery("#addEventFolderForm")
    .find("[aria-invalid]")
    .each((i, field) => {
      jQuery(field).removeAttr("aria-invalid");
    });
}

function getEventFoldersByStatus(status, renderTarget) {
  var params = jQuery.extend({}, doAjax_params_default);
  params["url"] = getResponseHubURL(baseURL) + "/eventFolders/status/" + status;
  params["async"] = false;
  renderSpinner("eventFolderTable");
  doAjax(params)
    .then(function (json) {
      if (jQuery.isArray(json) && json.length >= 0) {
        renderEventFolders(json, renderTarget);
      }
      jQuery("#select-status1").focus();
    })
    .catch(function (err) {
      console.log(params["url"]);
      console.log(params);
      console.log(err);
    });
}

/*redirect last tab to first input for manage event modal*/
jQuery("#manageEventFolder_cancelBtn").on("keydown", function (e) {
  if (e.which === 9 && !e.shiftKey) {
    e.preventDefault();
    jQuery("#manageEventFolder_dismissBtn").focus();
  }
});

/*redirect first shift+tab to last input for manage event modal*/
jQuery("#manageEventFolder_dismissBtn").on("keydown", function (e) {
  if (e.which === 9 && e.shiftKey) {
    e.preventDefault();
    jQuery("#manageEventFolder_cancelBtn").focus();
  }
});

jQuery("#manageEventFolder").on("click", (event) => {
  event.preventDefault();
  jQuery("#eventFolderList").removeClass("hidden");
  getEventFoldersByStatus(
    EVENT_STATUS_ACTIVE + "," + EVENT_STATUS_ARCHIVED,
    "eventFolderTable"
  );
});

jQuery("#manageEventFolder_cancelBtn").on("click", (event) => {
  event.preventDefault();
  jQuery("#eventFolderList").addClass("hidden");
  jQuery("#manageEventFolder").focus();
});

jQuery("#manageEventFolder_dismissBtn").on("click", (event) => {
  event.preventDefault();
  jQuery("#eventFolderList").addClass("hidden");
  jQuery("#manageEventFolder").focus();
});

jQuery("#manageEventFolder_submitBtn").click(function () {
  if (validateEventStatusUpdate()) {
    updateEventsStatus();
    jQuery("#eventFolderList").addClass("hidden");
    jQuery("#manageEventFolder").focus();
  } else return false;
});

jQuery("#toggleEventView").on("click", (event) => {
  event.preventDefault();
  var defaultActiveEvents = jQuery("#defaultactiveevents").data(
    "defaultactiveevents"
  );
  var span = jQuery("#toggleEventView").children().last();
  if (defaultActiveEvents) {
    span.text(jQuery("#viewactiveevents").data("viewactiveevents"));
    jQuery("#toggleEventView").removeClass(EVENT_BUTTON_CLASS_ARCHIVED);
    jQuery("#toggleEventView").addClass(EVENT_BUTTON_CLASS_ACTIVE);
    refreshEventFolders(0, EVENT_STATUS_ARCHIVED);
    jQuery(".toggleEventView").text(
      jQuery("#archivedeventslabel").data("archivedeventslabel")
    );
  } else {
    span.text(jQuery("#viewarchivedevents").data("viewarchivedevents"));
    jQuery("#toggleEventView").removeClass(EVENT_BUTTON_CLASS_ACTIVE);
    jQuery("#toggleEventView").addClass(EVENT_BUTTON_CLASS_ARCHIVED);
    refreshEventFolders(0, EVENT_STATUS_ACTIVE);
    jQuery(".toggleEventView").text(
      jQuery("#activeeventslabel").data("activeeventslabel")
    );
  }

  jQuery("#defaultactiveevents").data(
    "defaultactiveevents",
    !defaultActiveEvents
  );
});

function updateEventsStatus() {
  var currentEventFolderView = jQuery(".toggleEventView").text();
  if (folderIdsForActive.length > 0)
    jQuery
      .ajax({
        url:
          getResponseHubURL(baseURL) +
          "/eventFolders/" +
          folderIdsForActive +
          "/status/" +
          EVENT_STATUS_ACTIVE,
        type: "put",
        dataType: "json",
        processData: false,
        async: true,
        beforeSend: function (xhr) {
          xhr.setRequestHeader("X-CSRF-Token", jQuery("#_csrf").val());
        },
        statusCode: {
          406: function (xhr) {
            processEventFieldErrors(jQuery.parseJSON(xhr.responseText));
          },
        },
      })
      .done(function (data) {
        if (
          currentEventFolderView ===
          jQuery("#activeeventslabel").data("activeeventslabel")
        ) {
          refreshEventFolders(0, EVENT_STATUS_ACTIVE);
        }
        if (
          currentEventFolderView ===
          jQuery("#archivedeventslabel").data("archivedeventslabel")
        ) {
          refreshEventFolders(0, EVENT_STATUS_ARCHIVED);
        }
        folderIdsForActive = "";
      })
      .fail(function (xhr) {
        if (isNumber(xhr.status) && xhr.status == 406);
        else console.log("Failure! Please contact your System Administrator.");
      });

  if (folderIdsForArchived.length > 0)
    jQuery
      .ajax({
        url:
          getResponseHubURL(baseURL) +
          "/eventFolders/" +
          folderIdsForArchived +
          "/status/" +
          EVENT_STATUS_ARCHIVED,
        type: "put",
        dataType: "json",
        processData: false,
        async: true,
        beforeSend: function (xhr) {
          xhr.setRequestHeader("X-CSRF-Token", jQuery("#_csrf").val());
        },
        statusCode: {
          406: function (xhr) {
            processEventFieldErrors(jQuery.parseJSON(xhr.responseText));
          },
        },
      })
      .done(function (data) {
        if (
          currentEventFolderView ===
          jQuery("#archivedeventslabel").data("archivedeventslabel")
        ) {
          refreshEventFolders(0, EVENT_STATUS_ARCHIVED);
        }
        if (
          currentEventFolderView ===
          jQuery("#activeeventslabel").data("activeeventslabel")
        ) {
          refreshEventFolders(0, EVENT_STATUS_ACTIVE);
        }

        folderIdsForArchived = "";
      })
      .fail(function (xhr) {
        if (isNumber(xhr.status) && xhr.status == 406);
        else console.log("Failure! Please contact your System Administrator.");
      });
}

function validateEventStatusUpdate() {
  var eventFolderRows = jQuery("#eventFolderTable tbody tr");
  if (eventFolderRows.length > 0) {
    eventFolderRows.each(function () {
      var sc = jQuery(this).children(".statusColumn");
      var selectedValue = jQuery(sc).children(":first").find(":selected").val();
      var currentValue = jQuery(sc).children(":last").val();
      if (
        typeof selectedValue !== "undefined" &&
        selectedValue != currentValue
      ) {
        if (EVENT_STATUS_ACTIVE == selectedValue) {
          if (folderIdsForActive.length == 0)
            folderIdsForActive =
              folderIdsForActive + jQuery(this).data("eventfolderid");
          else
            folderIdsForActive =
              folderIdsForActive + "," + jQuery(this).data("eventfolderid");
        }

        if (EVENT_STATUS_ARCHIVED == selectedValue) {
          if (folderIdsForArchived.length == 0)
            folderIdsForArchived =
              folderIdsForArchived + jQuery(this).data("eventfolderid");
          else
            folderIdsForArchived =
              folderIdsForArchived + "," + jQuery(this).data("eventfolderid");
        }
      }
    });
  }
  return true;
}

function validateEventFolder() {
  var folderName = jQuery("#folderNameEng").val();
  jQuery("#folderNameFrc").val(folderName); //TODO
  clearAddEventFolderErrors();
  return true;
}
function saveEventFolder() {
  var form_data = jQuery("#addEventFolderForm").serialize();
  jQuery
    .ajax({
      url: getResponseHubURL(baseURL) + "/eventFolderCreate",
      type: "post",
      data: form_data,
      dataType: "json",
      processData: false,
      async: true,
      beforeSend: function (xhr) {
        xhr.setRequestHeader("X-CSRF-Token", jQuery("#_csrf").val());
      },
      statusCode: {
        406: function (xhr) {
          processEventFieldErrors(jQuery.parseJSON(xhr.responseText));
        },
      },
    })
    .done(function (data) {
      const objon = jQuery.parseJSON(JSON.stringify(data));
      if (objon !== undefined) {
        processEventFolders(objon);
        jQuery("#addEventFolderForm")[0].reset();
      }
      resetAddEventFolderForm();
    })
    .fail(function (xhr) {
      if (isNumber(xhr.status) && xhr.status == 406);
      else console.log("Failure! Please contact your System Administrator.");
    });
}

function displayFieldError(fieldError) {
  if (fieldError.fieldName) {
    const label = jQuery("#" + fieldError.fieldName)
      .closest("form")
      .find("label[for='" + fieldError.fieldName + "']");
    let errorSpan = label?.find("span.error-msg");
    if (!errorSpan || errorSpan.length === 0) {
      errorSpan = jQuery("#" + fieldError.fieldName)
        .closest("form")
        .find('span[data-for="' + fieldError.fieldName + '"]');
    }
    errorSpan.children("span:first").remove();
    errorSpan.removeClass(EVENT_INPUT_ERROR_CLASS);
    errorSpan.addClass(EVENT_INPUT_ERROR_CLASS);
    errorSpan.append(
      '<span class="font-medium">' + fieldError.message + "</span>"
    );
    jQuery("#" + fieldError.fieldName).removeAttr("aria-invalid");
    if (
      fieldError.defaultMessage !== "NotBlank" &&
      fieldError.defaultMessage === "NotNull" &&
      fieldError.defaultMessage === "NotEmpty"
    ) {
      jQuery("#" + fieldError.fieldName).attr("aria-invalid", "true");
    }
  }
}

function processEventFieldErrors(fieldErrors) {
  if (Object.keys(fieldErrors).length > 0) {
    clearGeneralAddEventFolderError();
    Object.keys(fieldErrors).forEach((id) => {
      const errors = fieldErrors[id];
      const requiredError = errors.find(
        (err) =>
          err.defaultMessage === "NotBlank" ||
          err.defaultMessage === "NotNull" ||
          err.defaultMessage === "NotEmpty"
      );
      if (requiredError) {
        displayFieldError(requiredError);
      } else {
        displayFieldError(errors[0]);
      }
    });
    showGeneralAddEventFolderError();
  }
}

function processEventFolders(eventObj) {
  var folderId = eventObj.folderId;
  if (isNumber(folderId)) {
    refreshEventFolders(folderId, eventObj.status);
    jQuery("#status").val("");
    jQuery("#eventFolderPanel").addClass("hidden");
  }
  currentActiveEventId = folderId;
}

function refreshEventFolders(folderId, status) {
  var params = jQuery.extend({}, doAjax_params_default);
  params["url"] = getResponseHubURL(baseURL) + "/eventFolders/status/" + status;
  params["async"] = false;
  renderSpinner("eventFolderTable");
  doAjax(params)
    .then(function (json) {
      if (jQuery.isArray(json) && json.length >= 0) {
        jQuery("#" + EVENT_BUTTONS_PARENT_ID).empty();
        renderEventFolders(json, "eventFolderButtons");
        if (folderId !== 0) eventInitial = folderId;
        else eventInitial = getFirstEventFolderId();
        enableAllActiveEvents(eventInitial);
        var ids = json.map((e) => e.folderId);
        defaultEventId = Math.min(...ids);
      }
    })
    .catch(function (err) {
      console.log(params["url"]);
      console.log(params);
      console.log(err);
    });
}
var eventFolderTable;
function renderEventFolders(events, section) {
  switch (section) {
    case "eventFolderButtons":
      if (events.length > 0) {
        jQuery("#nofoldersId").addClass("hidden");
        jQuery("#folderControlBar").removeClass("hidden");
        jQuery("#attachmentList").removeClass("hidden");
        jQuery.each(events, function (i, e) {
          renderEventFolderButtons(e);
        });
        jQuery("#" + EVENT_BUTTONS_PARENT_ID + " > a").on(
          "keydown",
          handleEventFolderKeydownOrClick
        );
        jQuery("#" + EVENT_BUTTONS_PARENT_ID + " > a").on(
          "click",
          handleEventFolderKeydownOrClick
        );
      } else {
        jQuery("#nofoldersId").removeClass("hidden");
        jQuery("#folderControlBar").addClass("hidden");
        jQuery("#attachmentList").addClass("hidden");
      }
      break;
    case "eventFolderTable":
      if (eventFolderTable) {
        eventFolderTable.destroy();
      }
      const options = { year: "numeric", month: "long", day: "numeric" };
      eventFolderTable = jQuery("#eventFolderTable").DataTable(
        {
          data: events,
          language: {
            url: "js/datatables/dt.language-" + SDP_LANG + ".json",
          },
          fixedHeader: false,
          ordering: false,
          paging: false,
          searching: false,
          info: false,
          createdRow: function (row, data, dataIndex) {
            jQuery(row).attr("data-eventfolderid", data.folderId);
          },
          initComplete: function () {
            jQuery("#select-status1").focus();
          },
          responsive: {
            details: {
              type: "column",
              target: -1,
            },
          },
          columnDefs: [
            {
              className: "control",
              orderable: false,
              targets: -1,
            },
            {
              data: null,
              render: function (data) {
                //can't be button because then it expands and then collapses immediately when enter is pressed
                return expandIcon("eventFolderTable");
              },
              targets: -1,
            },
            {
              responsivePriority: 1,
              data: null,
              name: "folderName",
              render: (data) => {
                return SDP_LANG === "en"
                  ? data.folderNameEng
                  : data.folderNameFrc;
              },
              targets: 0,
            },
            {
              responsivePriority: 2,
              data: null,
              name: "files",
              render: (data) => {
                let numberOfFiles = 0;
                if (summaryFieldsMap.has(data.folderId)) {
                  numberOfFiles = summaryFieldsMap.get(
                    data.folderId
                  ).totalCount;
                }
                return numberOfFiles;
              },
              targets: 1,
            },
            {
              responsivePriority: 2,
              data: null,
              name: "size",
              render: (data) => {
                let totalFileSizeInBytes = 0;
                let filesSizeText = "";
                if (summaryFieldsMap.has(data.folderId)) {
                  totalFileSizeInBytes = Number(
                    summaryFieldsMap.get(data.folderId).totalFileSize
                  );
                  if (totalFileSizeInBytes >= BYTES_PER_GIGABYTE)
                    filesSizeText =
                      parseFloat(
                        totalFileSizeInBytes / BYTES_PER_GIGABYTE
                      ).toFixed(DIGITS_WHEN_ROUNDED) + "GB";
                  if (
                    totalFileSizeInBytes >= BYTES_PER_MEGABYTE &&
                    totalFileSizeInBytes < BYTES_PER_GIGABYTE
                  )
                    filesSizeText =
                      parseFloat(
                        totalFileSizeInBytes / BYTES_PER_MEGABYTE
                      ).toFixed(DIGITS_WHEN_ROUNDED) + "MB";
                  if (
                    totalFileSizeInBytes >= BYTES_PER_KILOBYTE &&
                    totalFileSizeInBytes < BYTES_PER_MEGABYTE
                  )
                    filesSizeText =
                      parseFloat(
                        totalFileSizeInBytes / BYTES_PER_KILOBYTE
                      ).toFixed(DIGITS_WHEN_ROUNDED) + "KB";
                  if (
                    totalFileSizeInBytes > 0 &&
                    totalFileSizeInBytes < BYTES_PER_KILOBYTE
                  )
                    filesSizeText = totalFileSizeInBytes + "B";
                }
                return filesSizeText;
              },
              targets: 2,
            },
            {
              responsivePriority: 2,
              data: null,
              name: "created",
              render: (data) => {
                let creationDate = "";
                if (data.creationDate) {
                  if ("en" === SDP_LANG) {
                    creationDate = new Date(
                      data.creationDate
                    ).toLocaleDateString("en-CA", options);
                  } else {
                    creationDate = new Date(
                      data.creationDate
                    ).toLocaleDateString("fr-CA", options);
                  }
                }
                return creationDate;
              },
              targets: 3,
            },
            {
              responsivePriority: 2,
              data: null,
              name: "lastUpdated",
              render: (data) => {
                let lastUpdated = "";
                if (summaryFieldsMap.has(data.folderId)) {
                  if ("en" === SDP_LANG) {
                    lastUpdated = new Date(
                      summaryFieldsMap.get(data.folderId).lastUpdateDate
                    ).toLocaleDateString("en-CA", options);
                  } else {
                    lastUpdated = new Date(
                      summaryFieldsMap.get(data.folderId).lastUpdateDate
                    ).toLocaleDateString("fr-CA", options);
                  }
                }
                return lastUpdated;
              },
              targets: 4,
            },
            {
              responsivePriority: 1,
              className: "statusColumn",
              data: null,
              name: "status",
              render: (data, type, row, meta) => {
                if (DEFAULT_EVENT_FOLDER_ID != data.folderId) {
                  let ddlActiveSelected = "";
                  let ddlArchivedeSelected = 'selected="selected"';
                  if (EVENT_STATUS_ACTIVE == data.status) {
                    ddlActiveSelected = 'selected="selected"';
                    ddlArchivedeSelected = "";
                  }
                  const folderIdColFragment =
                    ' <input type="hidden" value="' + data.status + '">';
                  let active = "en" === SDP_LANG ? "Active" : "Actif";
                  let archived = "en" === SDP_LANG ? "Archived" : "Archivé";
                  let ariaLabelText =
                    "en" === SDP_LANG
                      ? (data.status === 1 ? active : archived) + " status"
                      : "statut " + (data.status === 1 ? active : archived);
                  let statusSelectFragment =
                    '<select onchange="displayEventFolderStatusChange(this)" class="mt-1 block sm:text-xs border border-[#8B8D91] rounded-md shadow-[0_1px_2px_0_rgb(0,0,0,0.3)] py-2 px-3 focus:outline-none focus:ring-[#1CA33E] focus:ring-2 focus:border-white" ' +
                    'id="select-status' +
                    meta.row +
                    '" aria-label="' +
                    ariaLabelText +
                    '">' +
                    '<option value="1" ' +
                    ddlActiveSelected +
                    ">" +
                    active +
                    "</option>" +
                    '<option value="2" ' +
                    ddlArchivedeSelected +
                    ">" +
                    archived +
                    "</option>" +
                    "</select>";
                  return statusSelectFragment + folderIdColFragment;
                } else {
                  return "";
                }
              },
              targets: 5,
            },
            {
              responsivePriority: 1,
              data: null,
              name: "delete",
              render: (data) => {
                let deleteHtml = "";
                if (DEFAULT_EVENT_FOLDER_ID != data.folderId) {
                  const deleteFolderAria =
                    "en" === SDP_LANG
                      ? "Delete folder " + data.folderNameEng
                      : "Supprimer le dossier " + data.folderNameFrc;
                  deleteHtml =
                    '<a id="deleteEvent-' +
                    data.folderId +
                    '" href="javascript:void(0);" onclick="showDeleteFolderMessage(this,' +
                    "'" +
                    data.folderId +
                    "'" +
                    ')" aria-label="' +
                    deleteFolderAria +
                    '"   class="flex flex-row text-gray-500 hover:text-red-700">' +
                    '  <svg aria-hidden="true" class="ml-4 mr-4 h-4 w-4 my-auto" fill="currentColor" viewBox="0 0 512 512" xmlns="http://www.w3.org/2000/svg">' +
                    '   <path clip-rule="evenodd" d="M0 84V56c0-13.3 10.7-24 24-24h112l9.4-18.7c4-8.2 12.3-13.3 21.4-13.3h114.3c9.1 0 17.4 5.1 21.5 13.3L312 32h112c13.3 0 24 10.7 24 24v28c0 6.6-5.4 12-12 12H12C5.4 96 0 90.6 0 84zm415.2 56.7L394.8 467c-1.6 25.3-22.6 45-47.9 45H101.1c-25.3 0-46.3-19.7-47.9-45L32.8 140.7c-.4-6.9 5.1-12.7 12-12.7h358.5c6.8 0 12.3 5.8 11.9 12.7z" fill-rule="evenodd"></path>' +
                    "  </svg>" +
                    "</a>";
                }
                return deleteHtml;
              },
              targets: 6,
            },
          ],
        },
        dataTableCallback()
      );

      eventFolderTable.on("draw", function () {
        //Set aria attributes on the th element
        jQuery("#eventFolderTable th").each(function (i) {
          var th = jQuery(this).closest("th");
          var label = jQuery(th).attr("id");
          jQuery(this).attr("aria-labelledby", label);
          jQuery(this).removeAttr("aria-label");
        });

        // Set aria attributes on the td.control element
        // which is responsible for expanding/collapsing the row details
        jQuery("#eventFolderTable td.control .toggle-row").each(function (i) {
          var tr = jQuery(this).closest("tr");
          var label = `${messageButtonExpandrow} ${messageButtonRow} ${tr[0].rowIndex}.`;
          jQuery(this).attr("aria-label", label);
          jQuery(this).attr("tabindex", "0");
        });

        //initialize all cells to have tabindex 0
        jQuery("#eventFolderTable td.text-left").each(function () {
          var tr = jQuery(this).closest("tr");
          var td =
            ("en" === SDP_LANG ? "Value: " : "Valeur: ") +
            (jQuery(this)[0].innerHTML == ""
              ? "en" === SDP_LANG
                ? "Blank"
                : "Blanc"
              : jQuery(this)[0].innerHTML);
          var label = `${messageButtonRow} ${tr[0].rowIndex}. ${td}.`;
          jQuery(this).attr("aria-label", label);
        });
      });

      jQuery("#productShipped tbody").on("click", "td.control", function () {
        rowExpandOrCollapse(jQuery(this), table);
      });
      break;
    case "fileUploadPanel":
      let curSelect = jQuery("#responseEvent")[0].selectedIndex;
      jQuery("#responseEvent option:not(:first)").remove();
      jQuery.each(events, function (i, e) {
        renderFileUploadPanel(e);
      });
      jQuery("#responseEvent")[0].selectedIndex = curSelect;
      break;
    default:
  }
}

function renderFileUploadPanel(e) {
  var eventName = "";
  if ("en" === SDP_LANG) {
    eventName = e.folderNameEng;
  } else {
    eventName = e.folderNameFrc;
  }
  const eventNameOptionFragment =
    '<option value="' + e.folderId + '">' + eventName + "</option>";
  jQuery("#responseEvent").append(eventNameOptionFragment);
}

function displayEventFolderStatusChange(buttonHTML) {
  let tr = buttonHTML.parentElement.parentElement;
  if (tr.className === "odd" || tr.className === "even") {
    buttonHTML.ariaLabel =
      "en" === SDP_LANG ? "Altered value. " : "Valeur altérée. ";
    tr.className = tr.className + " border-2 border-blue-500";
  } else {
    tr.className = tr.className.substring(
      0,
      tr.className.indexOf(" border-2 border-blue-500")
    );
  }
}

function renderEventFolderButtons(e) {
  let lan = "en" === SDP_LANG;
  let options = { year: "numeric", month: "long", day: "numeric" };
  var filesSizeText = "";
  var lastModifiedText = "";
  var svgHtmlFragment =
    '<div class="flex-shrink-0 h-10 w-10 text-indigo-600/50" id="folderButton_' +
    e.folderId +
    '">\n' +
    e.eventIcon +
    "\n</div>";
  var nameHtmlFragment =
    '<p class="text-sm font-medium text-gray-900 break-words"' +
    ' id="folderButtonName_' +
    e.folderId +
    '"' +
    ">";

  //used when switching between active and archive
  nameHtmlFragment =
    nameHtmlFragment + (lan ? e.folderNameEng : e.folderNameFrc);
  filesSizeText = lan ? "0 Files" : "0 Dossiers";
  if (summaryFieldsMap.has(e.folderId)) {
    lastModifiedText = lan ? "Modified " : "Modifié ";
    filesSizeText =
      summaryFieldsMap.get(e.folderId).totalCount +
      (lan ? " Files" : " Dossiers");
    if (lan)
      lastModifiedText =
        lastModifiedText +
        new Date(
          summaryFieldsMap.get(e.folderId).lastUpdateDate
        ).toLocaleDateString("en-CA", options);
    else
      lastModifiedText =
        lastModifiedText +
        new Date(
          summaryFieldsMap.get(e.folderId).lastUpdateDate
        ).toLocaleDateString("fr-CA", options);
  }
  nameHtmlFragment = nameHtmlFragment + "</p>";

  var filesSizeHtmlFragment =
    '<p id="filesSummaryField_' +
    e.folderId +
    '" class="mt-1 text-xs text-gray-800">' +
    filesSizeText +
    "</p>";

  var filesModifiedByHtmlFragment =
    '<p id="lastModifiedSummaryField_' +
    e.folderId +
    '" class="mt-1 text-xs text-gray-700" style="font-size: 11px">' +
    lastModifiedText +
    "</p>";

  const divHtmlFragment =
    '<div class="ml-5 min-w-0"' +
    ">" +
    nameHtmlFragment +
    filesSizeHtmlFragment +
    filesModifiedByHtmlFragment +
    "</div>";
  const btnHtmlFragment =
    '<a class="p-3 flex items-start rounded-lg bg-white hover:bg-gray-50 border border-gray-300 hover:border-gray-500 transition duration-200  ease-in-out"' +
    ' href="javascript:void(0);"' +
    ' id="eventFolder_' +
    e.folderId +
    '"' +
    ' onclick="getSummaryFieldsMapFileInfo(' +
    e.folderId +
    ')"' +
    ">" +
    svgHtmlFragment +
    divHtmlFragment +
    "</a>";
  jQuery("#" + EVENT_BUTTONS_PARENT_ID).append(btnHtmlFragment);
}

function handleEventFolderKeydownOrClick(event) {
  // When NVDA (Screen Reader) is on, the keydown event is considered as a click event
  if (
    event.type === "click" ||
    (event.type === "keydown" && event.key === "Enter")
  ) {
    const folderId = event.currentTarget.id.substring(12);
    getSummaryFieldsMapFileInfo(folderId, "selectFolder");
  }
}

function handleFilesTableKeydown(event) {
  if (
    event.target.id === "attachmentTable_wrapper" &&
    event.key === "Tab" &&
    event.shiftKey === true
  ) {
    event.preventDefault();
    jQuery("#" + EVENT_BUTTONS_PARENT_ID + " > a[aria-pressed='true']").focus();
  }
}

function toggleGetRequest(boolean) {
  incomingGetRequest = boolean;
}

function deleteEventFolderFile() {
  let button = currentSelection;
  let split = button.id.split("-");
  let crid = split[1];
  let attachmentId = split[2];
  let rownum = split[3];
  let colnum = split[4];
  let token = jQuery("#_csrf").val();

  jQuery.ajax({
    url: baseURL + "/requestor/" + crid + "/attachment/" + attachmentId,
    type: "delete",
    async: true,
    beforeSend: function (xhr) {
      xhr.setRequestHeader("X-CSRF-Token", token);
    },
    success: function (data) {
      console.log("Deleted file");
      if (typeof eventInitial == "string") {
        eventInitial = parseInt(eventInitial);
      }
      if (summaryFieldsMap.get(eventInitial).totalCount === 1)
        summaryFieldsMap.delete(eventInitial);
      toggleGetRequest(true);
      lastRefreshedDate = 0;
      refreshTable("DELFILE", rownum, colnum);
    },
    error: function (e) {
      console.log("ERROR : ", e);
    },
  });
}

function deleteEventFolder(e, folderId) {
  let defaultEventFolderId = jQuery("#defaulteventfolderid").data(
    "defaulteventfolderid"
  );
  if (folderId == defaultEventFolderId) return;
  let token = jQuery("#_csrf").val();

  jQuery.ajax({
    url: baseURL + "/eventFolder/" + folderId,
    type: "delete",
    async: false,
    beforeSend: function (xhr) {
      xhr.setRequestHeader("X-CSRF-Token", token);
    },
    success: function (data) {
      console.log("Deleted event folder");
      let folder = document.getElementById("eventFolder_" + folderId);
      if (folder != undefined) {
        folder.remove();
        if (jQuery("#eventFolderButtons").children().length == 0) {
          jQuery("#nofoldersId").removeClass("hidden");
          jQuery("#folderControlBar").addClass("hidden");
          jQuery("#attachmentList").addClass("hidden");
        } else {
          jQuery("#nofoldersId").addClass("hidden");
          jQuery("#folderControlBar").removeClass("hidden");
          jQuery("#attachmentList").removeClass("hidden");
        }
      }
      getEventFoldersByStatus(
        EVENT_STATUS_ACTIVE + "," + EVENT_STATUS_ARCHIVED,
        "eventFolderTable"
      );
      hideDeleteFolderMessage();
      if (Number(folderId) === currentActiveEventId) {
        eventSelect(defaultEventId);
      }
    },
    error: function (e) {
      console.log("ERROR : ", e);
      displayDeleteFolderMessageError();
    },
  });
}

function refreshTable(action, rownum, colnum) {
  if (!firstLoad) {
    if (incomingGetRequest) {
      toggleGetRequest(false);
      let table = jQuery("#attachmentTable").DataTable();
      jQuery("#loadPage").show();
      jQuery("#mainCols").hide();
      jQuery.ajax({
        type: "GET",
        url: baseURL + "/requestor/attachments",
        dataType: "html",
        cache: false,
        timeout: 60000, // timeout after 60 sec
        success: function (data) {
          console.log("Success!");
          jQuery("#mainCols").show();
        },
        error: function (e) {
          console.log("ERROR : ", e);
        },
        complete: () => {
          jQuery("#loadPage").hide();

          getSummaryFieldsMapFileInfo(eventInitial, action, rownum, colnum);
        },
      });
    }
  } else {
    firstLoad = false;
    decorateAttachmentListTable();
  }
}

function getRowInfo(type, html) {
  if (type === "display") return html;
  var parser = new DOMParser();
  var doc = parser.parseFromString(html, "text/html");
  var span = doc.querySelector("span");
  if (span) return span.innerHTML;
  else return "";
}

function createAction(data, type, row, meta, crid) {
  var fileName = getRowInfo(type, row["fileName"]);
  var html =
    '<div class="flex flex-row float-right space-x-6">' +
    deleteFileHTML(crid, data, fileName, row, meta) +
    downloadFileHTML(data, fileName) +
    "</div>";
  return html;
}

function deleteFileHTML(crid, data, fileName, row, meta) {
  let html = "";
  if (
    isAdmin
    //|| crid === row["requestorId"]
  ) {
    let deleteTxt = "Delete file ";
    if (SDP_LANG !== "en") {
      deleteTxt = "Supprimer le fichier ";
    }
    html +=
      '<a id="deleteFile-' +
      row["requestorId"] +
      "-" +
      data +
      "-" +
      meta.row +
      "-" +
      meta.col +
      '" href="javascript:void(0);" onclick="setCurrentSelection(this,' +
      "'" +
      fileName +
      "'" +
      ')" aria-label="' +
      deleteTxt +
      fileName +
      '"   class="flex flex-row text-gray-500 hover:text-red-700">' +
      '  <svg aria-hidden="true" class="-ml-1 mr-1 h-4 w-4 my-auto" fill="currentColor" viewBox="0 0 512 512" xmlns="http://www.w3.org/2000/svg">' +
      '   <path clip-rule="evenodd" d="M0 84V56c0-13.3 10.7-24 24-24h112l9.4-18.7c4-8.2 12.3-13.3 21.4-13.3h114.3c9.1 0 17.4 5.1 21.5 13.3L312 32h112c13.3 0 24 10.7 24 24v28c0 6.6-5.4 12-12 12H12C5.4 96 0 90.6 0 84zm415.2 56.7L394.8 467c-1.6 25.3-22.6 45-47.9 45H101.1c-25.3 0-46.3-19.7-47.9-45L32.8 140.7c-.4-6.9 5.1-12.7 12-12.7h358.5c6.8 0 12.3 5.8 11.9 12.7z" fill-rule="evenodd"></path>' +
      "  </svg>" +
      "</a>";
  }
  return html;
}

function downloadFileHTML(data, fileName) {
  let html = "";
  let downloadTxt = "Download file ";
  if (SDP_LANG !== "en") {
    downloadTxt = "Télécharger le fichier ";
  }
  html +=
    '<a href="' +
    baseURL +
    "/download/attachment/" +
    data +
    '" aria-label="' +
    downloadTxt +
    fileName +
    '" class="flex flex-row text-green-700 hover:text-green-900">' +
    '  <svg aria-hidden="true" class="-ml-1 mr-1 h-4 w-4 my-auto" fill="currentColor" viewBox="0 0 512 512" xmlns="http://www.w3.org/2000/svg">' +
    '    <path clip-rule="evenodd" d="M216 0h80c13.3 0 24 10.7 24 24v168h87.7c17.8 0 26.7 21.5 14.1 34.1L269.7 378.3c-7.5 7.5-19.8 7.5-27.3 0L90.1 226.1c-12.6-12.6-3.7-34.1 14.1-34.1H192V24c0-13.3 10.7-24 24-24zm296 376v112c0 13.3-10.7 24-24 24H24c-13.3 0-24-10.7-24-24V376c0-13.3 10.7-24 24-24h146.7l49 49c20.1 20.1 52.5 20.1 72.6 0l49-49H488c13.3 0 24 10.7 24 24zm-124 88c0-11-9-20-20-20s-20 9-20 20 9 20 20 20 20-9 20-20zm64 0c0-11-9-20-20-20s-20 9-20 20 9 20 20 20 20-9 20-20z" fill-rule="evenodd"></path>' +
    "  </svg>" +
    "</a>";
  return html;
}

function createImage(data, type, row) {
  let body = getRowInfo(type, row["mimeType"]);
  let name = getRowInfo(type, row["fileName"]);
  let mimeBodyType = prop["mime." + body + ".type"];
  let mimeIcon = prop["mime." + mimeBodyType + ".icon"];
  if (mimeIcon === undefined) mimeIcon = "file.svg";
  let html =
    '<div class="flex flex-row">' +
    '<img alt="" class="-ml-1 mr-1 h-4 w-4 my-auto" src="./img/' +
    mimeIcon +
    '">' +
    "<span>" +
    name +
    "</span>" +
    "</div>";
  return html;
}

function decorateAttachmentListTable() {
  var table = jQuery("#attachmentTable").DataTable({
    language: {
      url: "js/datatables/dt.language-" + SDP_LANG + ".json",
      infoFiltered: "",
    },
    drawCallback: function (settings) {
      jQuery("#attachmentTable_wrapper").attr("tabindex", "0");
      jQuery("#attachmentTable_wrapper").on("keydown", handleFilesTableKeydown);
    },
    fixedHeader: false,
    searching: true,
    order: [[3, "desc"]],
    lengthMenu: [15, 25, 50, 100],
    pageLength: jQuery("#page_size").data("page_size"),
    initComplete: function () {
      jQuery("#fileUploadManagement_info").appendTo(jQuery("#outside"));
      buildDataTablesSorting("attachmentTable");
      buildDataTablesPaginate("attachmentTable");
      jQuery("#fileUploadManagement td.control").each(function () {
        jQuery(this).attr("tabindex", "-1");
      });
    },
    dom: '<"top">rt<"bottom"il><"clear"p>',
    responsive: {
      details: {
        type: "column",
        target: -1,
      },
    },
    columnDefs: [
      {
        className: "control",
        orderable: false,
        targets: -1,
      },
      {
        className: "control2",
        orderable: false,
        targets: 4,
      },
      {
        className: "text-left",
        targets: ["_all"],
      },
      //{ 'bSortable': false, 'aTargets': [ 5 ] },
      {
        responsivePriority: 1,
        data: "fileName",
        render: (data, type, row) => createImage(data, type, row),
        targets: 0,
      },
      {
        responsivePriority: 2,
        data: "fileType",
        name: "mimeType",
        targets: 1,
      },
      {
        responsivePriority: 2,
        data: "requestorProfileName",
        name: "owner",
        defaultContent: "NESS",
        targets: 2,
      },
      {
        responsivePriority: 2,
        data: "modified",
        name: "lastUpdateDate",
        targets: 3,
      },
      {
        responsivePriority: 1,
        data: "attachmentId",
        render: (data, type, row, meta) =>
          createAction(data, type, row, meta, crid),
        orderable: false,
        createdCell: function (td, cellData, rowData, row, col) {
          jQuery(td).attr("id", "td" + row + "-" + col);
          //if(col==4){
          //jQuery(td).attr('aria-label', '-');
          //}
        },
        targets: 4,
      },
      {
        data: null,
        render: (data) => expandIcon("attachmentTable"),
        orderable: false,
        targets: -1,
      },
    ],
  });

  table.on("order.dt", function () {
    table.columns.adjust();
  });

  jQuery("#attachmentTable tbody").on("click", "td.control", function () {
    rowExpandOrCollapse(jQuery(this), table);
  });

  table.on("draw", () => {
    // Set aria attributes on the td.control element
    // which is responsible for expanding/collapsing the row details
    jQuery("#attachmentTable td.control").each(function (i) {
      var tr = jQuery(this).closest("tr");
      const td = jQuery(this);
      //td.attr("tabindex", "0");
      //td.prev().attr("tabindex", "0");
      var label = `${messageButtonExpandrow} ${messageButtonRow} ${tr[0].rowIndex}.`;
      var toggleViewButton = td.find(".toggle-row");
      toggleViewButton.attr("aria-label", label);
      toggleViewButton.attr("tabindex", "0");
    });

    jQuery("#attachmentTable td.text-left").each(function () {
      var tr = jQuery(this).closest("tr");
      var td =
        ("en" === SDP_LANG ? "Value: " : "Valeur: ") +
        (jQuery(this)[0].innerHTML == ""
          ? "en" === SDP_LANG
            ? "Blank"
            : "Blanc"
          : jQuery(this)[0].innerHTML);
      var label = `${messageButtonRow} ${tr[0].rowIndex}. ${td}.`;
      //jQuery(this).attr('aria-label', label);
      //jQuery(this).attr('tabindex', '0');
    });
  });

  filterFiles(eventInitial);
  jQuery("#loadPage").hide();
  jQuery("#mainCols").show();
}
