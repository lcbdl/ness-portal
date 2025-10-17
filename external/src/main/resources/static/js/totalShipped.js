    jQuery(document).ready(function () {
    	jQuery('#skeleLoaderSM').remove();
    	jQuery('#dataTableContainer').removeClass('hidden');
      var table = jQuery('#example').DataTable({
        initComplete: function () {
          var column = this.api().column(2);
          var select = jQuery('<select><option value=""></option></select>')
            .appendTo(jQuery('#productTypeFilter').empty().append('<b>vlaod</b>'))

            .on('change', function () {
              var val = jQuery.fn.dataTable.util.escapeRegex(
                jQuery(this).val()
              );
              column
                .search(val ? '^' + val + '$' : '', true, false)
                .draw();

            });
          column.data().unique().sort().each(function (d, j) {
            select.append('<option value="' + d + '">' + d + '</option>');
          });
        }
      });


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
    };
*/


    jQuery('#clear-filters-btn').click(function () {
      jQuery('.table-filter').val('');
      jQuery('input.global_filter').val('');
      table.columns().search('').draw();
      filterGlobal();
      updateClearAllFiltersButtonVisibility();
    });
	jQuery.getJSON("js/highcharts/hc.language-"+SDP_LANG+".json", function(hcJson) {
	  totalShippedTitle = hcJson["totalShippedTitle"];
	  nationalEmergencyStrategicStockpile = hcJson["nationalEmergencyStrategicStockpile"];
	  totalShippedYaxis = hcJson["totalShippedYaxis"];
	  totalShippedUnits = hcJson["totalShippedUnits"];
	  bulkProcurement = hcJson["bulkProcurement"];
	  requestForAssistance = hcJson["requestForAssistance"];
	  donations = hcJson["donations"];
	  productTypeFilter = hcJson["productTypeFilter"];
	  init();
	  drawHighcharts = true;
	  });
    /**
     * FUNCTIONS
     */

    function init() {
      // initialize DataTables
      const table = jQuery("#totalShipped-table").DataTable({
         "language": {
            "url": "js/datatables/dt.language-" + SDP_LANG + ".json"
          },
        "columnDefs": [
          {
            className: 'text-left',
            targets: ["_all"]
          },
          /*{
            render: function(data, type) {
              if (data === null) data = "0";
              if (type == 'display') return data;
              return parseInt(data.replace(/,/g, '').replace(/&nbsp;/g, ''));
            },
            targets: [1,2,3]
          },*/
          {
            responsivePriority: 10001,
            data: "productDTO.productType",
            name: "type",
            targets: 0
          },
          {
            responsivePriority: 1,
            data: "bp",
            name: "bp",
            targets: 1
          },
          {
            responsivePriority: 2,
            data: "rfa",
            name: "rfa",
            targets: 2
          },
          {
            responsivePriority: 3,
            data: "donation",
            name: "donations",
            targets: 3,
            defaultContent: 0
          }
        ],
        "order": [],
        lengthMenu: [10, 25, 50, 100],
        pageLength: jQuery('#page_size').data("page_size"),
        "dom": '<"top">rt<"bottom"lp><"clear"i>',

        initComplete: function () {

          var column = this.api().column(0);
          /*var select = jQuery('<select id="productType-filter"><option value=""></option></select>')
            .appendTo(jQuery('#productTypeFilter').empty().append('<label for="productType-filter">' + productTypeFilter + '</label>'))
            .on('change', function () {
              var val = jQuery.fn.dataTable.util.escapeRegex(
                jQuery(this).val()
              );
              column
                .search(val ? '^' + val + '$' : '', true, false)
                .draw();

            });*/

          jQuery('#totalShipped-table_info').appendTo(jQuery(
            '#outside')) // This places the table info outside of the wrapper

          buildDataTablesSorting("totalShipped-table");
          buildDataTablesPaginate("totalShipped-table");

          /*column.data().unique().sort().each(function (d, j) {
            select.append('<option value="' + d + '">' + d + '</option>');
          });*/

        }
      }, dataTableCallback());
      /*
      // get table data
      const tableData = getTableData(table);
      // create Highcharts
      createHighcharts(tableData);*/
      // table events
      setTableEvents(table);
    }

    function getTableData(table) {
      const dataArray = [],
        productTypeArray = [],
        bpArray = [],
        rfaArray = [];
        donationsArray = [];

      // loop table rows
      table.rows({
        search: "applied"
      }).every(function () {
        const data = this.data();
        productTypeArray.push(data.productDTO.productType);
        bpArray.push(parseInt(data.bp.replace(/\s/g,'').replace(/\,/g, "").replace(/&nbsp;/g, '')));
        rfaArray.push(parseInt(data.rfa.replace(/\s/g,'').replace(/\,/g, "").replace(/&nbsp;/g, '')));
        if (data.donation === null) donationsArray.push(0);
        else donationsArray.push(parseInt(data.donation.replace(/\s/g,'').replace(/\,/g, "").replace(/&nbsp;/g, '')));
      });

      // store all data in dataArray
      dataArray.push(productTypeArray, bpArray, rfaArray, donationsArray);

      return dataArray;
    }



    function createHighcharts(data) {
      Highcharts.setOptions({
        lang: {
          thousandsSep: thousandsSeparator
        },
        chart: {
          style: {
            fontFamily: 'system-ui'
          }
        }
      });

      Highcharts.chart("chart", {
    accessibility:{
    	enabled:false
    },
    title: {
      text: totalShippedTitle
    },
    subtitle: {
      text: nationalEmergencyStrategicStockpile
    },
    xAxis: [
      {
        categories: data[0],
        labels: {
          rotation: -45
        }
      }
    ],
    yAxis: 
      {
        // first yaxis
        title: {
          text: totalShippedYaxis
        },
        tickAmount: 8
        
      },
    series: [
      {
        name:bulkProcurement,
        color: "#3B82F6",
        type: "column",
        data: data[1],
        tooltip: {
          valueSuffix: " " + totalShippedUnits
        }
      },
        {
        name: requestForAssistance,
        color: {
          pattern: {
            path: {
              d: "M 0 0 L 5 5 M 4.5 -0.5 L 5.5 0.5 M -0.5 4.5 L 0.5 5.5",
              strokeWidth: 2,
            },
            color: "#B053B2",
            width: 5,
            height: 5,
            patternTransform: "scale(1.4 1.4)",
          }
        },
        type: "column",
        data: data[2],
        tooltip: {
          valueSuffix: " " + totalShippedUnits
        }
      },
        {
        name: donations,
        color: {
          pattern: {
            path: "M 2 0 L 2 5 M 4 0 L 4 5",
            color: "#EF1D06",
            width: 5,
            height: 5,
            patternTransform: "scale(1.4 1.4)",
          }
        },
        type: "column",
        data: data[3],
        tooltip: {
          valueSuffix: " " + totalShippedUnits
        }
      }
    ],
    plotOptions: {
      column: {
        stacking: 'normal',
        dataLabels: {
          enabled: false
        }
      }
    },
    tooltip: {
      shared: true
    },
    legend: {
    	width: 225,
        layout: "vertical",
        borderWidth: 2,
        margin: 30,
        shadow: false
    },
    credits: {
      enabled: false
    },
    noData: {
      style: {
        fontSize: "16px"
      }
    }
  });
}


    function setTableEvents(table) {
      // listen for page clicks
      table.on("page", () => {
        draw = true;
      });

      // listen for updates and adjust the chart accordingly
      table.on("draw", () => {
        if(drawHighcharts) {
          const tableData = getTableData(table);
          createHighcharts(tableData);
          drawHighcharts = false;
        }
      });
    }
