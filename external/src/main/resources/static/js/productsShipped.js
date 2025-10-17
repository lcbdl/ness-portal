function updateClearAllFiltersButtonVisibility() {
  var searches = jQuery(
    "input.global_filter, select.table-filter, input.table-filter, select.date-filter"
  ).filter(function () {
    return !!jQuery.trim(this.value) && this.value !== "custom";
  }).length;

  // we should show the 'Clear all filters' button if
  // any of the fields are filled or if any dropdown filter is selected
  var showClearBtn = searches > 0;

  //if (jQuery("#any_filter_selected").data("any_filter_selected")) {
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
  jQuery("#productShipped")
    .DataTable()
    .search(jQuery("#global_filter").val())
    .draw();

  updateClearAllFiltersButtonVisibility();
}

function buildSelect(table) {
  const searchableColumns = {
    // Define which column is associated with which select dropdown
    2: "#productType-filter",
    3: "#category-filter",
    6: "#supplier-filter",
    4: "#size-filter",
    5: "#quality-filter",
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
      /*
            column
              .search(val ? '^' + val + '$' : '', true, false)
              .draw();
          }*/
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

    // The rebuild will clear the exisiting select, so it needs to be repopulated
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
  jQuery("#productShipped").removeClass("hidden");
  jQuery("#loadingImgContainer").remove();
  jQuery("#dataTableContainer").removeClass("hidden");
  jQuery("#dateRange").val("");
  setTableInputOrder();
  // Custom sort for 'size' column: blanks go last
  jQuery.fn.dataTable.ext.type.order["size-dynamic-asc"] = function (a, b) {
    // normalize inline: map null/undefined/&nbsp;/spaces to empty string, uppercase for stable compare
    var A =
      a == null
        ? ""
        : String(a)
            .replace(/&nbsp;/gi, " ")
            .trim()
            .toUpperCase();
    var B =
      b == null
        ? ""
        : String(b)
            .replace(/&nbsp;/gi, " ")
            .trim()
            .toUpperCase();

    var aBlank = A === "";
    var bBlank = B === "";
    if (aBlank && bBlank) return 0;
    if (aBlank) return 1; // push 'a' after 'b'
    if (bBlank) return -1; // push 'b' after 'a'

    return A < B ? -1 : A > B ? 1 : 0;
  };

  jQuery.fn.dataTable.ext.type.order["size-dynamic-desc"] = function (a, b) {
    var A =
      a == null
        ? ""
        : String(a)
            .replace(/&nbsp;/gi, " ")
            .trim()
            .toUpperCase();
    var B =
      b == null
        ? ""
        : String(b)
            .replace(/&nbsp;/gi, " ")
            .trim()
            .toUpperCase();

    var aBlank = A === "";
    var bBlank = B === "";
    if (aBlank && bBlank) return 0;
    if (aBlank) return 1; // still push blanks to the end
    if (bBlank) return -1;

    // reverse comparison for DESC
    return A < B ? 1 : A > B ? -1 : 0;
  };
  var table = jQuery("#productShipped").DataTable(
    {
      language: {
        url: "js/datatables/dt.language-" + SDP_LANG + ".json",
      },

      fixedHeader: true,
      order: [[14, "desc"]],
      lengthMenu: [10, 25, 50, 100],
      pageLength: jQuery("#page_size").data("page_size"),
      initComplete: function () {
        jQuery("#productShipped_info").appendTo(jQuery("#outside"));
        //buildSelect(this.api());
        buildDataTablesFiltering("productShipped");
        buildDataTablesSorting("productShipped");
        buildDataTablesPaginate("productShipped");
        //initialize tabindex of control column
        jQuery("#productShipped td.control").each(function () {
          jQuery(this).attr("tabindex", "-1");
        });

        /*var element = document.querySelector("#productShipped td.control");
			if (element) {
        var observer = new MutationObserver(function(mutations) {
            mutations.forEach(function(mutation) {
              if (mutation.type == "attributes") {
                jQuery("#productShipped td.control").each(function () {
                  jQuery(this).attr('tabindex', '-1');
                });
              }
            });
        });

        observer.observe(element, {
            attributes: true, //configure it to listen to attribute changes
          attributeFilter: [ "tabindex" ]
        });
		  }*/
      },
      dom: '<"top">rt<"bottom"il><"clear"p>', // Update how Datatables is rendered in the DOM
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
            return expandIcon("productShipped");
            /*return `
                    <a aria-expanded="false" role="button"
                    class="toggle-row inline-flex items-center p-1 border border-transparent rounded-full shadow-sm text-white bg-green-600 hover:bg-green-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-600 transition ease-in-out">
                    <svg focusable="false" role="img" xmlns="http://www.w3.org/2000/svg"
                    viewBox="0 0 448 512" class="h-3 w-3 m-0.5 text-white">
                    <title></title>
                    <path fill="currentColor"
                    d="M416 208H272V64c0-17.67-14.33-32-32-32h-32c-17.67 0-32 14.33-32 32v144H32c-17.67 0-32 14.33-32 32v32c0 17.67 14.33 32 32 32h144v144c0 17.67 14.33 32 32 32h32c17.67 0 32-14.33 32-32V304h144c17.67 0 32-14.33 32-32v-32c0-17.67-14.33-32-32-32z">
                    </path>
                    </svg>
                    </a>
                `*/
          },
          targets: -1,
        },
        {
          className: "text-left",
          targets: ["_all"],
        },
        /*{
            render: function(data, type) {
              if (type == 'display') return data;
              return parseInt(data.replace(/,/g, '').replace(/&nbsp;/g, ''));
            },
            targets: [15,16]
            },*/
        {
          responsivePriority: 10001,
          data: "fptName",
          name: "fptName",
          targets: 0,
        },

        {
          responsivePriority: 2,
          data: "source",
          name: "source",
          targets: 1,
        },
        {
          responsivePriority: 2,
          data: "productDTO.productType",
          name: "productType",
          targets: 2,
        },
        {
          responsivePriority: 1,
          data: "productDTO.productCategory",
          name: "category",
          targets: 3,
        },
        {
          responsivePriority: 5,
          data: "productDTO.size",
          name: "size",
          targets: 4,
          type: "size-dynamic",
        },
        {
          responsivePriority: 5,
          data: "productDTO.quality",
          name: "quality",
          targets: 5,
        },
        {
          responsivePriority: 2,
          data: "supplier",
          name: "supplier",
          targets: 6,
        },
        {
          responsivePriority: 5,
          data: "productDTO.manufacturer",
          targets: 7,
        },
        {
          responsivePriority: 6,
          data: "productDTO.modelNumber",
          targets: 8,
        },
        {
          responsivePriority: 7,
          data: "sku",
          targets: 9,
        },
        {
          responsivePriority: 8,
          data: "lot",
          targets: 10,
        },
        {
          responsivePriority: 9,
          data: "expiryDate",
          targets: 11,
        },
        {
          responsivePriority: 10,
          data: "carrier",
          targets: 12,
        },
        {
          responsivePriority: 10,
          data: "trackingIdentifier",
          targets: 13,
        },
        {
          responsivePriority: 2,
          data: "shipDate",
          name: "shippedDate",
          targets: 14,
        },
        {
          responsivePriority: 2,
          data: "shipUnits",
          name: "shippedUnits",
          targets: 15,
        },
        {
          responsivePriority: 2,
          data: "unitsPerPackage",
          name: "unitsPerPackage",
          targets: 16,
        },
      ],

      buttons: [
        {
          extend: "excel",
          messageTop: null,
          title: "",
          filename: function () {
            return getExportFileName();
          },
          exportOptions: {
            rows: { search: "none" },
            columns: [":not(#moreInfoEmptyHeader)"],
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

  table.on("draw", function () {
    //buildSelect(table);

    //Set aria attributes on the th element
    jQuery("#productShipped th").each(function (i) {
      var th = jQuery(this).closest("th");
      var label = jQuery(th).attr("id");
      jQuery(this).attr("aria-labelledby", label);
      jQuery(this).removeAttr("aria-label");
      jQuery(this).attr("tabindex", "0");
    });

    // Set aria attributes on the td.control element
    // which is responsible for expanding/collapsing the row details
    jQuery("#productShipped td.control .toggle-row").each(function (i) {
      var tr = jQuery(this).closest("tr");
      var label = `${messageButtonExpandrow} ${messageButtonRow} ${tr[0].rowIndex}.`;
      jQuery(this).attr("aria-label", label);
      jQuery(this).attr("tabindex", "0");
    });

    //initialize all cells to have tabindex 0
    jQuery("#productShipped td.text-left").each(function () {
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
      //jQuery(this).attr('tabindex', '0');
    });
  });

  // Handle window resize
  window.addEventListener("resize", function () {
    setTableInputOrder();
  });
  /*
      // Handle escape key
      document.onkeydown = function (evt) {
        evt = evt || window.event;
        var isEscape = false;
        if ("key" in evt) {
          isEscape = (evt.key === "Escape" || evt.key === "Esc");
        } else {
          isEscape = (evt.keyCode === 27);
        }

        // If the ESC button is pressed, hide all the flyout menus.
        if (isEscape) {
          jQuery('.flyout').addClass('hidden');
          jQuery('.flyout-btn').blur();
          jQuery('.flyout-btn').attr('aria-expanded','false');
        }
      };*/

  jQuery("#productShipped tbody").on("click", "td.control", function () {
    rowExpandOrCollapse(jQuery(this), table);
  });

  // Handle click on the "Stop Shipment" button
  jQuery(".stop-shipment").on("click", function (e) {
    // this is important to prevent the details row from expanding
    // when the button is clicked
    e.stopPropagation();

    var tr = jQuery(this).closest("tr");
    var row = table.row(tr);

    // this "data" variable will now contain all the data from the
    // table row in which the button is located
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

    // encode subject and body for passing it as a part of the url
    subject = encodeURIComponent(subject);
    body = encodeURIComponent(body);

    // launch the email client
    location.href =
      "mailto:vlado@test.com?subject=" + subject + "&body=" + body;
  });

  //set aria
  setProductsShippedAria();

  /*jQuery('input.global_filter').on('keyup click', function () {
        filterGlobal();
      });*/

  /*jQuery('#clear-filters-btn').click(function () {
        jQuery('.table-filter').val('');
        jQuery('input.global_filter').val('');
        table.columns().search('').draw();
        filterGlobal();
        updateClearAllFiltersButtonVisibility();
      });*/
});

function download(e) {
  var table = jQuery("#productShipped").DataTable();
  table.button(0).trigger();
  return false;
}

function setProductsShippedAria() {
  //Aria Described By
  /*jQuery("#productType-filter").attr('aria-describedby','table-filter-title');
      jQuery("#category-filter").attr('aria-describedby','table-filter-title');
      jQuery("#size-filter").attr('aria-describedby','table-filter-title');
      jQuery("#quality-filter").attr('aria-describedby','table-filter-title');
      jQuery("#supplier-filter").attr('aria-describedby','table-filter-title');
      jQuery("#dateRange").attr('aria-describedby','table-filter-title');*/
  const desc =
    SDP_LANG === "en"
      ? "Clear all filters to show all product records"
      : "Effacez tous les filtres pour afficher tous les produits enregistrés";
  jQuery("#clear-filters-btn").attr("aria-description", desc);
  jQuery("#global_filter").attr("aria-describedby", "productShipped_info");
}
