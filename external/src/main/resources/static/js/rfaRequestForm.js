var PRODUCT_TYPE_FILTER_ELEMENT_ID = "productTypeId-filter";
var PRODUCT_CATEGORY_FILTER_ELEMENT_ID = "productCategoryId-filter";
var PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID = "productAttributeId-filter";
var PRODUCT_MODEL_FILTER_ELEMENT_ID = "productModelId-filter";
var PRODUCT_MODELDROPDOWN_FILTER_ELEMENT_ID = "modelNumberSearch";
var PRODUCT_MODEL_HIDDEN_ELEMENT_ID = "productModelId";
var PRODUCT_SIZE_FILTER_ELEMENT_ID = "productSizeId-filter";
var PRODUCT_SIZE_CHECKBOX_ELEMENT_ID = "productSizeId";
var PRODUCT_QUALITY_CHECKBOX_ELEMENT_ID = "productQualityId";
var PRODUCT_MANUFACTURER_CHECKBOX_GROUP_ID = "pg3Manufacturers";
var PRODUCT_MANUFACTURER_CHECKBOX_ELEMENT_ID = "manufacturerId";
var PRODUCT_QUALITY_FILTER_ELEMENT_ID = "productQualityId-filter";
var PRODUCT_MANUFACTURER_FILTER_ELEMENT_ID = "manufacturerId-filter";
var PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID =
  "manufacturerId-filter-dropdown";

var DATA_TABLE_SEARCH_RESULT_ELEMENT_ID = "rfaSearchResultSection";

jQuery(document).ready(function () {
  BACKEND_SORT = false;
  init();
});

jQuery(document).on("click", "input.tableCheckbox", function () {
  if (jQuery("#requestForAssistance_info").children()[0].tagName != "BR")
    jQuery("#requestForAssistance_info").children().before("<br>");
});

jQuery(document).on("keydown click", ".paginate_button", function (e) {
  if (jQuery(e.target).attr("aria-controls") === "requestForAssistance")
    jQuery("#requestForAssistance_info").children().prepend("<br>");
});

function init() {
  var checkedAssistanceTypeElement = jQuery(
    "input[name='requestType']:checked"
  );
  if (typeof checkedAssistanceTypeElement !== "undefined") {
    checkedAssistanceTypeElement.click();
  }

  var productTypeIdValue = jQuery("#productTypeId").val();
  if (typeof productTypeIdValue !== "undefined") {
    setSelectedFilterData(PRODUCT_TYPE_FILTER_ELEMENT_ID, productTypeIdValue);
    filterMap.set("productTypeId", productTypeIdValue);
    jQuery("#" + PRODUCT_TYPE_FILTER_ELEMENT_ID).val(productTypeIdValue);
  }

  var productCategoryIdValue = jQuery("#productCategoryId").val();
  if (
    typeof productCategoryIdValue !== "undefined" &&
    productCategoryIdValue > 0
  ) {
    setSelectedFilterData(
      PRODUCT_CATEGORY_FILTER_ELEMENT_ID,
      productCategoryIdValue
    );
    filterMap.set("productCategoryId", productCategoryIdValue);
    jQuery("#" + PRODUCT_CATEGORY_FILTER_ELEMENT_ID).val(
      productCategoryIdValue
    );
    changeProductCategoryFromTypeSection(productCategoryIdValue);
  } else {
    if (productTypeIdValue > 0)
      changeProductTypeFromTypeSection(productTypeIdValue);
  }

  var manufacturerIdValue = jQuery("#manufacturerId").val();
  if (typeof manufacturerIdValue !== "undefined" && manufacturerIdValue > 0) {
    setSelectedFilterData(
      PRODUCT_MANUFACTURER_FILTER_ELEMENT_ID,
      manufacturerIdValue
    );
    filterMap.set("manufacturerId", manufacturerIdValue);
  }

  var productAttributeIdValue = jQuery("#productAttributeId").val();
  if (typeof productAttributeIdValue !== "undefined") {
    setSelectedFilterData(
      PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
      productAttributeIdValue
    );
    filterMap.set("productAttributeId", productAttributeIdValue);
    var selectedOption = jQuery(
      "#" +
        PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID +
        ' option[value="' +
        productAttributeIdValue +
        '"]'
    );
    if (selectedOption.length == 1) selectedOption.prop("selected", true);
  }

  var productModelIdValue = jQuery("#productModelId").val();
  if (typeof productModelIdValue !== "undefined") {
    setSelectedFilterData(PRODUCT_MODEL_FILTER_ELEMENT_ID, productModelIdValue);
    filterMap.set("productModelId", productModelIdValue);
    var selectedOption = jQuery(
      "#" +
        PRODUCT_MODEL_FILTER_ELEMENT_ID +
        ' option[value="' +
        productModelIdValue +
        '"]'
    );
    if (selectedOption.length == 1) selectedOption.prop("selected", true);
  }

  if (Number(jQuery("#total_elements").data("total_elements")) > 0)
    jQuery("#add-asset1").removeClass("hidden");

  if (jQuery("#any_asset_selected").data("any_asset_selected")) {
    jQuery("#selectedAssets").removeClass("hidden");
  }

  jQuery("select.modelNumberSearch").select2({
    templateSelection: function (data) {
      if (data.id === "") {
        return messageModelNumbersPlaceholder;
      }
      return data.text;
    },
    tags: "true",
    allowClear: true,
    width: "100%",
  });

  jQuery(".js-rfa-multiple").select2({
    width: "100%",
  });
}

