var PRODUCT_TYPE_FILTER_ELEMENT_ID = "productTypeId-filter";
var PRODUCT_CATEGORY_FILTER_ELEMENT_ID = "productCategoryId-filter";
var PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID = "productAttributeId-filter";
var PRODUCT_MODEL_FILTER_ELEMENT_ID = "productModelId-filter";
var PRODUCT_SIZE_FILTER_ELEMENT_ID = "productSizeId-filter";
var PRODUCT_QUALITY_FILTER_ELEMENT_ID = "productQualityId-filter";
var PRODUCT_MANUFACTURER_FILTER_ELEMENT_ID = "manufacturerId-filter";
var PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID =
  "manufacturerId-filter-dropdown";

var DATA_TABLE_SEARCH_RESULT_ELEMENT_ID = "rfaSearchResultSection";

var ajaxPOST = false;
var uploadedFiles = [];
const scannedFiles = new Map();

var menuItems = jQuery(".main-navigation li");

var contactTriedNext = false; //True if contact info form has been validated at least once

menuItems.on("click", function (event) {
  menuItems.removeClass("active");

  jQuery(this).addClass("active");

  refreshSections(jQuery(this));

  event.preventDefault();
});

function refreshSections(tab) {
  var currentTab = jQuery(".main-content > section.show");
  currentTab.removeClass("show");
  currentTab.addClass("hide");

  var nextTab = jQuery(tab.find("a:first").attr("href"));
  nextTab.removeClass("hide");
  nextTab.addClass("show");

  if ("requestForm" === getSelectorId(nextTab)) {
    populateProductTypes("");
  }
}

jQuery(document).ready(function () {
  jQuery(".js-rfa-multiple").select2({
    width: "100%",
  });

  BACKEND_SORT = false;
});

jQuery("#file-upload").on("change", function (e) {
  var fileList = new DataTransfer();
  jQuery.each(uploadedFiles, function (index, file) {
    fileList.items.add(file);
  });
  jQuery.each(this.files, function (index, file) {
    hashfile(file);
    fileList.items.add(file);
  });

  jQuery("#file-upload")[0].files = fileList.files;
  uploadedFiles = jQuery("#file-upload")[0].files;

  var fragement = generateLinkFragement(uploadedFiles);
  if (fragement.length > 0) jQuery("#upload-table").removeClass("hidden");
  if (this.files.length == 0) jQuery("#upload-table").addClass("hidden");
  var fileList = jQuery(".flow-root > ul");
  if (fileList.attr("role") === "list") fileList.append(fragement);
});

function scanFiles(arrFiles) {
  if (arrFiles.length > 0) {
    var token = jQuery("#_csrf").val();
    var form_data = new FormData(); //var totalfiles = document.getElementById('file-upload').files.length;
    var totalfiles = arrFiles.length;
    var areFilesClean = true;
    var f = null;
    for (var index = 0; index < totalfiles; index++) {
      f = arrFiles[index];
      if (
        scannedFiles.has(f.name) &&
        (scannedFiles.get(f.name) === null ||
          !scannedFiles.get(f.name)["scanned"])
      )
        form_data.append("multipleFiles", f);
    }
    jQuery
      .ajax({
        url: baseURL + "/scanFiles",
        type: "post",
        enctype: "multipart/form-data",
        data: form_data,
        dataType: "json",
        contentType: false,
        processData: false,
        async: false,
        beforeSend: function (xhr) {
          xhr.setRequestHeader("X-CSRF-Token", token);
        },
      })
      .done(function (data) {
        const jsonString = JSON.stringify(data);
        const objon = jQuery.parseJSON(jsonString);
        if (Array.isArray(objon["scanResults"])) {
          objon["scanResults"].forEach(function (scanResult, index) {
            var scannedFile = scannedFiles.get(f.name);

            console.log(scannedFile);
            scannedFile["scanned"] = true;
            scannedFile["result"] = scanResult;
            scannedFiles.set(f.name, scannedFile);
          });
        }
      })
      .fail(function () {
        console.log(
          "Failure in uploading files for virus scan! Please contact your System Administrator."
        );
        areFilesClean = false;
      });
  }
}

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
        url: baseURL + "/scanFiles",
        type: "post",
        enctype: "multipart/form-data",
        data: form_data,
        dataType: "json",
        contentType: false,
        processData: false,
        async: false,
        beforeSend: function (xhr) {
          xhr.setRequestHeader("X-CSRF-Token", token);
        },
      })
      .done(function (data) {
        const jsonString = JSON.stringify(data);
        const objon = jQuery.parseJSON(jsonString);
        if (Array.isArray(objon["scanResults"])) {
          objon["scanResults"].forEach(function (scanResult, index) {
            var scannedFile = scannedFiles.get(file.name);
            scannedFile["scanned"] = true;
            scannedFile["result"] = scanResult;
            scannedFiles.set(file.name, scannedFile);

            updateProgressedFragement(file);
          });
        }
      })
      .fail(function () {
        console.log(
          "Failure in uploading files for virus scan! Please contact your System Administrator."
        );
        areFilesClean = false;
      });
  }
}

function updateProgressedFragement(file) {
  var li = jQuery("#" + jQuery.escapeSelector(file.name)).parent();
  updateFragement(li);
  progressFile(file, 31, 100);
}

function updateFragement(li) {
  var fileName = li.find("div > div > p").first().text();
  var scannedFile = scannedFiles.get(fileName);
  var scanResult = scannedFile["result"];
  if (scannedFile["hashValue"] === scanResult.sha256) {
    if (!scanResult.clean) {
      var note = scanResult.details;
      if ("offline" === scanResult.status) note = scanResult.status;
      jQuery(
        '<div class="bg-orange-100 border-l-4 border-orange-500 text-orange-700 p-4" role="alert">\n' +
          '  <p class="font-bold">' +
          messageVirusWarned +
          "</p>\n" +
          '  <p class="text-sm font-medium text-gray-900 truncate">' +
          note +
          "</p>\n" +
          "</div>\n"
      ).insertAfter(li.find("div > div").first());
    }
  }
}

function uploadFileProgress(arrFiles) {
  for (var idx = 0; idx < arrFiles.length; idx++) {
    scanFileProgress(idx, 1, 30);
  }
}

function progressFile(file, startWidth, maxWidth) {
  var i = 0;
  if (i == 0) {
    i = 1;
    var elem = document.getElementById("progressBar-" + file.name);
    var width = startWidth;
    var x = Math.floor(Math.random() * 20 + 1);
    var id = setInterval(frame, x);
    function frame() {
      if (width >= maxWidth) {
        clearInterval(id);
        i = 0;
        if (30 === maxWidth) scanFile(file);
      } else {
        width++;
        elem.style.width = width + "%";
      }
    }
  }
}

