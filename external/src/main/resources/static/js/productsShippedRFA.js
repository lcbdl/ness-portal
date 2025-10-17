//This is a modified copy of productsShipped.js used for RFA

    function updateClearAllFiltersButtonVisibility() {
      var searches = jQuery('input.global_filter, select.table-filter').filter(function () {
        return !!jQuery.trim(this.value);
      }).length;

      // we should show the 'Clear all filters' button if
      // any of the fields are filled or if any dropdown filter is selected
      var showClearBtn = searches > 0;

      //if (jQuery("#any_filter_selected").data("any_filter_selected")) {
      if (showClearBtn || jQuery("#any_filter_selected").data("any_filter_selected")) {
        jQuery('#clear-filters-btn').removeClass('invisible')
      } else {
        jQuery('#clear-filters-btn').addClass('invisible')
      }
    }

    function filterGlobal() {
      jQuery('#requestForAssistance').DataTable().search(
        jQuery('#global_filter').val()
      ).draw();

      updateClearAllFiltersButtonVisibility();
    }

    function buildSelect(table) {
      const searchableColumns = { // Define which column is associated with which select dropdown
        1: '#productTypeId-filter',
        2: '#productCategoryId-filter',
        3: '#productSizeId-filter',
        4: '#productQualityId-filter',
        5: '#manufacturerId-filter',
        6: '#productAttribute-filter',
        7: '#productModel-filter'
      };

      table.columns().every(function () {
        var column = table.column(this, {
          search: 'applied'
        });
        if (!searchableColumns[column.index()]) return;

        var select = jQuery(searchableColumns[column.index()]);

        select.off('change');
        select.find('option').remove()
        select.append('<option value=""></option>');
        select.on('change', function () {
          var val = jQuery.fn.dataTable.util.escapeRegex(jQuery(this).val());
          /*
            column
              .search(val ? '^' + val + '$' : '', true, false)
              .draw();
          }*/
          updateClearAllFiltersButtonVisibility();
        });

        column.data().unique().sort().each(function (d, j) {
          var eId = select.attr("id").split("-")[0]+"_selected";
          var valueSelected = jQuery("#"+eId).data(eId.toLowerCase());
          if(valueSelected===d)
            select.append('<option value="' + d + '" selected>' + d + '</option>');
          else
            select.append('<option value="' + d + '">' + d + '</option>');
        });

        // The rebuild will clear the exisiting select, so it needs to be repopulated
        var currSearch = column.search();
        if (currSearch) {
          select.val(currSearch.substring(1, currSearch.length - 1).replaceAll("\\", ""));
        }
      });
    }

    function setTableInputOrder() {
      var expectedTopId;
      window.innerWidth >= 768 ? expectedTopId = '#filter_global' : expectedTopId = '#download';
      if (expectedTopId !== topTableInputId) {
        jQuery(expectedTopId).insertBefore(jQuery(topTableInputId));
        topTableInputId = expectedTopId;
      }
    }

    jQuery(document).ready(function () {
           	jQuery('#ldrdark').remove();
       		jQuery('#table-filter').removeClass('hidden');
    		//jQuery('#table-filter-name').removeClass('hidden');
       		jQuery('#filter_global').removeClass('hidden');
    		jQuery('#download').removeClass('hidden');
       		jQuery('#ldrlight').remove();
    		jQuery('#requestForAssistance').removeClass('hidden');
    		jQuery('#reviewAssetsTable').removeClass('hidden');
      jQuery('#loadingImgContainer').remove();
   	  jQuery('#dataTableContainer').removeClass('hidden');
   	  jQuery('#dataTableContainer2').removeClass('hidden');
      setTableInputOrder();
      var table = jQuery('#requestForAssistance').DataTable({

       "language": {
          "url": "js/datatables/dt.language-" + SDP_LANG + ".json"
        },


        fixedHeader: true,
        paging: true,
        "order": [[2, "desc"]],
        lengthMenu: [15, 25, 50, 100],
        pageLength: jQuery('#page_size').data("page_size"),
        initComplete: function () {
          jQuery('#requestForAssistance_info').appendTo(jQuery('#outside'))
          //buildSelect(this.api());
          buildDataTablesFiltering("requestForAssistance");
          buildDataTablesSorting("requestForAssistance");
          //buildDataTablesPaginate("requestForAssistance");
			//initialize tabindex of control column
			jQuery("#requestForAssistance td.control").each(function () {
				jQuery(this).attr('tabindex', '-1');
			});


		var element = document.querySelector("#requestForAssistance td.control");
		if(element) {
			var observer = new MutationObserver(function(mutations) {
  				mutations.forEach(function(mutation) {
    				if (mutation.type == "attributes") {
						jQuery("#requestForAssistance td.control").each(function () {
							if(jQuery(this).attr('tabindex')	== 0)
								jQuery(this).attr('tabindex', '-1');
						});
    				}
  				});
			});

			observer.observe(element, {
  				attributes: true, //configure it to listen to attribute changes
				attributeFilter: [ "tabindex" ]
			});
		}},
        "dom": '<"top">rt<"bottom"il><"clear"p>', // Update how Datatables is rendered in the DOM
        responsive: {
          details: {
            type: 'column',
            target: -1
          }
        },
        columnDefs: [{
            className: 'control',
            orderable: false,
            targets: -1
          },
          {
            "data": null,
            "render": function (data) {
            //can't be button because then it expands and then collapses immediately when enter is pressed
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
                `
            },
            "targets": -1
          },
          {
            className: 'text-left',
            targets: ["_all"]
          },
          /*{
            render: function(data, type) {
              if (type == 'display') return data;
              return parseInt(data.replace(/,/g, '').replace(/&nbsp;/g, ''));
            },
            targets: [15,16]
            },*/
          {
            className: 'select-checkbox',
            responsivePriority: 1,
            orderable: false,
            targets: 0,
            searchable: false,
            defaultContent: "",
            "render": function (data) {
              return `
                    <input class="tableCheckbox" type="checkbox">
                `
              }
          },
          {
                  responsivePriority: 10001,
                  data: "assetType",
                  name: "productType",
                  targets: 1
                },

                {
                  responsivePriority: 2,
                  data: "productCategory",
                  name: "category",
                  targets: 2
                },
                {
                  responsivePriority: 2,
                  data: "productSize",
                  name: "size",
                  targets: 3
                },
                {
                  responsivePriority: 1,
                  data: "productQuality",
                  name: "quality",
                  targets: 4
                },
                {
                  responsivePriority: 5,
                  data: "supplier",
                  name: "supplier",
                  targets: 5
                },
                {
                  responsivePriority: 5,
                  data: "manufacturer",
                  name: "manufacturer",
                  targets: 6
                },
                {
                  responsivePriority: 2,
                  data: "productAttribute",
                  name: "attribute",
                  targets: 7
                },
                {
                  responsivePriority: 5,
                  data: "productModel",
                  name: "model",
                  targets: 8
                }
        ],
        select:{
          style:'multi',
          selector:'td input'
        },
        buttons: [{
          extend: 'excel',
          messageTop:null,
          title: '',
          exportOptions: {
            rows: {search: 'none'}
          }
        }],
        createdRow: function (row, data, dataIndex, cells) {
          var N = 86400000;
          var currentDate = new Date();
          var dataDate = new Date(data.shipDate);
          if (Math.round((currentDate - dataDate) / N) <= 30) {
            jQuery(row).addClass('green-highlight');
          }
        }
      }, dataTableCallback());

      var reviewAssetsTable = jQuery('#reviewAssetsTable').DataTable({

             "language": {
                "url": "js/datatables/dt.language-" + SDP_LANG + ".json"
              },


              fixedHeader: true,
              paging: false,
              "order": [],
              lengthMenu: [10, 25, 50, 100],
              pageLength: jQuery('#page_size').data("page_size"),
              initComplete: function () {
      			//initialize tabindex of control column
      			jQuery("#reviewAssetsTable td.control").each(function () {
      				jQuery(this).attr('tabindex', '-1');
      			});

              },
              "dom": '<"top">rt<"bottom"il><"clear"p>', // Update how Datatables is rendered in the DOM
              responsive: {
                details: {
                  type: 'column',
                  target: -1
                }
              },
              columnDefs: [{
                  orderable: false,
                  targets: '_all'
                },
                {
                  className: 'text-left',
                  targets: ["_all"]
                },
                {
                  responsivePriority: 10001,
                  data: "quantity",
                  name: "quantity",
                  targets: 0
                },
                {
                  responsivePriority: 10001,
                  data: "assetType",
                  name: "productType",
                  targets: 1
                },

                {
                  responsivePriority: 2,
                  data: "productCategory",
                  name: "category",
                  targets: 2
                },
                {
                  responsivePriority: 2,
                  data: "productSize",
                  name: "size",
                  targets: 3
                },
                {
                  responsivePriority: 1,
                  data: "productQuality",
                  name: "quality",
                  targets: 4
                },
                {
                  responsivePriority: 5,
                  data: "supplier",
                  name: "supplier",
                  targets: 5
                },
                {
                  responsivePriority: 5,
                  data: "manufacturer",
                  name: "manufacturer",
                  targets: 6
                },
                {
                  responsivePriority: 2,
                  data: "productAttribute",
                  name: "attribute",
                  targets: 7
                },
                {
                  responsivePriority: 5,
                  data: "productModel",
                  name: "model",
                  targets: 8
                }
              ],
              buttons: [{
                extend: 'excel',
                messageTop:null,
                title: '',
                exportOptions: {
                  rows: {search: 'none'}
                }
              }],
              createdRow: function (row, data, dataIndex, cells) {
                var N = 86400000;
                var currentDate = new Date();
                var dataDate = new Date(data.shipDate);
                if (Math.round((currentDate - dataDate) / N) <= 30) {
                  jQuery(row).addClass('green-highlight');
                }
              }
            });

      table.on('order.dt', function () {
        table.columns.adjust();
      });

      table.on('draw', function () {
        //buildSelect(table);

        // Set aria attributes on the td.control element
        // which is responsible for expanding/collapsing the row details
        jQuery("#requestForAssistance td.control .toggle-row").each(function(i) {
          var tr = jQuery(this).closest('tr');
          var label = `${messageButtonExpandrow} ${messageButtonRow} ${tr[0].rowIndex}.`;
          jQuery(this).attr('aria-label', label);
          jQuery(this).attr("tabindex", "0");
        });
      });

      // Handle window resize
      window.addEventListener("resize", function() {
         setTableInputOrder();
      });

      var shoppingCart = jQuery('#shoppingCart').DataTable({

       "language": {
          "url": "js/datatables/dt.language-" + SDP_LANG + ".json"
        },


        fixedHeader: true,
        paging: false,
        order: [],
        lengthMenu: [10, 25, 50, 100],
        pageLength: jQuery('#page_size').data("page_size"),
        initComplete: function () {
          jQuery("#removeActionHeader").text('');
      //initialize tabindex of control column
      jQuery("#shoppingCart td.control").each(function () {
        jQuery(this).attr('tabindex', '-1');
      });

        },
        "dom": '<"top">rt<"bottom"il><"clear"p>', // Update how Datatables is rendered in the DOM
        responsive: {
          details: {
            type: 'column',
            target: -1
          }
        },
        columnDefs: [{
            orderable: false,
            targets: '_all'
          },
          {
            "data": null,
            "render": function (data, type, row, meta) {
              if(type !== 'display') {
                return ``;
              }
              var html = '<button type="button" name="selectedAssetsRemoveButton" value="'+meta.row+'" onclick="javascript:removeSelectedAsset(this.value,'+meta.col+');">'
					     +'<i class="fa-regular fa-trash-can fa-2x"></i>'
					     +'</button>';
              return html;
            },
            "targets": -1
          },            
          {
            className: 'text-left',
            targets: ["_all"]
          },
          {
            responsivePriority: 1,
            name: "quantity",
            data: "quantity",
            orderable: false,
            targets: 0,
            "render": function (data, type, row, meta) {
              return `<input class="tableQuantity" type="number" min="1" value="${data}" onchange="updateQuantity(this.value, ${row['masterListId']});">`
              }
          },
          {
            responsivePriority: 10001,
            data: "assetType",
            name: "productType",
            targets: 1
          },

          {
            responsivePriority: 2,
            data: "productCategory",
            name: "category",
            targets: 2
          },
          {
            responsivePriority: 2,
            data: "productSize",
            name: "size",
            targets: 3
          },
          {
            responsivePriority: 1,
            data: "productQuality",
            name: "quality",
            targets: 4
          },
          {
            responsivePriority: 5,
            data: "supplier",
            name: "supplier",
            targets: 5
          },
          {
            responsivePriority: 5,
            data: "manufacturer",
            name: "manufacturer",
            targets: 6
          },
          {
            responsivePriority: 2,
            data: "productAttribute",
            name: "attribute",
            targets: 7
          },
          {
            responsivePriority: 5,
            data: "productModel",
            name: "model",
            targets: 8
          }
        ],
        buttons: [{
          extend: 'excel',
          messageTop:null,
          title: '',
          exportOptions: {
            rows: {search: 'none'}
          }
        }],
        createdRow: function (row, data, dataIndex, cells) {
          var N = 86400000;
          var currentDate = new Date();
          var dataDate = new Date(data.shipDate);
          if (Math.round((currentDate - dataDate) / N) <= 30) {
            jQuery(row).addClass('green-highlight');
          }
        }
      });

table.on('order.dt', function () {
  table.columns.adjust();
});

table.on('draw', function () {
  //buildSelect(table);

  // Set aria attributes on the td.control element
  // which is responsible for expanding/collapsing the row details
  jQuery("#requestForAssistance td.control .toggle-row").each(function(i) {
    var tr = jQuery(this).closest('tr');
    var label = `${messageButtonExpandrow} ${messageButtonRow} ${tr[0].rowIndex}.`;
    jQuery(this).attr('aria-label', label);
    jQuery(this).attr("tabindex", "0");
  });
});

// Handle window resize
window.addEventListener("resize", function() {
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

      jQuery('#requestForAssistance tbody').on('click', 'td.control', function () {
        rowExpandOrCollapse(jQuery(this), table);
      });

      // Handle click on the "Stop Shipment" button
      jQuery(".stop-shipment").on('click', function (e) {
        // this is important to prevent the details row from expanding
        // when the button is clicked
        e.stopPropagation();

        var tr = jQuery(this).closest('tr');
        var row = table.row(tr);

        // this "data" variable will now contain all the data from the
        // table row in which the button is located
        var data = row.data();
        var type = data[2]; // the "Type" table column has index 2
        var category = data[3]; // the "Category" table column has index 3
        var model = data[8]; // the "Model" table column has index 8

        var subject = 'Stop Shipment Request';
        var body = 'Hi There \n';
        body += 'I would like to submit a stop shipment on:\n\n';
        body += type + ', ' + category + ', ' + model + '\n\n';
        body += 'Thank you,\n\n';
        body += 'Person';

        // encode subject and body for passing it as a part of the url
        subject = encodeURIComponent(subject);
        body = encodeURIComponent(body);

        // launch the email client
        location.href = 'mailto:vlado@test.com?subject=' + subject + '&body=' + body;
      })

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

      const checkbox = document.getElementById('tableHeaderCheckbox');

      checkbox.addEventListener('change', (event) => {
        var checkboxes = jQuery(".tableCheckbox");
        if (event.currentTarget.checked) {
          checkboxes.each(function(){
          if(!jQuery(this).is(':checked')){
            jQuery(this).click();
          }
            //jQuery(this).attr("checked", true);
          });
        }
        else {
          checkboxes.each(function(){
          if(jQuery(this).is(':checked')){
            jQuery(this).click();
          }
            //jQuery(this).attr("checked", false);
          });
        }
      });

    });

    function download(e){
      var table =jQuery("#requestForAssistance").DataTable();
      table.button(0).trigger();
      return false;
    }

function updateQuantity(quantity, masterListId) {
  var dataTable = jQuery("#shoppingCart").DataTable();

  for (var i = 0; i < dataTable.rows().count(); i++) {

    var rowData = dataTable.rows(i).data()[0];

    if (rowData['masterListId'] === masterListId) {
      rowData['quantity'] = parseInt(quantity);
      dataTable.rows(i).data(rowData).draw();
      return;
    }
  }
};

function removeSelectedAsset(row, col) {
  var dataTable = jQuery("#shoppingCart").DataTable();
  var selectedRow = dataTable.row( ':eq('+row+')' );
  selectedRow.remove().draw(false);
  var index = 0;
  jQuery("button[name='selectedAssetsRemoveButton']").each(function() {
    jQuery(this).val(index);
    index++;
  });  
}