function updateClearAllFiltersButtonVisibility() {
  var searches = jQuery("input.global_filter, select.table-filter").filter(
    function () {
      return !!jQuery.trim(this.value);
    }
  ).length;

  var showClearBtn = searches > 0;

  if (
    showClearBtn ||
    jQuery("#any_filter_selected").data("any_filter_selected")
  ) {
    jQuery("#clear-filters-btn").removeClass("invisible");
  } else {
    jQuery("#clear-filters-btn").addClass("invisible");
  }
}

function filterGlobal() {
  jQuery("#requestForAssistance")
    .DataTable()
    .search(jQuery("#global_filter").val())
    .draw();

  updateClearAllFiltersButtonVisibility();
}

function buildSelect(table) {
  const searchableColumns = {
    1: "#productTypeId-filter",
    2: "#productCategoryId-filter",
    3: "#productSizeId-filter",
    4: "#productQualityId-filter",
    5: "#manufacturerId-filter",
    6: "#productAttribute-filter",
    7: "#productModel-filter",
  };

  table.columns().every(function () {
    var column = table.column(this, {
      search: "applied",
    });
    if (!searchableColumns[column.index()]) return;

    var select = jQuery(searchableColumns[column.index()]);

    select.off("change");
    select.find("option").remove();
    select.append('<option value=""></option>');
    select.on("change", function () {
      var val = jQuery.fn.dataTable.util.escapeRegex(jQuery(this).val());
      updateClearAllFiltersButtonVisibility();
    });

    column
      .data()
      .unique()
      .sort()
      .each(function (d, j) {
        var eId = select.attr("id").split("-")[0] + "_selected";
        var valueSelected = jQuery("#" + eId).data(eId.toLowerCase());
        if (valueSelected === d)
          select.append(
            '<option value="' + d + '" selected>' + d + "</option>"
          );
        else select.append('<option value="' + d + '">' + d + "</option>");
      });

    var currSearch = column.search();
    if (currSearch) {
      select.val(
        currSearch.substring(1, currSearch.length - 1).replaceAll("\\", "")
      );
    }
  });
}

function setTableInputOrder() {
  var expectedTopId;
  window.innerWidth >= 768
    ? (expectedTopId = "#filter_global")
    : (expectedTopId = "#download");
  if (expectedTopId !== topTableInputId) {
    jQuery(expectedTopId).insertBefore(jQuery(topTableInputId));
    topTableInputId = expectedTopId;
  }
}