function scanFileProgress(fileIndex, startWidth, maxWidth) {
  var i = 0;
  if (i == 0) {
    i = 1;
    var elem = document.getElementById("progressBar-" + fileIndex);
    var width = startWidth;
    var x = Math.floor(Math.random() * 20 + 1);
    var id = setInterval(frame, x);
    function frame() {
      if (width >= maxWidth) {
        clearInterval(id);
        i = 0;
        console.log(scannedFiles);
      } else {
        width++;
        elem.style.width = width + "%";
      }
    }
  }
}
/*
progressBar = (
    function(progressBar){
      return function(p1, p2, p3) {
        console.log("progress bar called: ", p1, p2, p3);
      };
    }
)(progressBar);*/

function generateLinkFragement(arrFiles) {
  var li = "";
  var ni = 0;
  jQuery(".flow-root > ul").empty();
  for (var i = 0; i < arrFiles.length; i++) {
    var idx = i + ni;
    var fileName = arrFiles[i].name;
    var scannedFile = null;
    if (scannedFiles.has(fileName)) scannedFile = scannedFiles.get(fileName);
    var fileExtension = fileName
      .substr(fileName.lastIndexOf(".") + 1)
      .toUpperCase();
    li =
      li +
      '<li id="fileItem-' +
      idx +
      '" class="py-4">\n' +
      '  <div id="' +
      fileName +
      '" class="flex items-center space-x-4">\n' +
      '    <div class="flex-1 min-w-0">\n' +
      '      <p class="text-sm font-medium text-gray-900 truncate">' +
      fileName +
      "</p>\n" +
      '      <p class="text-xs text-gray-500 truncate">' +
      fileExtension +
      "</p>\n" +
      generateProgressBarFragement(scannedFile, fileName) +
      "    </div>" +
      generateScannedResultFragement(scannedFile) +
      "    <div>\n" +
      '      <a href="javascript:removeFile(' +
      idx +
      ')"' +
      '         class="inline-flex items-center shadow-sm px-2.5 py-0.5 border border-red-700 text-sm leading-5 font-medium rounded-full text-red-700 bg-white hover:bg-red-700 hover:text-white focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-offset-gray-50 focus:ring-red-700 transition ease-in-out">\n' +
      '        <svg aria-hidden="true" class="mr-1 h-4 w-4" fill="currentColor" viewBox="0 0 352 512" xmlns="http://www.w3.org/2000/svg">\n' +
      '          <path d="M193.94 256L296.5 153.44l21.15-21.15c3.12-3.12 3.12-8.19 0-11.31l-22.63-22.63c-3.12-3.12-8.19-3.12-11.31 0L160 222.06 36.29 98.34c-3.12-3.12-8.19-3.12-11.31 0L2.34 120.97c-3.12 3.12-3.12 8.19 0 11.31L126.06 256 2.34 379.71c-3.12 3.12-3.12 8.19 0 11.31l22.63 22.63c3.12 3.12 8.19 3.12 11.31 0L160 289.94 262.56 392.5l21.15 21.15c3.12 3.12 8.19 3.12 11.31 0l22.63-22.63c3.12-3.12 3.12-8.19 0-11.31L193.94 256z" fill-rule="evenodd" clip-rule="evenodd">\n' +
      "          </path>\n" +
      "        </svg>\n" +
      "        Remove file</a>\n" +
      "    </div>\n" +
      "  </div>\n" +
      "</li>\n";
  }
  return li;
}

function generateProgressBarFragement(scannedFile, fileName) {
  var div = "";
  if (null == scannedFile) {
    div =
      div +
      '      <div class="w-full bg-gray-200 h-1">\n' +
      '        <div id="progressBar-' +
      fileName +
      '"class="bg-blue-600 h-1"></div>' +
      "      </div>\n";
  } else {
    div =
      div +
      '      <div class="w-full bg-gray-200 h-1">\n' +
      '        <div class="bg-blue-600 h-1" style="width: 100%"></div>' +
      "      </div>\n";
  }
  return div;
}

function generateScannedResultFragement(scannedFile) {
  var div = "\n";
  if (null != scannedFile) {
    var scanResult = scannedFile["result"];
    if (scannedFile["hashValue"] === scanResult.sha256) {
      if (!scanResult.clean) {
        var note = scanResult.details;
        if ("offline" === scanResult.status) note = scanResult.status;
        div =
          div +
          '<div class="bg-orange-100 border-l-4 border-orange-500 text-orange-700 p-4" role="alert">\n' +
          '  <p class="font-bold">' +
          messageVirusWarned +
          "</p>\n" +
          '  <p class="text-sm font-medium text-gray-900 truncate">' +
          note +
          "</p>\n" +
          "</div>\n";
      }
    }
  }
  return div;
}

function getNextIndexFromUploadedFiles() {
  var nextIndex = 0;
  var uploadedFiles = jQuery(".flow-root > ul").children().last();
  var lastFileItemId = "" + uploadedFiles.attr("id");
  if (lastFileItemId.includes("fileItem", 0))
    nextIndex = parseInt(lastFileItemId.split("-")[1]) + 1;
  return nextIndex;
}

function removeFile(idx) {
  var fileName = jQuery("#fileItem-" + idx)
    .find("div > div > p")
    .first()
    .text();
  if (jQuery(".flow-root > ul").attr("role") === "list")
    jQuery(".flow-root > ul").empty();
  var files = [...jQuery("#file-upload")[0].files];
  files.splice(idx, 1);
  jQuery("#file-upload").val("");
  var fileList = new DataTransfer();
  files.forEach(function (file, key) {
    fileList.items.add(file);
  });
  jQuery("#file-upload")[0].files = fileList.files;
  uploadedFiles = [];
  scannedFiles.delete(fileName);
  jQuery("#file-upload").trigger("change");
}

jQuery("#requestForAssistance").on("draw.dt", function () {
  if (Number(totalElements) > 0) jQuery("#add-asset1").removeClass("hidden");
});

jQuery("#shoppingCart").on("draw.dt", function () {
  var dataTable = jQuery("#shoppingCart").DataTable();
  var selectedAssestsCount = dataTable.data().count();
  if (selectedAssestsCount == 0) {
    jQuery("#selectedAssets").removeClass("hidden");
    jQuery("#selectedAssets").addClass("hidden");
  }
});

