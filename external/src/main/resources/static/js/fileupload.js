const MAX_CLIENT_PROCESSING_IN_PERCENTAGE = 30;
const REMOVE_TEXT = jQuery("#removefile")[0].innerHTML;
const CANCEL_TEXT = jQuery("#cancelfile")[0].innerHTML;
const VIEW_TEXT = jQuery("#viewfile")[0].innerHTML;
const MALICIOUS_TEXT = jQuery("#maliciousfile")[0].innerHTML;
const SCANFILE_FAILURE_TEXT = jQuery("#scanfilefailure")[0].innerHTML;
const GENERAL_ERROR_TEXT = jQuery("#generalerror")[0].innerHTML;
const BIG_FILE_TEXT =
  "en" === SDP_LANG ? "Exceeded 250 MB!" : "Dépassement de 250 MB!";
const UPLOAD_CANCELLED_TEXT = jQuery("#uploadcancelledfile")[0].innerHTML;
const UPLOAD_PROGRESS_TEXT = jQuery("#uploadprogress")[0].innerHTML;
const scannedFiles = new Map();
const MAX_FILE_SIZE = 250000000; //250 MB
var uploadedFiles = [];

jQuery(document).ready(function () {
  jQuery(document).on("dragover", "#upload-files", function (e) {
    styleUploadArea(true);
    e.preventDefault();
    e.stopPropagation();
  });

  jQuery(document).on("dragenter", "#upload-files", function (e) {
    styleUploadArea(true);
    e.preventDefault();
    e.stopPropagation();
  });

  jQuery(document).on("dragleave", "#upload-files", function (e) {
    styleUploadArea(false);
    e.preventDefault();
    e.stopPropagation();
  });

  jQuery(document).on("drop", "#upload-files", function (e) {
    styleUploadArea(false);
    e.preventDefault();
    e.stopPropagation();
    jQuery("#file-upload")[0].files = e.originalEvent.dataTransfer.files;
    jQuery("#file-upload").trigger("change");
  });
});

function styleUploadArea(mouseOver) {
  if (mouseOver) {
    jQuery("#upload-files").removeClass("border-gray-300");
    jQuery("#upload-files").addClass("border-green-600");
    jQuery("#upload-files").addClass("bg-green-50");
  } else {
    jQuery("#upload-files").addClass("border-gray-300");
    jQuery("#upload-files").removeClass("border-green-600");
    jQuery("#upload-files").removeClass("bg-green-50");
  }
}

jQuery("#file-upload").on("change", function (e) {
  var fileList = new DataTransfer();
  let tooBig = false;
  let fileSizeCount = 0;
  jQuery.each(uploadedFiles, function (index, file) {
    if (file.size > 0) fileList.items.add(file);
  });
  //Ensure file size does not exceed MAX_FILE_SIZE and that no files with the same name + extension are added
  jQuery.each(this.files, function (index, uploadedFile) {
    const fileName = sanitizeFileName(uploadedFile.name);
    const blob = uploadedFile.slice(0, uploadedFile.size, uploadedFile.type);
    const file = new File([blob], fileName, { type: uploadedFile.type });
    fileSizeCount += file.size;

    if (fileSizeCount > MAX_FILE_SIZE) {
      generateMaxSize();
      tooBig = true;
      return false;
    }
    if (
      (!scannedFiles.has(file.name) || uploadedFiles.length === 0) &&
      file.size > 0 &&
      fileSizeCount <= MAX_FILE_SIZE
    ) {
      fileList.items.add(file);
      hashfile(file);
    }
  });
  jQuery("#file-upload")[0].files = fileList.files;
  uploadedFiles = jQuery("#file-upload")[0].files;
  if (tooBig) return;
  //Generate HTML fragments based on files in uploadedFiles
  let fragement = generateLinkFragement(uploadedFiles);
  if (fragement.length > 0) jQuery("#upload-table").removeClass("hidden");
  if (this.files.length == 0) jQuery("#upload-table").addClass("hidden");
  var fileList = jQuery(".flow-root > ul");
  fileList.append(fragement);
});

