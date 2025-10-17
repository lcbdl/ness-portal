jQuery(document).ready(function () {
  jQuery('#reviewAssetsTable').removeClass('hidden');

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
    }],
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
});

function submitReview() {
  location.href = "rfaConfirmation";
  return false;
};