function toggleDataTableSearchResult(hidden) {
  var anyFilterSelected = jQuery("#any_filter_selected").data(
    "any_filter_selected"
  );
  var searchResultElement = jQuery("#" + DATA_TABLE_SEARCH_RESULT_ELEMENT_ID);
  if (hidden && !anyFilterSelected) {
    searchResultElement.removeClass("hidden");
    searchResultElement.addClass("hidden");
  } else {
    searchResultElement.removeClass("hidden");
  }
}

function changeProductType(value) {
  if (jQuery("#pg3Type")[0].checked) {
    changeProductTypeFromTypeSection(value);
  } else if (jQuery("#pg3Manufacturer")[0].checked) {
    changeProductTypeFromManufacturerSection(value);
  }
}

function changeProductTypeFromTypeSection(value) {
  setSelectedFilterData(PRODUCT_TYPE_FILTER_ELEMENT_ID, value);
  resetFilters([
    PRODUCT_CATEGORY_FILTER_ELEMENT_ID,
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    PRODUCT_MODEL_FILTER_ELEMENT_ID,
    PRODUCT_SIZE_FILTER_ELEMENT_ID,
    PRODUCT_QUALITY_FILTER_ELEMENT_ID,
    PRODUCT_MANUFACTURER_FILTER_ELEMENT_ID,
  ]);
  if (typeof value !== "undefined" && value.length > 0) {
    populateDropDownList(
      PRODUCT_CATEGORY_FILTER_ELEMENT_ID,
      "productCategories"
    );
    disableDropDownList(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, false);
  } else {
    disableDropDownList(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, true);
  }
  populateSizes(value, "type");
  populateQuality(value, "type");
  populateManufacturer(value);
  populateDropDownList(
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    "productAttributes"
  );
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
  toggleDataTableSearchResult(value.length == 0);
}

function changeProductTypeFromManufacturerSection(value) {
  setSelectedFilterData(PRODUCT_TYPE_FILTER_ELEMENT_ID, value);
  resetFilters([
    PRODUCT_CATEGORY_FILTER_ELEMENT_ID,
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    PRODUCT_MODEL_FILTER_ELEMENT_ID,
    PRODUCT_SIZE_FILTER_ELEMENT_ID,
    PRODUCT_QUALITY_FILTER_ELEMENT_ID,
  ]);
  populateDropDownList(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, "productCategories");
  populateSizes(value, "type");
  populateQuality(value, "type");
  populateDropDownList(
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    "productAttributes"
  );
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
}

function changeProductCategory(value) {
  if (jQuery("#pg3Type")[0].checked) {
    changeProductCategoryFromTypeSection(value);
  } else if (jQuery("#pg3Manufacturer")[0].checked) {
    changeProductCategoryFromManufacturerSection(value);
  }
}

function changeProductCategoryFromTypeSection(value) {
  setSelectedFilterData(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, value);
  resetFilters([
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    PRODUCT_MODEL_FILTER_ELEMENT_ID,
    PRODUCT_SIZE_FILTER_ELEMENT_ID,
    PRODUCT_QUALITY_FILTER_ELEMENT_ID,
    PRODUCT_MANUFACTURER_FILTER_ELEMENT_ID,
  ]);
  populateSizes(value, "category");
  populateQuality(value, "category");
  populateManufacturer(value, "category");
  populateDropDownList(
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    "productAttributes"
  );
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
}

function changeProductCategoryFromManufacturerSection(value) {
  setSelectedFilterData(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, value);
  resetFilters([
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    PRODUCT_MODEL_FILTER_ELEMENT_ID,
    PRODUCT_SIZE_FILTER_ELEMENT_ID,
    PRODUCT_QUALITY_FILTER_ELEMENT_ID,
  ]);
  populateSizes(value, "category");
  populateQuality(value, "category");
  populateDropDownList(
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    "productAttributes"
  );
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
}

function changeManufacturerDropdown(value) {
  setSelectedFilterData(PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID, value);
  resetFilters([
    PRODUCT_CATEGORY_FILTER_ELEMENT_ID,
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    PRODUCT_MODEL_FILTER_ELEMENT_ID,
    PRODUCT_SIZE_FILTER_ELEMENT_ID,
    PRODUCT_QUALITY_FILTER_ELEMENT_ID,
    PRODUCT_TYPE_FILTER_ELEMENT_ID,
  ]);
  if (typeof value !== "undefined" && value.length > 0) {
    populateDropDownList(
      PRODUCT_CATEGORY_FILTER_ELEMENT_ID,
      "productCategories"
    );
    populateDropDownList(PRODUCT_TYPE_FILTER_ELEMENT_ID, "productTypes");
    disableDropDownList(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, false);
    disableDropDownList(PRODUCT_TYPE_FILTER_ELEMENT_ID, false);
  } else {
    disableDropDownList(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, true);
    disableDropDownList(PRODUCT_TYPE_FILTER_ELEMENT_ID, true);
  }
  populateSizes(value, "manufacturer");
  populateQuality(value, "manufacturer");
  populateDropDownList(
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    "productAttributes"
  );
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
  toggleDataTableSearchResult(value.length == 0);
}

function changeAttribute(value) {
  setSelectedFilterData(PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID, value);
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
  toggleDataTableSearchResult(value.length == 0);
}

function changeModel(value) {
  setSelectedFilterData(PRODUCT_MODEL_FILTER_ELEMENT_ID, value);
  toggleDataTableSearchResult(value.length == 0);
}

function disableDropDownList(eId, value) {
  var firstOption = jQuery("#" + eId + " option:first").text();
  var sel_ddl = jQuery("#" + eId);
  if (value) {
    sel_ddl.off("change");
    sel_ddl.find("option").remove();
    sel_ddl.append('<option value="">' + firstOption + "</option>");
  }
  sel_ddl.prop("disabled", value);
}

function populateDropDownList(eId, ctx) {
  var url = generateRequestorBaseURL(baseURL);
  url = url.substring(0, url.lastIndexOf("/"));

  var productType_selected = getSelectedFilterData(
    PRODUCT_TYPE_FILTER_ELEMENT_ID
  );
  var category_selected = getSelectedFilterData(
    PRODUCT_CATEGORY_FILTER_ELEMENT_ID
  );
  var attribute_selected = getSelectedFilterData(
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID
  );
  var manufacturer_selected = getSelectedFilterData(
    PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID
  );

  if (
    typeof productType_selected !== "undefined" &&
    productType_selected.length > 0
  )
    url = url + "/productTypeId/" + productType_selected;

  if (typeof category_selected !== "undefined" && category_selected.length > 0)
    url = url + "/productCategoryId/" + category_selected;

  if (
    typeof attribute_selected !== "undefined" &&
    attribute_selected.length > 0
  )
    url = url + "/productAttributeId/" + attribute_selected;

  if (
    typeof manufacturer_selected !== "undefined" &&
    manufacturer_selected.length > 0
  )
    url = url + "/manufacturerId/" + manufacturer_selected;

  url = url + "/" + ctx;
  refreshDropDownList(eId, url);
}