function scanFile(file) {
  if (
    scannedFiles.has(file.name) &&
    (scannedFiles.get(file.name) === null ||
      !scannedFiles.get(file.name)["scanned"])
  ) {
    var token = jQuery("#_csrf").val();
    var form_data = new FormData();
    form_data.append("multipleFiles", file);
    var areFilesClean = true;
    jQuery
      .ajax({
        url: baseURL + "/scanFile",
        type: "post",
        enctype: "multipart/form-data",
        data: form_data,
        dataType: "json",
        contentType: false,
        processData: false,
        async: true,
        beforeSend: function (xhr) {
          xhr.setRequestHeader("X-CSRF-Token", token);
        },
      })
      .done(function (data) {
        const objon = jQuery.parseJSON(JSON.stringify(data));
        if (Array.isArray(objon["scanResults"])) {
          objon["scanResults"].forEach(function (scanResult, index) {
            if (document.getElementById(file.name) != null) {
              var scannedFile = scannedFiles.get(file.name);
              if (scannedFile != null) {
                scannedFile["scanned"] = true;
                scannedFile["hashValue"] = scanResult.sha256;
                scannedFile["result"] = scanResult;
                scannedFiles.set(file.name, scannedFile);

                progressFile(
                  file,
                  MAX_CLIENT_PROCESSING_IN_PERCENTAGE + 1,
                  100
                );
              }
            } else {
              deleteFile(file.name, scanResult.uuid);
            }
          });
        }
      })
      .fail(function () {
        console.log(
          "Failure in uploading files for virus scan! Please contact your System Administrator."
        );
        areFilesClean = false;
        if (document.getElementById(file.name) != null) {
          var scannedFile = scannedFiles.get(file.name);
          if (scannedFile != null) {
            scannedFile["scanned"] = false;
            scannedFile["hashValue"] = "";
            scannedFile["result"] = null;
            scannedFiles.set(file.name, scannedFile);
            updateProgressedFragement(file);
          }
        }
      });
  }
}

function deleteFile(fileName, uuid) {
  if (!uuid || !fileName) return;

  const token = jQuery("#_csrf").val();

  fetch("/app/api/file/" + uuid, {
    method: "DELETE",
    headers: {
      "X-CSRF-Token": token,
      Accept: "application/json",
    },
  })
    .then((response) => {
      if (!response.ok) {
        throw new Error("Failed with status " + response.status);
      }
      return response.json().catch(() => ({})); // handle empty or JSON response
    })
    .then(() => {
      console.log("Successfully removed file from file upload");
    })
    .catch((err) => {
      console.error("Failure in deleting file:", fileName, err);
    });
}