jQuery(document).ready(function () {
  jQuery("#ldrdark").remove();
  jQuery("#table-filter").removeClass("hidden");
  //jQuery('#table-filter-name').removeClass('hidden');
  jQuery("#filter_global").removeClass("hidden");
  jQuery("#download").removeClass("hidden");
  jQuery("#ldrlight").remove();
  jQuery("#requestForAssistance").removeClass("hidden");
  jQuery("#reviewAssetsTable").removeClass("hidden");
  jQuery("#loadingImgContainer").remove();
  jQuery("#dataTableContainer").removeClass("hidden");
  jQuery("#dataTableContainer2").removeClass("hidden");
  setTableInputOrder();
  var table = jQuery("#requestForAssistance").DataTable(
    {
      //s11

      language: {
        url:
          RELATIVE_CONTEXT + "js/datatables/dt.language-" + SDP_LANG + ".json",
        select: {
          rows: {
            _:
              SDP_LANG == "en" ? "%d rows selected" : "%d lignes sélectionnées",
            1: SDP_LANG == "en" ? "1 row selected" : "1 ligne sélectionnés",
          },
        },
      },

      fixedHeader: true,
      paging: true,
      order: [[2, "desc"]],
      lengthMenu: [15, 25, 50, 100],
      pageLength: jQuery("#page_size").data("page_size"),
      initComplete: function () {
        jQuery("#requestForAssistance_info").appendTo(jQuery("#outside"));
        jQuery("#moreInfoEmptyHeader").text("");
        buildDataTablesFiltering("requestForAssistance");
        buildDataTablesSorting("requestForAssistance");
        jQuery("#requestForAssistance td.control").each(function () {
          jQuery(this).attr("tabindex", "-1");
        });

        var element = document.querySelector(
          "#requestForAssistance td.control"
        );
        if (element) {
          var observer = new MutationObserver(function (mutations) {
            mutations.forEach(function (mutation) {
              if (mutation.type == "attributes") {
                jQuery("#requestForAssistance td.control").each(function () {
                  if (jQuery(this).attr("tabindex") == 0)
                    jQuery(this).attr("tabindex", "-1");
                });
              }
            });
          });

          observer.observe(element, {
            attributes: true,
            attributeFilter: ["tabindex"],
          });
        }
      },
      dom: '<"top">rt<"bottom"il><"clear"p>',
      responsive: {
        details: {
          type: "column",
          target: -1,
        },
      },
      columnDefs: [
        { type: "natural-ci", targets: "_all" },
        {
          className: "control",
          orderable: false,
          targets: -1,
        },
        {
          data: null,
          render: function (data) {
            return `
                    <a aria-expanded="false" role="button"
                    class="toggle-row inline-flex items-center p-1 border border-transparent rounded-full shadow-sm text-white bg-green-600 hover:bg-green-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-600 transition ease-in-out">
                    <svg focusable="false" role="img" xmlns="http://www.w3.org/2000/svg"
                    viewBox="0 0 448 512" class="h-3 w-3 m-0.5 text-white">
                    <path fill="currentColor"
                    d="M416 208H272V64c0-17.67-14.33-32-32-32h-32c-17.67 0-32 14.33-32 32v144H32c-17.67 0-32 14.33-32 32v32c0 17.67 14.33 32 32 32h144v144c0 17.67 14.33 32 32 32h32c17.67 0 32-14.33 32-32V304h144c17.67 0 32-14.33 32-32v-32c0-17.67-14.33-32-32-32z">
                    </path>
                    </svg>
                    </a>
                `;
          },
          targets: -1,
        },
        {
          className: "text-left",
          targets: ["_all"],
        },
        {
          className: "select-checkbox",
          responsivePriority: 1,
          orderable: false,
          targets: 0,
          searchable: false,
          data: "masterListId",
          name: "masterListId",
          render: function (data) {
            return `
                    <input class="tableCheckbox" type="checkbox" value="${data}">
                `;
          },
        },
        {
          responsivePriority: 10001,
          data: "assetType",
          name: "productType",
          targets: 1,
        },

        {
          responsivePriority: 2,
          data: "productCategory",
          name: "category",
          targets: 2,
        },
        {
          responsivePriority: 2,
          data: "productSize",
          name: "size",
          targets: 3,
        },
        {
          responsivePriority: 1,
          data: "productQuality",
          name: "quality",
          targets: 4,
        },
        {
          responsivePriority: 5,
          data: "supplier",
          name: "supplier",
          targets: 5,
        },
        {
          responsivePriority: 5,
          data: "manufacturer",
          name: "manufacturer",
          targets: 6,
        },
        {
          responsivePriority: 2,
          data: "productAttribute",
          name: "attribute",
          targets: 7,
        },
        {
          responsivePriority: 5,
          data: "productModel",
          name: "model",
          targets: 8,
        },
      ],
      select: {
        style: "multi",
        selector: "td input",
      },
      buttons: [
        {
          extend: "excel",
          messageTop: null,
          title: "",
          exportOptions: {
            rows: { search: "none" },
          },
        },
      ],
      createdRow: function (row, data, dataIndex, cells) {
        var N = 86400000;
        var currentDate = new Date();
        var dataDate = new Date(data.shipDate);
        if (Math.round((currentDate - dataDate) / N) <= 30) {
          jQuery(row).addClass("green-highlight");
        }
      },
    },
    dataTableCallback()
  );

  table.on("order.dt", function () {
    table.columns.adjust();
  });

  window.addEventListener("resize", function () {
    setTableInputOrder();
  });

  var shoppingCart = jQuery("#shoppingCart").DataTable(
    {
      //S22

      language: {
        url:
          RELATIVE_CONTEXT + "js/datatables/dt.language-" + SDP_LANG + ".json",
      },

      fixedHeader: true,
      paging: false,
      order: [],
      lengthMenu: [10, 25, 50, 100],
      pageLength: jQuery("#page_size").data("page_size"),
      initComplete: function () {
        jQuery("#shoppingCart_info").appendTo(
          jQuery("#outside_selectedAssets")
        );
        jQuery("#moreInfoShoppingEmptyHeader").text("");
        jQuery("#removeActionHeader").text("");
        jQuery("#shoppingCart td.control").each(function () {
          jQuery(this).attr("tabindex", "-1");
        });

        var element = document.querySelector("#shoppingCart td.control");
        if (element) {
          var observer = new MutationObserver(function (mutations) {
            mutations.forEach(function (mutation) {
              if (mutation.type == "attributes") {
                jQuery("#shoppingCart td.control").each(function () {
                  if (jQuery(this).attr("tabindex") == 0)
                    jQuery(this).attr("tabindex", "-1");
                });
              }
            });
          });

          observer.observe(element, {
            attributes: true,
            attributeFilter: ["tabindex"],
          });
        }
      },
      dom: '<"top">rt<"bottom"il><"clear"p>',
      responsive: {
        details: {
          type: "column",
          target: -2,
        },
      },
      columnDefs: [
        {
          className: "control",
          orderable: false,
          targets: -2,
        },
        {
          data: null,
          render: function (data) {
            return `
                    <a aria-expanded="false" role="button"
                    class="toggle-row inline-flex items-center p-1 border border-transparent rounded-full shadow-sm text-white bg-green-600 hover:bg-green-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-600 transition ease-in-out">
                    <svg focusable="false" role="img" xmlns="http://www.w3.org/2000/svg"
                    viewBox="0 0 448 512" class="h-3 w-3 m-0.5 text-white">
                    <path fill="currentColor"
                    d="M416 208H272V64c0-17.67-14.33-32-32-32h-32c-17.67 0-32 14.33-32 32v144H32c-17.67 0-32 14.33-32 32v32c0 17.67 14.33 32 32 32h144v144c0 17.67 14.33 32 32 32h32c17.67 0 32-14.33 32-32V304h144c17.67 0 32-14.33 32-32v-32c0-17.67-14.33-32-32-32z">
                    </path>
                    </svg>
                    </a>
                `;
          },
          targets: -2,
        },
        {
          orderable: false,
          targets: "_all",
        },
        {
          className: "text-left",
          targets: ["_all"],
        },
        {
          responsivePriority: 1,
          name: "quantity",
          data: "quantity",
          orderable: false,
          targets: 0,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<input id="selectedAssets${meta.row}.quantity" name="selectedAssets[${meta.row}].quantity" class="tableQuantity" type="number" min="1" value="${data}" onchange="updateQuantity(this.value, ${row["masterListId"]});"/>`;
          },
        },
        {
          responsivePriority: 10001,
          data: "assetType",
          name: "productType",
          targets: 1,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<input id="selectedAssets${meta.row}.assetType" 
                  name="selectedAssets[${meta.row}].assetType" 
                  type="hidden" 
                  value="${row["assetType"] ? row["assetType"] : ""}"/>
                  <label>${row["assetType"] ? row["assetType"] : ""}</label>`;
          },
        },

        {
          responsivePriority: 2,
          data: "productCategory",
          name: "category",
          targets: 2,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<input id="selectedAssets${meta.row}.productCategory" 
                  name="selectedAssets[${meta.row}].productCategory" 
                  type="hidden" 
                  value="${
                    row["productCategory"] ? row["productCategory"] : ""
                  }"/>
                  <label>${
                    row["productCategory"] ? row["productCategory"] : ""
                  }</label>`;
          },
        },
        {
          responsivePriority: 2,
          data: "productSize",
          name: "size",
          targets: 3,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<input id="selectedAssets${meta.row}.productSize" 
                  name="selectedAssets[${meta.row}].productSize" 
                  type="hidden" 
                  value="${row["productSize"] ? row["productSize"] : ""}"/>
                  <label>${
                    row["productSize"] ? row["productSize"] : ""
                  }</label>`;
          },
        },
        {
          responsivePriority: 2,
          data: "productQuality",
          name: "quality",
          targets: 4,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<input id="selectedAssets${meta.row}.productQuality" 
                  name="selectedAssets[${meta.row}].productQuality" 
                  type="hidden" 
                  value="${
                    row["productQuality"] ? row["productQuality"] : ""
                  }"/>
                  <label>${
                    row["productQuality"] ? row["productQuality"] : ""
                  }</label>`;
          },
        },
        {
          responsivePriority: 5,
          data: "supplier",
          name: "supplier",
          targets: 5,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<input id="selectedAssets${meta.row}.supplier" 
                  name="selectedAssets[${meta.row}].supplier" 
                  type="hidden" 
                  value="${row["supplier"] ? row["supplier"] : ""}"/>
                  <label>${row["supplier"] ? row["supplier"] : ""}</label>`;
          },
        },
        {
          responsivePriority: 5,
          data: "manufacturer",
          name: "manufacturer",
          targets: 6,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<input id="selectedAssets${meta.row}.manufacturer" 
                  name="selectedAssets[${meta.row}].manufacturer" 
                  type="hidden" 
                  value="${row["manufacturer"] ? row["manufacturer"] : ""}"/>
                  <label>${
                    row["manufacturer"] ? row["manufacturer"] : ""
                  }</label>`;
          },
        },
        {
          responsivePriority: 2,
          data: "productAttribute",
          name: "attribute",
          targets: 7,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<input id="selectedAssets${meta.row}.productAttribute" 
                  name="selectedAssets[${meta.row}].productAttribute" 
                  type="hidden" 
                  value="${
                    row["productAttribute"] ? row["productAttribute"] : ""
                  }"/>
                  <label>${
                    row["productAttribute"] ? row["productAttribute"] : ""
                  }</label>`;
          },
        },
        {
          responsivePriority: 5,
          data: "productModel",
          name: "model",
          targets: 8,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<input id="selectedAssets${meta.row}.productModel" 
                  name="selectedAssets[${meta.row}].productModel" 
                  type="hidden" 
                  value="${row["productModel"] ? row["productModel"] : ""}"/>
                  <label>${
                    row["productModel"] ? row["productModel"] : ""
                  }</label>`;
          },
        },
        {
          responsivePriority: 1,
          data: "masterListId",
          name: "masterListId",
          targets: 10,
          render: function (data, type, row, meta) {
            let id = row["masterListId"];
            if (isNaN(id)) return data;
            return `<button type="button"
                      name="selectedAssetsRemoveButton" 
                      value="${meta.row}" 
                      onclick="javascript:removeSelectedAsset(this.value, ${meta.col});">
                    <i class="fa-regular fa-trash-can fa-lg"></i>
                  </button>
                  <input id="selectedAssets${meta.row}.masterListId" 
                  name="selectedAssets[${meta.row}].masterListId" 
                  type="hidden" 
                  value="${row["masterListId"]}"/>
              `;
          },
        },
      ],
      buttons: [
        {
          extend: "excel",
          messageTop: null,
          title: "",
          exportOptions: {
            rows: { search: "none" },
          },
        },
      ],
      createdRow: function (row, data, dataIndex, cells) {
        var N = 86400000;
        var currentDate = new Date();
        var dataDate = new Date(data.shipDate);
        if (Math.round((currentDate - dataDate) / N) <= 30) {
          jQuery(row).addClass("green-highlight");
        }
      },
    },
    dataTableCallback()
  );

  shoppingCart.on("order.dt", function () {
    shoppingCart.columns.adjust();
  });

  shoppingCart.on("draw", function () {
    jQuery("#shoppingCart td.control .toggle-row").each(function (i) {
      var tr = jQuery(this).closest("tr");
      var label = `${messageButtonExpandrow} ${messageButtonRow} ${tr[0].rowIndex}.`;
      jQuery(this).attr("aria-label", label);
      jQuery(this).attr("tabindex", "0");
    });
  });

  window.addEventListener("resize", function () {
    setTableInputOrder();
  });
  jQuery("#shoppingCart tbody").on("click", "td.control", function () {
    rowExpandOrCollapse(jQuery(this), shoppingCart);
  });

  jQuery(".stop-shipment").on("click", function (e) {
    e.stopPropagation();

    var tr = jQuery(this).closest("tr");
    var row = table.row(tr);

    var data = row.data();
    var type = data[2]; // the "Type" table column has index 2
    var category = data[3]; // the "Category" table column has index 3
    var model = data[8]; // the "Model" table column has index 8

    var subject = "Stop Shipment Request";
    var body = "Hi There \n";
    body += "I would like to submit a stop shipment on:\n\n";
    body += type + ", " + category + ", " + model + "\n\n";
    body += "Thank you,\n\n";
    body += "Person";

    subject = encodeURIComponent(subject);
    body = encodeURIComponent(body);

    location.href =
      "mailto:vlado@test.com?subject=" + subject + "&body=" + body;
  });
  const checkbox = document.getElementById("tableHeaderCheckbox");

  checkbox.addEventListener("change", (event) => {
    var checkboxes = jQuery(".tableCheckbox");
    if (event.currentTarget.checked) {
      checkboxes.each(function () {
        if (!jQuery(this).is(":checked")) {
          jQuery(this).click();
        }
      });
    } else {
      checkboxes.each(function () {
        if (jQuery(this).is(":checked")) {
          jQuery(this).click();
        }
        //jQuery(this).attr("checked", false);
      });
    }
  });
});

function download(e) {
  var table = jQuery("#requestForAssistance").DataTable();
  table.button(0).trigger();
  return false;
}

function updateQuantity(quantity, masterListId) {
  var dataTable = jQuery("#shoppingCart").DataTable();

  for (var i = 0; i < dataTable.rows().count(); i++) {
    var rowData = dataTable.rows(i).data()[0];

    if (rowData["masterListId"] === masterListId) {
      rowData["quantity"] = parseInt(quantity);
      dataTable.rows(i).data(rowData).draw();
      return;
    }
  }
}

function removeSelectedAsset(row, col) {
  var dataTable = jQuery("#shoppingCart").DataTable();
  var selectedRow = dataTable.row(":eq(" + row + ")");
  selectedRow.remove().draw(false);
  var index = 0;
  jQuery("button[name='selectedAssetsRemoveButton']").each(function () {
    var currentIndex = jQuery(this).val();
    jQuery(this).val(index);
    updateSelectedAssets(currentIndex, index);
    index++;
  });
}

function updateSelectedAssets(i, r) {
  jQuery("input[id^=selectedAssets" + i + "]").each(function () {
    var postfix = jQuery(this).attr("id").split(".")[1];
    jQuery(this).attr("id", "selectedAssets" + r + "." + postfix);
    jQuery(this).attr("name", "selectedAssets[" + r + "]." + postfix);
  });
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

function updateAnyFilterSelectedFlag() {
  // Check if any value in the filterMap, then update the span 'any_filter_selected'
  var anyFiltersSelected = Array.from(filterMap.values()).some(
    (value) => value !== ""
  );
  $("#any_filter_selected").attr(
    "data-any_filter_selected",
    anyFiltersSelected.toString()
  );
}

function toggleDataTableSearchResult(hidden) {
  updateAnyFilterSelectedFlag();
  var anyFilterSelected =
    jQuery("#any_filter_selected").attr("data-any_filter_selected") === "true";
  var searchResultElement = jQuery("#" + DATA_TABLE_SEARCH_RESULT_ELEMENT_ID);
  if (hidden && !anyFilterSelected) {
    searchResultElement.removeClass("hidden");
    searchResultElement.addClass("hidden");
  } else {
    searchResultElement.removeClass("hidden");
  }
}

function changeProductType(value) {
  jQuery("#productTypeId").val(value);
  if (jQuery("#pg3Type")[0].checked) {
    changeProductTypeFromTypeSection(value);
  } else if (jQuery("#pg3Manufacturer")[0].checked) {
    changeProductTypeFromManufacturerSection(value);
  }
}

function changeProductTypeFromTypeSection(value) {
  setSelectedFilterData(PRODUCT_TYPE_FILTER_ELEMENT_ID, value);
  filterMap.set(getFilterPrefix(PRODUCT_TYPE_FILTER_ELEMENT_ID), value);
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
  filterMap.set(getFilterPrefix(PRODUCT_TYPE_FILTER_ELEMENT_ID), value);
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
  jQuery("#productCategoryId").val(value);
  if (jQuery("#pg3Type")[0].checked) {
    changeProductCategoryFromTypeSection(value);
  } else if (jQuery("#pg3Manufacturer")[0].checked) {
    changeProductCategoryFromManufacturerSection(value);
  }
}

function changeProductCategoryFromTypeSection(value) {
  setSelectedFilterData(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, value);
  filterMap.set(getFilterPrefix(PRODUCT_CATEGORY_FILTER_ELEMENT_ID), value);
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
  filterMap.set(getFilterPrefix(PRODUCT_CATEGORY_FILTER_ELEMENT_ID), value);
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

function changeManufacturerSelect2Dropdown(opt) {
  var options = jQuery(opt).val();
  resetCheckboxes(PRODUCT_MANUFACTURER_CHECKBOX_GROUP_ID, options);
  jQuery("#" + PRODUCT_MANUFACTURER_CHECKBOX_ELEMENT_ID).val(options);
}

function changeManufacturerDropdown(value) {
  setSelectedFilterData(PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID, value);
  filterMap.set(
    getFilterPrefix(PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID),
    value
  );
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
  jQuery("#" + getFilterPrefix(PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID)).val(value);
  setSelectedFilterData(PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID, value);
  filterMap.set(getFilterPrefix(PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID), value);
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
  toggleDataTableSearchResult(value.length == 0);
}

function changeModel(value) {
  jQuery("#" + getFilterPrefix(PRODUCT_MODEL_FILTER_ELEMENT_ID)).val(value);
  setSelectedFilterData(PRODUCT_MODEL_FILTER_ELEMENT_ID, value);
  filterMap.set(getFilterPrefix(PRODUCT_MODEL_FILTER_ELEMENT_ID), value);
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
  var size_checked = jQuery("#" + PRODUCT_SIZE_CHECKBOX_ELEMENT_ID).val();
  var manufacturer_checked = jQuery(
    "#" + PRODUCT_MANUFACTURER_CHECKBOX_ELEMENT_ID
  ).val();
  var quality_checked = jQuery("#" + PRODUCT_QUALITY_CHECKBOX_ELEMENT_ID).val();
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

  if (typeof size_checked !== "undefined" && size_checked.length > 0)
    url = url + "/productSizeId/" + size_checked;

  if (typeof quality_checked !== "undefined" && quality_checked.length > 0)
    url = url + "/productQualityId/" + quality_checked;

  if (
    typeof manufacturer_checked !== "undefined" &&
    manufacturer_checked.length > 0
  )
    url = url + "/manufacturerId/" + manufacturer_checked;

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
  var ddlIdValue = jQuery("#" + getFilterPrefix(eId)).val();
  doAjax(params)
    .then(function (json) {
      var firstOption = jQuery("#" + eId + " option:first").text();
      var select = jQuery("#" + eId);
      select.off("change");
      select.find("option").remove();
      select.append('<option value="">' + firstOption + "</option>");
      for (var id in json) {
        if (ddlIdValue === id)
          select.append(
            '<option selected value="' + id + '">' + json[id] + "</option>"
          );
        else
          select.append('<option value="' + id + '">' + json[id] + "</option>");
      }
      jQuery.isEmptyObject(json)
        ? disableDropDownList(eId, true)
        : disableDropDownList(eId, false);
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
  refreshElementsWithValue(
    PRODUCT_TYPE_FILTER_ELEMENT_ID,
    url,
    jQuery("#productTypeId").val()
  );
}

function populateProductCatetories(value) {
  var url = generateRequestorBaseURL(baseURL);
  url = url.substring(0, url.lastIndexOf("/"));
  if (value.length == 0) url = url + "/productCategories";
  else url = url + "/productTypes/" + value + "/productCategories";
  refreshElementsWithValue(
    PRODUCT_CATEGORY_FILTER_ELEMENT_ID,
    url,
    jQuery("#productCategoryId").val()
  );
}

function refreshElementsWithValue(eId, ajaxURL, value) {
  var params = jQuery.extend({}, doAjax_params_default);
  if (ajaxPOST) {
    params["requestType"] = "POST";
  }
  params["url"] = ajaxURL;
  params["async"] = false;

  doAjax(params)
    .then(function (json) {
      refreshElementsWithSelectedValue(eId, json, value);
    })
    .catch(function (err) {
      console.log(err);
    });
}

function refreshElementsWithSelectedValue(id, options, value) {
  var firstOption = jQuery("#" + id + " option:first").text();
  var select = jQuery("#" + id);
  select.off("change");
  select.find("option").remove();
  select.append('<option value="">' + firstOption + "</option>");
  for (var val in options) {
    if (val === value)
      select.append(
        '<option value="' + val + '" selected>' + options[val] + "</option>"
      );
    else
      select.append(
        '<option value="' + val + '">' + options[val] + "</option>"
      );
  }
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
  commonSeparatedValues(PRODUCT_SIZE_CHECKBOX_ELEMENT_ID, value);
  populateDropDownList(
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    "productAttributes"
  );
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
  resetFilters([
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    PRODUCT_MODEL_FILTER_ELEMENT_ID,
  ]);
}

function pg3QualityChange(value) {
  if (jQuery("#pg3Type")[0].checked) {
    populateManufacturer(value, "quality");
  }
  commonSeparatedValues("productQualityId", value);
  populateDropDownList(
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    "productAttributes"
  );
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
  resetFilters([
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    PRODUCT_MODEL_FILTER_ELEMENT_ID,
  ]);
}

function pg3ManufacturerChange(value) {
  commonSeparatedValues(PRODUCT_MANUFACTURER_CHECKBOX_ELEMENT_ID, value);
  populateDropDownList(
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    "productAttributes"
  );
  populateDropDownList(PRODUCT_MODEL_FILTER_ELEMENT_ID, "productModels");
  resetFilters([
    PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
    PRODUCT_MODEL_FILTER_ELEMENT_ID,
  ]);
}

function commonSeparatedValues(eId, value) {
  var currentIdValue = jQuery("#" + eId).val();
  if (typeof currentIdValue !== "undefined") {
    if (currentIdValue.length > 0) {
      var currentIdValues = currentIdValue.split(",");
      if (currentIdValues.includes(value)) {
        const index = currentIdValues.indexOf(value);
        if (index > -1) {
          // only splice array when item is found
          currentIdValues.splice(index, 1); // 2nd parameter means remove one item only
        }
        currentIdValue = currentIdValues.toString();
      } else {
        currentIdValue = currentIdValue + "," + value;
      }
    } else currentIdValue = value;
    jQuery("#" + eId).val(currentIdValue);
  }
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
  refreshSelect2Options(PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID, url);
  refreshElementsSQM("pg3Manufacturers", "pg3Manufacturer", url);
}

function modelNumberSelect2Options() {
  var modelNumber_selected = jQuery(
    "#" + PRODUCT_MODEL_FILTER_ELEMENT_ID + " option:selected"
  ).text();
  var modelNumbers = [];
  var mSelect = jQuery("select.modelNumberSearch");
  if (
    typeof modelNumber_selected !== "undefined" &&
    modelNumber_selected.length > 0
  ) {
    modelNumbers = modelNumber_selected.split(",");
  }
  mSelect.select2("destroy");
  mSelect.val(modelNumbers).select2();
}

function manufacturerSelect2Options() {
  var manufacturer_checked = jQuery(
    "#" + PRODUCT_MANUFACTURER_CHECKBOX_ELEMENT_ID
  ).val();
  var manufacturers = [];
  var mSelect = jQuery(
    "#" + PRODUCT_MANUFACTURERDROPDOWN_FILTER_ELEMENT_ID
  ).select2({
    closeOnSelect: true,
    placeholder: "",
  });
  if (
    typeof manufacturer_checked !== "undefined" &&
    manufacturer_checked.length > 0
  ) {
    manufacturers = manufacturer_checked.split(",");
  }
  mSelect.select2("destroy");
  mSelect.val(manufacturers).select2();
}

function refreshSelect2Options(eId, ajaxURL) {
  var mSelect = jQuery("#" + eId);
  mSelect.empty();
  var params = jQuery.extend({}, doAjax_params_default);
  if (ajaxPOST) {
    params["requestType"] = "POST";
  }
  params["url"] = ajaxURL;
  params["async"] = true;

  doAjax(params)
    .then(function (json) {
      for (var selectionId in json) {
        var option = new Option(json[selectionId], selectionId, false, false);
        mSelect.append(option);
      }
    })
    .catch(function (err) {
      console.log(err);
    });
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

  var cbDivFragment = "";
  var idValue = 0;
  if (id === "pg3Sizes") idValue = jQuery("#productSizeId").val();
  if (id === "pg3Qualities") idValue = jQuery("#productQualityId").val();
  if (id === "pg3Manufacturers") idValue = jQuery("#manufacturerId").val();
  idValues = idValue.split(",");
  var chkString = "";
  for (var selectionId in options) {
    if (typeof idValue !== "undefined" && idValues.includes(selectionId)) {
      chkString = "checked";
    }
    cbDivFragment =
      '<div class="table-filter"><label><input type="checkbox" ' +
      chkString +
      ' onchange="' +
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
      "</label></div>";
    select.append(cbDivFragment);
    chkString = "";
  }
}

function refreshRequestForAssistanceTable(refererCode, searchBy) {
  if ("MODEL_NUMBER" === refererCode && typeof filterMap !== "undefined") {
    hidden = !checkFilters([
      PRODUCT_TYPE_FILTER_ELEMENT_ID,
      PRODUCT_CATEGORY_FILTER_ELEMENT_ID,
      PRODUCT_ATTRIBUTE_FILTER_ELEMENT_ID,
      PRODUCT_MODEL_FILTER_ELEMENT_ID,
      PRODUCT_SIZE_FILTER_ELEMENT_ID,
      PRODUCT_QUALITY_FILTER_ELEMENT_ID,
      PRODUCT_MANUFACTURER_FILTER_ELEMENT_ID,
    ]);
    if (!hidden)
      refreshRows(
        "requestForAssistance",
        generateRequestorBaseURL(baseURL) + "/dashboard"
      );
    else toggleDataTableSearchResult(true);
  }
  if ("GENERAL" === refererCode || "MANUFACTURER" === refererCode) {
    hidden = !(
      typeof searchBy !== "undefined" &&
      searchBy != null &&
      searchBy.length > 0
    );
    if (!hidden) {
      var params = jQuery.extend({}, doAjax_params_default);
      var searchByURL = generateRequestorBaseURL(baseURL) + "/dashboard?";
      params["url"] = prepareBaseURI(
        searchByURL + "searchBy=" + encodeURIComponent(searchBy) + "&",
        pageNo,
        pageSize,
        sortBy
      );
      doAjax(params).then(function (json) {
        console.log(json);
        var table = jQuery("#requestForAssistance").DataTable();
        table.clear();
        drawHighcharts = true;
        table.rows.add(json.data).draw();
      });
    }
  }
}

function changeRequestFormRadio(radio) {
  var refererCode = jQuery("#assistanceTypeCode").val();
  jQuery("#assistanceTypeCode").val(radio.value);
  var hidden = true;
  document.getElementById("requestProductTypeFilter").style.display = "block";
  document.getElementById("modelNumber").style.display = "none";
  if (radio.id === "pg3Type") {
    jQuery("#supplierTableFilterDropdown").attr("hidden", true);
    jQuery("#supplierTableFilter").attr("hidden", false);
    if (jQuery("#productTypeId").val().length == 0)
      disableDropDownList(PRODUCT_CATEGORY_FILTER_ELEMENT_ID, true);

    disableDropDownList(PRODUCT_TYPE_FILTER_ELEMENT_ID, false);
    resetModelNumberDDL(PRODUCT_MODEL_FILTER_ELEMENT_ID);
    refreshRequestForAssistanceTable(refererCode);
  } else if (radio.id === "pg3Manufacturer") {
    jQuery("#supplierTableFilterDropdown").attr("hidden", false);
    manufacturerSelect2Options();
    jQuery("#supplierTableFilter").attr("hidden", true);
    refreshRequestForAssistanceTable(refererCode);
  } else {
    document.getElementById("modelNumber").style.display = "block";
    document.getElementById("requestProductTypeFilter").style.display = "none";
    modelNumberSelect2Options();
    refreshRequestForAssistanceTable(
      refererCode,
      jQuery("#modelNumberSearch").val()
    );
  }
}

function resetModelNumberDDL(selId) {
  var modelNumber = jQuery("#" + PRODUCT_MODELDROPDOWN_FILTER_ELEMENT_ID).val();
  resetSelects(selId, [modelNumber]);
}

function searchByModelNumber() {
  var value = jQuery("#modelNumberSearch").val();
  if ("" === value) return;
  refreshRequestForAssistanceTable("GENERAL", value);
  toggleDataTableSearchResult(false);
}

function cancelSearchByModelNumber() {
  jQuery("#global_filter").val("");
  jQuery("select.modelNumberSearch").val("").trigger("change");
  toggleDataTableSearchResult(true);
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
    for (var j = 0; j < shoppingCart.rows().count(); j++) {
      var cartRowData = shoppingCart.rows(j).data()[0];
      var masterListId = jQuery("<div />", {
        html: cartRowData["masterListId"],
      })
        .find("input")
        .attr("value");
      if (typeof masterListId === "undefined")
        masterListId = cartRowData["masterListId"];
      if (rowData["masterListId"] === masterListId) {
        assetExists = true;
        var quantity = jQuery("<div />", { html: cartRowData["quantity"] })
          .find("input")
          .attr("value");
        if (typeof quantity === "undefined") {
          quantity = cartRowData["quantity"];
          rowData["quantity"] = parseInt(quantity) + 1;
          shoppingCart.rows(j).data(rowData);
        }
        //break;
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