function refreshDropDownList(eId, ajaxURL) {
  var params = jQuery.extend({}, doAjax_params_default);
  if (ajaxPOST) {
    params["requestType"] = "POST";
  }
  params["url"] = ajaxURL;
  params["async"] = true;

  doAjax(params)
    .then(function (json) {
      //console.log(ajaxURL);
      //console.log(json);
      var firstOption = jQuery("#" + eId + " option:first").text();
      var select = jQuery("#" + eId);
      select.off("change");
      select.find("option").remove();
      select.append('<option value="">' + firstOption + "</option>");
      for (var id in json) {
        select.append('<option value="' + id + '">' + json[id] + "</option>");
      }
    })
    .catch(function (err) {
      console.log(err);
    });
}

function populateProductTypes(value) {
  var url = generateRequestorBaseURL(baseURL);
  url = url.substring(0, url.lastIndexOf("/"));
  if (value.length == 0) url = url + "/productTypes";
  else url = url + "/requestors/" + value + "/productTypes";
  refreshElements(PRODUCT_TYPE_FILTER_ELEMENT_ID, url);
}

function populateProductCatetories(value) {
  var url = generateRequestorBaseURL(baseURL);
  url = url.substring(0, url.lastIndexOf("/"));
  if (value.length == 0) url = url + "/productCategories";
  else url = url + "/productTypes/" + value + "/productCategories";
  refreshElements(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, url);
}

function refreshElements(eId, ajaxURL) {
  var params = jQuery.extend({}, doAjax_params_default);
  if (ajaxPOST) {
    params["requestType"] = "POST";
  }
  params["url"] = ajaxURL;
  params["async"] = true;

  doAjax(params)
    .then(function (json) {
      refreshProductCategory(eId, json);
    })
    .catch(function (err) {
      console.log(err);
    });
}

function refreshProductCategory(id, options) {
  var firstOption = jQuery("#" + id + " option:first").text();
  var select = jQuery("#" + id);
  select.off("change");
  select.find("option").remove();
  select.append('<option value="">' + firstOption + "</option>");
  for (var categoryId in options) {
    select.append(
      '<option value="' + categoryId + '">' + options[categoryId] + "</option>"
    );
  }
}

function pg3SizeChange(value) {
  populateQuality(value, "size");
  if (jQuery("#pg3Type")[0].checked) {
    populateManufacturer(value, "size");
  }
}

function pg3QualityChange(value) {
  if (jQuery("#pg3Type")[0].checked) {
    populateManufacturer(value, "quality");
  }
}

function pg3ManufacturerChange(value) {
  //TODO: Update attribute and model dropdown here
}

function handleAuthRadioClick(radio) {
  var nextButton = jQuery("#pg3AuthNext");
  if (radio.value === "yes") {
    nextButton.prop("disabled", false);
  } else {
    nextButton.prop("disabled", true);
  }
}

function populateSizes(value, changed) {
  var url = generateRequestorBaseURL(baseURL);
  url = url.substring(0, url.lastIndexOf("/"));
  var isTypeSection = jQuery("#pg3Type")[0].checked;

  if (value.length == 0) {
    if (changed === "manufacturer" || (changed === "type" && isTypeSection)) {
      var sizes = jQuery("#pg3Sizes");
      sizes.off("change");
      sizes.find("div").remove();
      sizes.append(
        '<div class="table-filter"><label><input type="checkbox" id="pg3SizeNA" value="na" name="pg3Size" class="align-middle relative" disabled> N/A</label></div>'
      );
      return;
    }
  }

  if (changed === "manufacturer") {
    var typeVal = jQuery("#" + PRODUCT_TYPE_FILTER_ELEMENT_ID).val();
    var categoryVal = jQuery("#" + PRODUCT_CATEGORY_FILTER_ELEMENT_ID).val();

    if (typeof categoryVal !== "undefined" && categoryVal.length != 0) {
      url = url + "/productCategoryId/" + categoryVal;
    } else if (typeof typeVal !== "undefined" && typeVal.length != 0) {
      url = url + "/productTypeId/" + typeVal;
    }

    url = url + "/manufacturerId/" + value + "/productSizes";
  }

  if (changed === "type") {
    if (isTypeSection) {
      var categoryVal = jQuery("#" + PRODUCT_CATEGORY_FILTER_ELEMENT_ID).val();

      if (typeof categoryVal !== "undefined" && categoryVal.length != 0) {
        url = url + "/productCategoryId/" + categoryVal;
      }

      url = url + "/productTypeId/" + value + "/productSizes";
    } else {
      return populateSizes(
        jQuery("#" + PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID).val(),
        "manufacturer"
      );
    }
  }

  if (changed === "category") {
    if (isTypeSection) {
      return populateSizes(
        jQuery("#" + PRODUCT_TYPE_FILTER_ELEMENT_ID).val(),
        "type"
      );
    } else {
      return populateSizes(
        jQuery("#" + PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID).val(),
        "manufacturer"
      );
    }
  }

  refreshElementsSQM("pg3Sizes", "pg3Size", url);
}

