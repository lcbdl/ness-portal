
jQuery(document).ready(function () {
  var table = jQuery('#fileUploadManagement').DataTable({
    "language": {
          "url": "js/datatables/dt.language-" + SDP_LANG + ".json"
        },
    fixedHeader: true,
    searching:false,
    "order": [[0, "desc"]],
    lengthMenu: [15, 25, 50, 100],
    pageLength: jQuery('#page_size').data("page_size"),
    initComplete: function () {
          jQuery('#fileUploadManagement_info').appendTo(jQuery('#outside'));  
          jQuery("#fileUploadManagement td.control").each(function () {
				jQuery(this).attr('tabindex', '-1');
			});
        },
    "dom": '<"top">rt<"bottom"il><"clear"p>',
    responsive: {
        details: {
            type: 'column',
            target: -1
          }
    },
    columnDefs: [
        /*{
          className: 'control',
          orderable: false,
          targets: -1
        },
        {
            "data": null,
            "render": function (data) {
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
        },*/
        {
            className: 'text-left',
            targets: ["_all"]
        },
        {
            responsivePriority: 10001,
            data: "attachmentId",
            name: "attachmentId",
            targets: 0
        },
        {
            responsivePriority: 2,
            data: "fileName",
            name: "fileName",
            targets: 1
        }
    ]    
  });
});