function downloadFile(fileName, uuid) {
  if (!uuid || !fileName) return;

  const token = jQuery("#_csrf").val();

  fetch("/app/api/file/" + uuid, {
    method: "GET",
    headers: {
      "X-CSRF-Token": token,
      Accept: "*/*",
    },
  })
    .then(async (response) => {
      if (!response.ok) throw new Error("Network response was not ok");

      // Get filename from header
      let filename = fileName;
      const disposition = response.headers.get("Content-Disposition");
      if (disposition && disposition.indexOf("filename=") !== -1) {
        const matches = /filename[^;=\n]*=((['"]).*?\2|[^;\n]*)/.exec(
          disposition
        );
        if (matches?.[1]) {
          filename = matches[1].replace(/['"]/g, "");
        }
      }

      // Convert to blob
      const blob = await response.blob();
      const url = window.URL.createObjectURL(blob);

      // Trigger download
      const link = document.createElement("a");
      link.href = url;
      link.download = filename;
      document.body.appendChild(link);
      link.click();

      // Cleanup
      document.body.removeChild(link);
      window.URL.revokeObjectURL(url);
    })
    .catch((err) => {
      console.error("Failed to download:", err);
    });
}

function generateUUIDDiv(fileName, scannedFile, idx) {
  let div = "";
  div =
    div +
    ' <div id="' +
    fileName +
    '-UUID" hidden class="">\n' +
    generateFileNameField(fileName, idx) +
    generateUUIDField(scannedFile, idx) +
    " </div>\n";
  return div;
}

function generateFileNameField(fileName, idx) {
  hiddenInput =
    '<input type="hidden" id="fileNames[' +
    idx +
    ']" name="fileNames[' +
    idx +
    ']" value="' +
    fileName +
    '" />\n';
  return hiddenInput;
}

function generateUUIDField(scannedFile, idx) {
  let hiddenInput = "";
  let scanResult = scannedFile["result"];
  if (scanResult != null)
    hiddenInput =
      '<input type="text" hidden id="fileUUIDs[' +
      idx +
      ']" name="fileUUIDs[' +
      idx +
      ']" value="' +
      scanResult.uuid +
      '" />';
  return hiddenInput;
}

function updateProgressedFragement(file) {
  var li = jQuery("#" + jQuery.escapeSelector(file.name)).parent();
  updateFragement(li);
}

function updateFragement(li) {
  let fileName = li.find("div > div > p").first();
  let idx = li.attr("id").split("-")[1]; //contains the string variant of the ID
  let scannedFile = scannedFiles.get(fileName.text());
  let scanResult = scannedFile["result"];
  if (scanResult == null) {
    if (scannedFile["scanned"] == false) {
      if (li.children().first().children().length == 2) {
        var div = li.find("div > div");
        var message = jQuery(
          generateScannedResultFragement(scannedFile, GENERAL_ERROR_TEXT)
        );

        message.insertAfter(div.first());
      }
      //Remove redundant div and insert the new one
      li.children().last().remove();
      li.append(generateUUIDDiv(fileName.text(), scannedFile, idx));
    }
  } else if (scannedFile["hashValue"] === scanResult.sha256) {
    if (!scanResult.clean) {
      //Prevent duplicate elements
      if (li.children().first().children().length == 2)
        jQuery(
          generateScannedResultFragement(scannedFile, MALICIOUS_TEXT)
        ).insertAfter(li.find("div > div").first());

      //Remove redundant div and insert the new one
      li.children().last().remove();
      li.append(generateUUIDDiv(fileName.text(), scannedFile, idx));
    } else {
      //Prevent duplicate additions
      if (li.find("div > div > div").first().children().length == 0)
        li.find("div > div > div")
          .first()
          .append(generateViewFileButton(scannedFile));

      //Remove redundant div and the progress bar
      li.children().last().remove();
      li.children().last().remove();

      //Restore up-to-date version
      li.append(generateUUIDDiv(fileName.text(), scannedFile, idx));
    }
  }
}

function disableSubmitButton(cId, value) {
  jQuery("." + cId).prop("disabled", value);
}

function areScannedFilesClean() {
  for (let [key, value] of scannedFiles) {
    let scanResult = value["result"];

    if (scanResult == null) return 2; //pending
    if (!scanResult.clean) return 1; //not clean
  }
  return 0; //clean
}

function generateLinkFragement(arrFiles) {
  let li = "";
  jQuery(".flow-root > ul").empty();
  for (let i = 0; i < arrFiles.length; i++) {
    let fileName = arrFiles[i].name;
    let scannedFile = null;
    if (scannedFiles.has(fileName)) scannedFile = scannedFiles.get(fileName);
    let fileExtension = fileName
      .substr(fileName.lastIndexOf(".") + 1)
      .toUpperCase();
    let div = "\n";
    if (
      scannedFile != null &&
      scannedFile["result"] &&
      scannedFile["result"] != null &&
      scannedFile["scanned"] == true &&
      scannedFile["result"].clean == false
    ) {
      div = generateScannedResultFragement(scannedFile, MALICIOUS_TEXT);
    }
    li =
      li +
      '<li role="listitem" id="fileItem-' +
      i +
      '" class="py-4">\n' +
      '  <div id="' +
      fileName +
      '" class="flex flex-col gap-1 items-center sm:items-end sm:space-x-4 sm:h-14">\n' +
      '    <div class="flex-1 sm:w-full sm:flex sm:justify-between sm:items-center sm:gap-4 min-w-0">\n' +
      '      <p class="text-sm font-medium text-gray-900 break-all file-name-ellipse">' +
      fileName +
      "</p>\n" +
      '      <p class="text-xs text-gray-500 file-name-ellipse">' +
      fileExtension +
      "</p>\n" +
      "    </div>" +
      div +
      '    <div class="w-full flex flex-col sm:flex-row sm:justify-end">\n' +
      '     <div class="text-center sm:text-right order-2 sm:order-1">\n' +
      generateViewFileButton(scannedFile) +
      "     </div>\n" +
      '     <div class="text-center sm:text-right mb-1 sm:mb-0 sm:ml-2 order-1 sm:order-2">\n' +
      generateRemoveFileButton(scannedFile, i, fileName) +
      "     </div>\n" +
      "    </div>\n" +
      "  </div>\n" +
      '  <div class="flex flex-col transition ease-in-out">\n' +
      '    <div class="flex items-center w-fit space-x-4 mt-2">\n' +
      generateProgressBarFragement(scannedFile, fileName) +
      "    </div>\n" +
      "  </div>\n" +
      generateUUIDDiv(fileName, scannedFile, i) +
      "</li>\n";
  }

  return li;
}

function generateViewFileButton(scannedFile) {
  let div = "";
  let scanResult = scannedFile["result"];
  if (scanResult != null) {
    if (scanResult.uuid == null) return div;
    div =
      div +
      "     <button type='button' onclick=\"downloadFile('" +
      scannedFile["fileName"] +
      "', '" +
      scanResult.uuid +
      '\')" aria-label="' +
      VIEW_TEXT +
      ": " +
      scannedFile["fileName"] +
      '"' +
      '         class="inline-flex items-center shadow-sm px-2.5 py-0.5 border border-green-700 text-sm leading-5 font-medium rounded-full text-green-700 bg-white hover:bg-green-700 hover:text-white focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-offset-blue-50 focus:ring-green-700 transition ease-in-out">\n' +
      '        <svg stroke="currentColor" class="mr-1 h-4 w-4" fill="currentColor" stroke-width="0" viewBox="0 0 1024 1024" height="200px" width="200px" xmlns="http://www.w3.org/2000/svg">' +
      '           <path d="M1014.64 969.04L703.71 656.207c57.952-69.408 92.88-158.704 92.88-256.208 0-220.912-179.088-400-400-400s-400 179.088-400 400 179.088 400 400 400c100.368 0 192.048-37.056 262.288-98.144l310.496 312.448c12.496 12.497 32.769 12.497 45.265 0 12.48-12.496 12.48-32.752 0-45.263zM396.59 736.527c-185.856 0-336.528-150.672-336.528-336.528S210.734 63.471 396.59 63.471c185.856 0 336.528 150.672 336.528 336.528S582.446 736.527 396.59 736.527z"></path>' +
      "        </svg>" +
      "        " +
      VIEW_TEXT +
      "</button>\n";
  }
  return div;
}

function generateRemoveFileButton(scannedFile, idx, fileName) {
  let div = "";
  div =
    div +
    '      <a id="removeFile-' +
    fileName +
    '" href="javascript:removeFile(' +
    idx +
    ', true)" aria-label="' +
    (scannedFile == null || scannedFile["hashValue"] == null
      ? CANCEL_TEXT
      : REMOVE_TEXT) +
    ": " +
    fileName +
    '"' +
    '         class="inline-flex items-center shadow-sm px-2.5 py-0.5 border border-red-700 text-sm leading-5 font-medium rounded-full text-red-700 bg-white hover:bg-red-700 hover:text-white focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-offset-gray-50 focus:ring-red-700 transition ease-in-out">\n' +
    '        <svg aria-hidden="false" focusable="true" class="mr-1 h-4 w-4" fill="currentColor" viewBox="0 0 352 512" xmlns="http://www.w3.org/2000/svg">\n' +
    '          <path d="M193.94 256L296.5 153.44l21.15-21.15c3.12-3.12 3.12-8.19 0-11.31l-22.63-22.63c-3.12-3.12-8.19-3.12-11.31 0L160 222.06 36.29 98.34c-3.12-3.12-8.19-3.12-11.31 0L2.34 120.97c-3.12 3.12-3.12 8.19 0 11.31L126.06 256 2.34 379.71c-3.12 3.12-3.12 8.19 0 11.31l22.63 22.63c3.12 3.12 8.19 3.12 11.31 0L160 289.94 262.56 392.5l21.15 21.15c3.12 3.12 8.19 3.12 11.31 0l22.63-22.63c3.12-3.12 3.12-8.19 0-11.31L193.94 256z" fill-rule="evenodd" clip-rule="evenodd">\n' +
    "          </path>\n" +
    "        </svg>\n" +
    (scannedFile == null || scannedFile["hashValue"] == null
      ? CANCEL_TEXT
      : REMOVE_TEXT) +
    "</a>\n";
  return div;
}

function generateProgressBarFragement(scannedFile, fileName) {
  let div = "";
  if (scannedFile == null || scannedFile["hashValue"] == null) {
    div =
      div +
      '      <div class="w-full bg-gray-200 rounded-full h-4">\n' +
      '        <div id="progressBar-' +
      fileName +
      '"class="bg-blue-600 h-4 text-xs font-medium text-white text-right p-0.5 leading-none rounded-full" style="width: ' +
      MAX_CLIENT_PROCESSING_IN_PERCENTAGE +
      "%" +
      '" role="progressbar" tabindex="0" aria-labelledby="progressUploadStatus-' +
      fileName +
      '" aria-live="polite" aria-valuenow="20" aria-valuemin="0" aria-valuemax="100"></div>' +
      "      </div>\n" +
      '      <div class="flex-none text-right items-center">\n' +
      '        <div id="progressUploadStatus-' +
      fileName +
      '" class="text-sm text-gray-600"> <span class="font-semibold role="region" aria-live="polite"">' +
      MAX_CLIENT_PROCESSING_IN_PERCENTAGE +
      "%" +
      "</span> " +
      UPLOAD_PROGRESS_TEXT +
      "</div>\n" +
      "      </div>\n";
  } else {
    let scanResult = scannedFile["result"];
    if (scanResult != null && scannedFile["hashValue"] === scanResult.sha256) {
      if (!scanResult.clean) {
        div = div + generateUploadFileCancelled();
      }
    }
  }
  return div;
}

function generateUploadFileCancelled() {
  let div = "";
  div =
    div +
    '      <div class="flex-none text-right items-center">\n' +
    '         <div class="text-sm text-gray-600"><span class="font-semibold">' +
    UPLOAD_CANCELLED_TEXT +
    "</span></div>\n" +
    "      </div>\n";
  return div;
}

function getNextIndexFromUploadedFiles() {
  return uploadedFiles.length + 1;
}

function removeAllFiles() {
  for (let i = uploadedFiles.length - 1; i >= 0; i--) {
    removeFile(i);
  }
  scannedFiles.clear();
}

function removeFile(idx, focusNextItem = false) {
  let fileName = jQuery("#fileItem-" + idx)
    .find("div > div > p")
    .first()
    .text();

  if (jQuery(".flow-root > ul").attr("role") === "list")
    jQuery(".flow-root > ul").empty();
  let fileList = new DataTransfer();
  for (let i = 0; i < uploadedFiles.length; i++) {
    if (i === idx) continue;
    fileList.items.add(uploadedFiles[i]);
  }
  if (scannedFiles.get(fileName)["result"] != null)
    deleteFile(fileName, scannedFiles.get(fileName)["result"].uuid);
  jQuery("#file-upload")[0].files = fileList.files;
  uploadedFiles = [];
  scannedFiles.delete(fileName);

  jQuery("#file-upload").trigger("change");

  if (focusNextItem) {
    focusAfterRemoveFile(idx, fileList);
  }
}

function focusAfterRemoveFile(idx, fileList) {
  const fileCount = fileList.items.length;
  if (fileCount > 0) {
    // When there are files left, focus on the "View uploaded file" button
    let newIdx = idx;
    if (newIdx >= fileCount) {
      newIdx = fileCount - 1;
    }
    jQuery(".flow-root > ul > li#fileItem-" + newIdx + " a")[0].focus();
  } else {
    // When there is no file left, focus on the select folder dropdown
    jQuery("#responseEvent").focus();
  }
}

function generateScannedResultFragement(scannedFile, msg) {
  let div = "\n";
  if (scannedFile != null) {
    let scanResult = scannedFile["result"];
    if (scanResult == null && scannedFile["scanned"] == false) {
      div =
        div +
        '<div class="flex-1 text-left" role="alert">\n' +
        ' <div href="#" class="inline-flex items-center shadow-sm px-2.5 py-0.5 border border-yellow-400 bg-yellow-400 text-sm leading-5 font-medium rounded-sm text-gray-900 bg-white transition ease-in-out">\n' +
        '<svg aria-hidden="true" focusable="false" data-prefix="fas" data-icon="exclamation-triangle" role="img" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 576 512" class="text-gray-900 mr-2 h-4 w-4">\n' +
        ' <path fill="currentColor" d="M569.517 440.013C587.975 472.007 564.806 512 527.94 512H48.054c-36.937 0-59.999-40.055-41.577-71.987L246.423 23.985c18.467-32.009 64.72-31.951 83.154 0l239.94 416.028zM288 354c-25.405 0-46 20.595-46 46s20.595 46 46 46 46-20.595 46-46-20.595-46-46-46zm-43.673-165.346l7.418 136c.347 6.364 5.609 11.346 11.982 11.346h48.546c6.373 0 11.635-4.982 11.982-11.346l7.418-136c.375-6.874-5.098-12.654-11.982-12.654h-63.383c-6.884 0-12.356 5.78-11.981 12.654z" class="">\n' +
        "</path>\n" +
        "</svg> " +
        msg +
        "</div>\n" +
        "</div>\n";
    } else if (
      scanResult != null &&
      scannedFile["hashValue"] === scanResult.sha256
    ) {
      if (!scanResult.clean) {
        div =
          div +
          '<div class="flex-1 text-left" role="alert">\n' +
          ' <div href="#" class="inline-flex items-center shadow-sm px-2.5 py-0.5 border border-yellow-400 bg-yellow-400 text-sm leading-5 font-medium rounded-sm text-gray-900 bg-white transition ease-in-out">\n' +
          '<svg aria-hidden="true" focusable="false" data-prefix="fas" data-icon="exclamation-triangle" role="img" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 576 512" class="text-gray-900 mr-2 h-4 w-4">\n' +
          ' <path fill="currentColor" d="M569.517 440.013C587.975 472.007 564.806 512 527.94 512H48.054c-36.937 0-59.999-40.055-41.577-71.987L246.423 23.985c18.467-32.009 64.72-31.951 83.154 0l239.94 416.028zM288 354c-25.405 0-46 20.595-46 46s20.595 46 46 46 46-20.595 46-46-20.595-46-46-46zm-43.673-165.346l7.418 136c.347 6.364 5.609 11.346 11.982 11.346h48.546c6.373 0 11.635-4.982 11.982-11.346l7.418-136c.375-6.874-5.098-12.654-11.982-12.654h-63.383c-6.884 0-12.356 5.78-11.981 12.654z" class="">\n' +
          "</path>\n" +
          "</svg> " +
          msg +
          "</div>\n" +
          "</div>\n";
      }
    }
  }
  return div;
}

function generateMaxSize() {
  let li = "\n";
  li =
    li +
    '<li role="listitem" class="flex justify-center" role="alert">\n' +
    ' <div href="#" class="inline-flex items-center shadow-sm px-2.5 py-0.5 border border-yellow-400 bg-yellow-400 text-sm leading-5 font-medium rounded-sm text-gray-900 bg-white transition ease-in-out">\n' +
    '<svg aria-hidden="true" focusable="false" data-prefix="fas" data-icon="exclamation-triangle" role="img" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 576 512" class="text-gray-900 mr-2 h-4 w-4">\n' +
    ' <path fill="currentColor" d="M569.517 440.013C587.975 472.007 564.806 512 527.94 512H48.054c-36.937 0-59.999-40.055-41.577-71.987L246.423 23.985c18.467-32.009 64.72-31.951 83.154 0l239.94 416.028zM288 354c-25.405 0-46 20.595-46 46s20.595 46 46 46 46-20.595 46-46-20.595-46-46-46zm-43.673-165.346l7.418 136c.347 6.364 5.609 11.346 11.982 11.346h48.546c6.373 0 11.635-4.982 11.982-11.346l7.418-136c.375-6.874-5.098-12.654-11.982-12.654h-63.383c-6.884 0-12.356 5.78-11.981 12.654z" class="">\n' +
    "</path>\n" +
    "</svg> " +
    BIG_FILE_TEXT +
    "</div>\n" +
    "</li>\n";
  jQuery("#upload-table").removeClass("hidden");
  var fileList = jQuery(".flow-root > ul");
  if (fileList.attr("role") === "list") fileList.append(li);
}

async function hashfile(file) {
  if (!scannedFiles.has(file.name)) {
    scannedFiles.set(file.name, new UploadedFile(file.name));
    progressFile(file, 1, MAX_CLIENT_PROCESSING_IN_PERCENTAGE);
  }
}

class UploadedFile {
  constructor(fileName) {
    this.fileName = fileName;
    this.hashValue = null;
    this.scanned = false;
    this.result = null;
  }
}

function progressFile(file, startWidth, maxWidth) {
  let i = 0;
  if (i === 0) {
    i = 1;
    let bar = document.getElementById("progressBar-" + file.name);
    let btn = document.getElementById("removeFile-" + file.name);
    let percent = document.getElementById("progressUploadStatus-" + file.name);
    let width = startWidth;
    let x = Math.floor(Math.random() * 20 + 1);
    if (100 === maxWidth) {
      var scannedResult = scannedFiles.get(file.name)["result"];
      x = Math.floor(scannedResult.time / (maxWidth - startWidth));
    }
    let id = setInterval(frame, x);
    function frame() {
      if (width >= maxWidth) {
        clearInterval(id);
        i = 0;
        if (MAX_CLIENT_PROCESSING_IN_PERCENTAGE === maxWidth) scanFile(file);
        if (100 === maxWidth) {
          //disableSubmitButton("btn-main", !areScannedFilesClean());
          //We must alter it accordingly if it is a bad file
          if (!scannedFiles.get(file.name) != null) {
            if (!scannedFiles.get(file.name)["result"].clean) {
              bar.className =
                "bg-red-600 text-xs font-medium text-white text-right p-0.5 leading-none rounded-full";
              bar.innerHTML = "";
              bar.style.width = "25%";
              bar.ariaValueNow = 0;
              percent.parentElement.remove();
              jQuery(generateUploadFileCancelled()).insertAfter(
                bar.parentElement
              );
              bar.parentElement.remove();
            }
          }
          //General changes when finished
          btn.replaceChild(document.createTextNode(REMOVE_TEXT), btn.lastChild);
          btn.ariaLabel = REMOVE_TEXT + ": " + file.name;
          updateProgressedFragement(file);
          //jQuery('#'+EVENT_FILE_MALICIOUS_FIELD).children("span:first").remove();
          //jQuery('#'+EVENT_FILE_MALICIOUS_FIELD).removeClass(EVENT_INPUT_ERROR_CLASS);
        }
      } else {
        width++;
        if (bar != null) {
          bar.style.width = width + "%";
          percent.innerText = width + "% " + UPLOAD_PROGRESS_TEXT;
          bar.ariaValueNow = width;
        }
      }
    }
  }
}