function populateQuality(value, changed) {
  var url = generateRequestorBaseURL(baseURL);
  url = url.substring(0, url.lastIndexOf("/"));
  var isTypeSection = jQuery("#pg3Type")[0].checked;

  if (value.length == 0) {
    if (changed === "manufacturer" || (changed === "type" && isTypeSection)) {
      var quality = jQuery("#pg3Qualities");
      quality.off("change");
      quality.find("div").remove();
      quality.append(
        '<div class="table-filter"><label><input type="checkbox" id="pg3QualityNA" value="na" name="pg3Quality" class="align-middle relative" disabled> N/A</label></div>'
      );
      return;
    }
  }

  if (changed === "manufacturer") {
    var typeVal = jQuery("#" + PRODUCT_TYPE_FILTER_ELEMENT_ID).val();
    var categoryVal = jQuery("#" + PRODUCT_CATEGORY_FILTER_ELEMENT_ID).val();

    if (typeof categoryVal !== "undefined" && categoryVal.length != 0) {
      url = url + "/productCategoryId/" + categoryVal;
    } else if (typeof typeVal !== "undefined" && typeVal.length != 0) {
      url = url + "/productTypeId/" + typeVal;
    }

    // Find all values that are checked for size
    var selectedSizes = "";
    jQuery("input:checkbox[name=pg3Size]:checked").each(function () {
      selectedSizes = selectedSizes + jQuery(this).val() + ",";
    });
    selectedSizes = selectedSizes.slice(0, -1);

    if (selectedSizes.length != 0) {
      url = url + "/productSizes/" + selectedSizes;
    }

    url = url + "/manufacturerId/" + value + "/productQuality";
  }

  if (changed === "type") {
    if (isTypeSection) {
      var categoryVal = jQuery("#" + PRODUCT_CATEGORY_FILTER_ELEMENT_ID).val();

      if (typeof categoryVal !== "undefined" && categoryVal.length != 0) {
        url = url + "/productCategoryId/" + categoryVal;
      }

      // Find all values that are checked for size
      var selectedSizes = "";
      jQuery("input:checkbox[name=pg3Size]:checked").each(function () {
        selectedSizes = selectedSizes + jQuery(this).val() + ",";
      });
      selectedSizes = selectedSizes.slice(0, -1);

      if (selectedSizes.length != 0) {
        url = url + "/productSizes/" + selectedSizes;
      }

      url = url + "/productTypeId/" + value + "/productQuality";
    } else {
      return populateQuality(
        jQuery("#" + PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID).val(),
        "manufacturer"
      );
    }
  }

  if (changed === "category" || changed === "size") {
    if (isTypeSection) {
      return populateQuality(
        jQuery("#" + PRODUCT_TYPE_FILTER_ELEMENT_ID).val(),
        "type"
      );
    } else {
      return populateQuality(
        jQuery("#" + PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID).val(),
        "manufacturer"
      );
    }
  }

  console.log(url);
  refreshElementsSQM("pg3Qualities", "pg3Quality", url);
}

function populateManufacturer(value, changed) {
  var url = generateRequestorBaseURL(baseURL);
  url = url.substring(0, url.lastIndexOf("/"));

  if (changed === "category") {
    if (value.length == 0) {
      return populateManufacturer(
        jQuery("#" + PRODUCT_TYPE_FILTER_ELEMENT_ID).val()
      );
    } else {
      url =
        url +
        "/productCategoryId/" +
        value +
        "/productSizes/none/productQualities/none/productManufacturer";
    }
  } else if (changed === "size" || changed === "quality") {
    var categoryVal = jQuery("#" + PRODUCT_CATEGORY_FILTER_ELEMENT_ID).val();
    var typeVal = jQuery("#" + PRODUCT_TYPE_FILTER_ELEMENT_ID).val();

    // Find all values that are checked for size
    var selectedSizes = "";
    jQuery("input:checkbox[name=pg3Size]:checked").each(function () {
      selectedSizes = selectedSizes + jQuery(this).val() + ",";
    });
    selectedSizes = selectedSizes.slice(0, -1);

    var selectedQuality = "";
    jQuery("input:checkbox[name=pg3Quality]:checked").each(function () {
      selectedQuality = selectedQuality + jQuery(this).val() + ",";
    });
    selectedQuality = selectedQuality.slice(0, -1);

    if (categoryVal.length == 0) {
      // If size was able to be changed, type and category can't both be 'All'
      url = url + "/productTypeId/" + typeVal;
    } else {
      url = url + "/productCategoryId/" + categoryVal;
    }

    if (selectedSizes.length != 0) {
      url = url + "/productSizes/" + selectedSizes;
    } else {
      url = url + "/productSizes/none";
    }

    if (selectedQuality.length != 0) {
      url = url + "/productQualities/" + selectedQuality;
    } else {
      url = url + "/productQualities/none";
    }

    url = url + "/productManufacturer";
  } else {
    if (value.length == 0) {
      var quality = jQuery("#pg3Manufacturers");
      quality.off("change");
      quality.find("div").remove();
      quality.append(
        '<div class="table-filter"><label><input type="checkbox" id="pg3pg3ManufacturerNA" value="na" name="pg3Manufacturer" class="align-middle relative" disabled> N/A</label></div>'
      );

      return;
    } else {
      url =
        url +
        "/productTypeId/" +
        value +
        "/productSizes/none/productQualities/none/productManufacturer";
    }
  }
  console.log("populateManufacturer: URL = " + url);
  refreshElementsSQM("pg3Manufacturers", "pg3Manufacturer", url);
}

function refreshElementsSQM(eId, name, ajaxURL) {
  var params = jQuery.extend({}, doAjax_params_default);
  if (ajaxPOST) {
    params["requestType"] = "POST";
  }
  params["url"] = ajaxURL;
  params["async"] = true;

  doAjax(params)
    .then(function (json) {
      refreshProductSQM(eId, name, json);
    })
    .catch(function (err) {
      console.log(err);
    });
}

function refreshProductSQM(id, name, options) {
  var select = jQuery("#" + id);
  select.off("change");
  select.find("div").remove();

  if (Object.keys(options).length == 0) {
    select.append(
      '<div class="table-filter"><label><input type="checkbox" id="' +
        id +
        'NA" value="na" name="' +
        id +
        '" class="align-middle relative" disabled> N/A</label></div>'
    );
  }

  for (var selectionId in options) {
    select.append(
      '<div class="table-filter"><label><input type="checkbox" onchange="' +
        name +
        'Change(this.value)" id="' +
        id +
        selectionId +
        '" value="' +
        selectionId +
        '" name="' +
        name +
        '" class="align-middle relative"> ' +
        options[selectionId] +
        "</label></div>"
    );
  }
}

function changeFormPage(tabName) {
  menuItems.removeClass("active");

  var tab = jQuery("li." + tabName);

  tab.addClass("active");

  refreshSections(tab);

  document.querySelector("#rfaMainContainer").scrollIntoView();
}

// tab-1    Authorization page
// tab-2    Contact Information page
// tab-3    Request Form page
// tab-4    Review page

function nextAuthorization() {
  changeFormPage("tab-2");
}

function backContactInfo() {
  changeFormPage("tab-1");
}

function nextContactInfo() {
  contactTriedNext = true;
  jQuery("#pg4RequestedDate").text(jQuery("#requested-date").val());
  var provincialAuthority = "";
  var provList = jQuery("#provincial-authority").val();

  provList.forEach(function (prov) {
    provincialAuthority += prov + ", ";
  });

  provincialAuthority = provincialAuthority.slice(0, -2);
  jQuery("#pg4ProvincialAuthority").text(provincialAuthority);

  jQuery("#pg4RequestorName").text(jQuery("#requestor").val().trim());
  jQuery("#pg4ContactEmail").text(jQuery("#email").val().trim());
  jQuery("#pg4ContactPhone").text(jQuery("#phone-number").val().trim());

  jQuery("#pg4RecipientName").text(jQuery("#name").val().trim());
  jQuery("#pg4RecipientPhone").text(jQuery("#phone-delivery").val().trim());

  var deliveryAddress = jQuery("#street-number").val().trim() + " ";
  deliveryAddress += jQuery("#street-name").val().trim() + ", ";
  deliveryAddress += jQuery("#city").val().trim() + ", ";
  deliveryAddress += jQuery("#province").val().trim() + "  ";
  deliveryAddress += jQuery("#postal-code").val().trim() + "  ";
  deliveryAddress += jQuery("#Specifications").val().trim();
  jQuery("#pg4DeliveryAddress").text(deliveryAddress);

  // do field verification

  var emailQuestionsVerified = verifyEmailQuestion();
  var requestedDateVerified = verifyDates("#requested-date");
  var liveDateVerified = verifyDates("#live-date");
  var provincialAuthorityVerified = verifyProvincialAuthority();
  var requestorVerified = verifyTextFields("#requestor");
  var authorityVerified = verifyTextFields("#authority");
  var emailVerified = verifyEmailInput();
  var phoneVerified = verifyPhoneNumbers("#phone-number");
  var deliveryNameVerified = verifyTextFields("#name");
  var deliveryPhoneVerified = verifyPhoneNumbers("#phone-delivery");
  var streetNumberVerified = verifyStreetNumber();
  var streetNameVerified = verifyTextFields("#street-name");
  var cityVerified = verifyTextFields("#city");
  var postalCodeVerified = verifyPostalCode();
  var specificationsVerified = verifySpecifications();

  // file upload virus scan start
  var form_data = new FormData();
  var totalfiles = document.getElementById("file-upload").files.length;
  var areFilesClean = true;
  for (var index = 0; index < totalfiles; index++) {
    form_data.append(
      "multipleFiles",
      document.getElementById("file-upload").files[index]
    );
  }
  if (totalfiles > 0) {
    // TODO: Review with team on how to inject correct url below instead of hardcoding it
    jQuery
      .ajax({
        url: "http://localhost:8081/scan",
        type: "post",
        data: form_data,
        dataType: "json",
        contentType: false,
        processData: false,
        async: false,
      })
      .done(function (data) {
        console.log(JSON.stringify(data));

        for (var i = 0; i < data.scanResults.length; i++) {
          if (!data.scanResults[i].clean) {
            areFilesClean = false;
            break;
          }
        }
      })
      .fail(function () {
        console.log(
          "Failure in uploading files for virus scan! Please contact your System Administrator."
        );
        areFilesClean = false;
      });
  }
  // file upload virus scan end

  if (!areFilesClean) {
    jQuery("#pg3ContactInfoVirusMsg").show();
    document.querySelector("#pg3ContactInfoVirusMsg").scrollIntoView();
  } else {
    jQuery("#pg3ContactInfoVirusMsg").hide();
  }

  console.log("areFilesClean: " + areFilesClean);

  if (
    emailQuestionsVerified &&
    requestedDateVerified &&
    liveDateVerified &&
    provincialAuthorityVerified &&
    requestorVerified &&
    authorityVerified &&
    emailVerified &&
    phoneVerified &&
    deliveryNameVerified &&
    deliveryPhoneVerified &&
    streetNumberVerified &&
    streetNameVerified &&
    cityVerified &&
    postalCodeVerified &&
    specificationsVerified
  ) {
    jQuery("#pg3ContactInfoErrorMsg").hide();
    if (areFilesClean) {
      changeFormPage("tab-3");
    }
  } else {
    //Display error list
    jQuery("#error-list").empty();
    jQuery(".error-label").each(function () {
      var message =
        jQuery("#contactinformation")
          .find('.info-label[for="' + jQuery(this).attr("for") + '"]')
          .text()
          .replace("*", "") +
        " - " +
        jQuery(this).text();
      if (jQuery(this).is(":visible")) {
        jQuery("#error-list").append(
          jQuery("<li>")
            .attr("id", jQuery(this).attr("for") + "-li")
            .append(
              jQuery("<a>")
                .attr("href", "#" + jQuery(this).attr("for"))
                .text(message)
            )
        );
      }
    });
    jQuery("#pg3ContactInfoErrorMsg").show();
    document.querySelector("#contactinformation").scrollIntoView();
  }
}

function verifyEmailQuestion() {
  var val = jQuery("input[name=pre-questions]:checked").length;
  if (val == 0) {
    var borderDivs = jQuery("div[data-name='pg3AuthQ1Border']");
    borderDivs.removeClass();
    borderDivs.addClass("radio-invalid");
    jQuery("#pre-questions-yes-invalid").removeClass("hidden");
    return false;
  }
  return true;
}

function verifyDates(date) {
  var val = jQuery(date).val();
  if (val == "") {
    jQuery(date).addClass("border-red-500");
    jQuery(date + "-invalid").removeClass("hidden");
    return false;
  }
  return true;
}

//PROVINCIAL AUTHORITY
function verifyProvincialAuthority() {
  var val = jQuery("#provincial-authority").val();
  if (val.length == 0) {
    // we need to start from top span and find the child span, so that we only target
    // the specific select2 dropdown
    var spanBorders = jQuery('span[data-select2-id="1"]')
      .children(0)
      .children(0);
    spanBorders.addClass("select-invalid-custom");
    jQuery("#provincial-authority-invalid").removeClass("hidden");
    return false;
  }
  return true;
}
//

function verifyTextFields(field) {
  var val = jQuery(field).val().trim();
  if (val.length == 0 || val.length > 50) {
    jQuery(field).addClass("border-red-500");
    jQuery(field + "-invalid").removeClass("hidden");
    return false;
  }
  return true;
}

function verifyEmailInput() {
  var val = jQuery("#email").val().trim();
  var regex =
    /^([a-zA-Z0-9_\-\.]+)@(([[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.)|(([a-zA-Z0-9\-]+([\.]?\w+)*\.)))(([a-zA-Z]{2,})|[0-9]{1,3}|(((XN)|(xn))--([a-zA-Z0-9])))(]?)$/;
  if (!regex.test(val)) {
    jQuery("#email").addClass("border-red-500");
    jQuery("#email-invalid").removeClass("hidden");
    return false;
  }
  return true;
}

function verifyPhoneNumbers(phone) {
  var val = jQuery(phone).val().trim();
  if (val.length != 10 || !/^\d+$/.test(val)) {
    jQuery(phone).addClass("border-red-500");
    jQuery(phone + "-invalid").removeClass("hidden");
    return false;
  }
  return true;
}

function verifyStreetNumber() {
  var val = jQuery("#street-number").val().trim();
  if (val.length == 0 || !/^\d+$/.test(val) || val.length > 50) {
    jQuery("#street-number").addClass("border-red-500");
    jQuery("#street-number-invalid").removeClass("hidden");
    return false;
  }
  return true;
}

function verifyPostalCode() {
  var val = jQuery("#postal-code").val().trim();
  var regex = /[a-zA-Z][0-9][a-zA-Z][0-9][a-zA-Z][0-9]/;
  if (val.length != 6 || !regex.test(val)) {
    jQuery("#postal-code").addClass("border-red-500");
    jQuery("#postal-code-invalid").removeClass("hidden");
    return false;
  }
  return true;
}

function verifySpecifications() {
  var val = jQuery("#Specifications").val().trim();
  if (val.length == 0) {
    jQuery("#Specifications").addClass("border-red-500");
    jQuery("#Specifications-invalid").removeClass("hidden");
    return false;
  }
  return true;
}

function backRequestForm() {
  changeFormPage("tab-2");
}

function nextRequestForm() {
  var dataTable = jQuery("#shoppingCart").DataTable();
  var data = dataTable.rows().data();
  jQuery("#reviewAssetsTable").DataTable().clear();
  jQuery("#reviewAssetsTable").DataTable().rows.add(data).draw();

  changeFormPage("tab-4");
}

function backReview() {
  changeFormPage("tab-3");
}

function submitReview() {
  var requestedDate = jQuery("#requested-date").val();

  var provincialAuthority = "";
  var provList = jQuery("#provincial-authority").val();

  provList.forEach(function (prov) {
    provincialAuthority += prov + ", ";
  });

  // provincialAuthority = provincialAuthority.slice(0, -2);

  var requestor = jQuery("#requestor").val().trim();
  var email = jQuery("#email").val().trim();
  var phoneNumber = jQuery("#phone-number").val().trim();
  var name = jQuery("#name").val().trim();
  var phoneDelivery = jQuery("#phone-delivery").val().trim();

  var streetNumber = jQuery("#street-number").val().trim();
  var streetName = jQuery("#street-name").val().trim();
  var city = jQuery("#city").val().trim();
  var province = jQuery("#province").val().trim();
  var postalCode = jQuery("#postal-code").val().trim();
  var specs = jQuery("#Specifications").val().trim();

  var assetList = [];
  for (
    let i = 0;
    i < jQuery("#reviewAssetsTable").DataTable().rows().data().length;
    i++
  ) {
    assetList[i] = {
      masterListId: jQuery("#reviewAssetsTable").DataTable().rows().data()[i]
        .masterListId,
    };
  }

  var payload = {
    requestorId: "4",
    requestorProfileId: "1",
    contactName: requestor,
    contactEmail: email,
    contactPhoneNumber: phoneNumber,
    receiverName: name,
    receiverPhoneNumber: phoneDelivery,
    streetNumber: streetNumber,
    streetName: streetName,
    city: city,
    provinceId: 2,
    postalCode: postalCode,
    needDate: requestedDate,
    assetDTOs: assetList,
  };

  console.log("payload: " + JSON.stringify(payload));

  //location.href = "rfaConfirmation";
  var form_data = new FormData();
  var totalfiles = document.getElementById("file-upload").files.length;
  var areFilesClean = true;
  for (var index = 0; index < totalfiles; index++) {
    form_data.append(
      "multipleFiles",
      document.getElementById("file-upload").files[index]
    );
  }
  var requestorId = 4; // hardcoding for demo, will remove the follow two calls and replace with SpringMVC form submit
  if (totalfiles > 0) {
    // TODO: Review with team on how to inject correct url below instead of hardcoding it
    jQuery
      .ajax({
        url: "http://localhost:8081/scanAndUpload/" + requestorId,
        type: "post",
        data: form_data,
        dataType: "json",
        contentType: false,
        processData: false,
        async: false,
      })
      .done(function (data) {
        console.log(JSON.stringify(data));

        for (var i = 0; i < data.scanResults.length; i++) {
          if (!data.scanResults[i].clean) {
            areFilesClean = false;
            break;
          }
        }
      })
      .fail(function () {
        console.log(
          "Failure in uploading files for virus scan and upload! Please contact your System Administrator."
        );
      });
  }
  // file upload virus scan end
  var confirmationId = 0;
  // TODO: Replace with Spring MVC form submit after demo has been done.
  jQuery
    .ajax({
      url: "http://localhost:8888/rfa/save",
      //url: "/api/rfa/submit",
      type: "post",
      data: JSON.stringify(payload),
      dataType: "json",
      contentType: "application/json",
      //processData: false,
      async: false,
    })
    .done(function (data) {
      console.log(JSON.stringify(data));
      confirmationId = data.requestHeaderId;
    })
    .fail(function () {
      console.log(
        "Failure in submitting RFA Form. Please contact your System Administrator!"
      );
    });

  document.getElementById("confirmationId").value = "RFA-" + confirmationId;
  document.getElementById("confirmationForm").submit();

  return false;
}

function onAuthQuestionRadioClick(button) {
  var borderDivs = jQuery("div[data-name='pg3AuthQ1Border']");
  borderDivs.removeClass();
  borderDivs.addClass("radio-main");
  jQuery(button).prop("checked", true);
  jQuery("#pre-questions-yes-invalid").addClass("hidden");
  jQuery("#pre-questions-yes-li").remove();
}

//Handles error messages for contact info form after next button has been clicked once
function requestedFieldOnChange(field) {
  var valid = true;
  if (contactTriedNext) {
    var field_id = jQuery(field).attr("id");
    if (
      jQuery.inArray(field_id, [
        "requestor",
        "authority",
        "name",
        "street-name",
        "city",
      ]) >= 0
    ) {
      valid = verifyTextFields("#" + field_id);
    } else if (jQuery.inArray(field_id, ["requested-date", "live-date"]) >= 0) {
      valid = verifyDates("#" + field_id);
    } else if (
      jQuery.inArray(field_id, ["phone-number", "phone-delivery"]) >= 0
    ) {
      valid = verifyPhoneNumbers("#" + field_id);
    } else if (jQuery(field).attr("id") == "provincial-authority") {
      valid = verifyProvincialAuthority();
    } else if (jQuery(field).attr("id") == "street-number") {
      valid = verifyStreetNumber();
    } else if (jQuery(field).attr("id") == "postal-code") {
      valid = verifyPostalCode();
    } else if (jQuery(field).attr("id") == "email") {
      valid = verifyEmailInput();
    } else if (jQuery(field).attr("id") == "Specifications") {
      valid = verifySpecifications();
    }

    if (valid) {
      jQuery(field).removeClass("border-red-500");
      jQuery("#" + field_id + "-invalid").addClass("hidden");
      jQuery("#" + field_id + "-li").remove();
    } else {
      jQuery(field).addClass("border-red-500");
      jQuery("#" + field_id + "-invalid").removeClass("hidden");
      if (jQuery("#" + field_id + "-li").length == 0) {
        var message =
          jQuery("#contactinformation")
            .find('.info-label[for="' + field_id + '"]')
            .text()
            .replace("*", "") +
          " - " +
          jQuery("#" + field_id + "-invalid").text();
        jQuery("#error-list").append(
          jQuery("<li>")
            .attr("id", field_id + "-li")
            .append(
              jQuery("<a>")
                .attr("href", "#" + field_id)
                .text(message)
            )
        );
      }
      //Show error list if it's currently invisible
      if (!jQuery("#pg3ContactInfoErrorMsg").is(":visible")) {
        jQuery("#pg3ContactInfoErrorMsg").show();
      }
    }
  }
  //Hide error list if it's empty
  if (!jQuery("#error-list li").length) {
    jQuery("#pg3ContactInfoErrorMsg").hide();
  }
  return valid;
}

//PROVINCIAL AUTHORITY CLEANUP
function provincialAuthorityFieldOnChange(field) {
  if (requestedFieldOnChange(field)) {
    var spanBorders = jQuery('span[data-select2-id="1"]')
      .children(0)
      .children(0);
    spanBorders.removeClass("select-invalid-custom");
  }
}

function addAssetButton() {
  var shoppingCart = jQuery("#shoppingCart").DataTable();
  var selectedData = jQuery("#requestForAssistance")
    .DataTable()
    .rows({ selected: true })
    .data();

  for (var i = 0; i < selectedData.length; i++) {
    var assetExists = false;
    var rowData = selectedData[i];
    //console.log(rowData);
    // check cart to see if asset is already added
    for (var j = 0; j < shoppingCart.rows().count(); j++) {
      if (
        rowData["masterListId"] ===
        shoppingCart.rows(j).data()[0]["masterListId"]
      ) {
        assetExists = true;

        rowData["quantity"] += 1;
        shoppingCart.rows(j).data(rowData);
        break;
      }
    }

    if (!assetExists) {
      rowData["quantity"] = 1;
      shoppingCart.row.add(rowData);
      jQuery("#selectedAssets").removeClass("hidden");
    }
  }

  shoppingCart.rows().invalidate().draw();
}

function changeRequestFormRadio(radio) {
  resetFilters([
    PRODUCT_TYPE_FILTER_ELEMENT_ID,
    PRODUCT_CATEGORY_FILTER_ELEMENT_ID,
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    PRODUCT_MODEL_FILTER_ELEMENT_ID,
    PRODUCT_SIZE_FILTER_ELEMENT_ID,
    PRODUCT_QUALITY_FILTER_ELEMENT_ID,
    PRODUCT_MANUFACTURER_FILTER_ELEMENT_ID,
  ]);

  document.getElementById("requestProductTypeFilter").style.display = "block";
  document.getElementById("modelNumber").style.display = "none";

  if (radio.id === "pg3Type") {
    jQuery("#supplierTableFilterDropdown").attr("hidden", true);
    jQuery("#supplierTableFilter").attr("hidden", false);

    disableDropDownList(PRODUCT_TYPE_FILTER_ELEMENT_ID, false);
    populateDropDownList(PRODUCT_TYPE_FILTER_ELEMENT_ID, "productTypes");

    jQuery("#" + PRODUCT_TYPE_FILTER_ELEMENT_ID).prop("selectedIndex", 0);
    changeProductTypeFromTypeSection("");
  } else if (radio.id === "pg3Manufacturer") {
    jQuery("#supplierTableFilterDropdown").attr("hidden", false);
    jQuery("#supplierTableFilter").attr("hidden", true);

    jQuery("#" + PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID).prop(
      "selectedIndex",
      0
    );
    changeManufacturerDropdown("");
  } else {
    document.getElementById("modelNumber").style.display = "block";
    document.getElementById("requestProductTypeFilter").style.display = "none";
  }

  toggleDataTableSearchResult(true);
}

async function hashfile(file) {
  if (!scannedFiles.has(file.name)) {
    let p = await readbinaryfile(file)
      .then(function (result) {
        result = new Uint8Array(result);
        return window.crypto.subtle.digest("SHA-256", result);
      })
      .then(function (result) {
        result = new Uint8Array(result);
        return Uint8ArrayToHexString(result).toUpperCase();
      })
      .then(function (result) {
        scannedFiles.set(file.name, new UploadedFile(file.name, result));
        progressFile(file, 1, 30);
      });
  }
}

function readbinaryfile(file) {
  return new Promise((resolve, reject) => {
    var fr = new FileReader();
    fr.onload = () => {
      resolve(fr.result);
    };
    fr.readAsArrayBuffer(file);
  });
}

function Uint8ArrayToHexString(ui8array) {
  var hexstring = "",
    h;
  for (var i = 0; i < ui8array.length; i++) {
    h = ui8array[i].toString(16);
    if (h.length == 1) {
      h = "0" + h;
    }
    hexstring += h;
  }
  var p = Math.pow(2, Math.ceil(Math.log2(hexstring.length)));
  hexstring = hexstring.padStart(p, "0");
  return hexstring;
}

class UploadedFile {
  constructor(fileName, hashValue) {
    this.fileName = fileName;
    this.hashValue = hashValue;
    this.scanned = false;
    this.result = null;
  }
  /* 
  set scanned(val){
    this.scanned = val;
  }
  
  get scanned(){
     return this.scanned;
  }
  
  set scanResult(val){
    this.scanResult = val;
  }
  
  get scanResult(){
    return this.scanResult;
  }
*/
}
