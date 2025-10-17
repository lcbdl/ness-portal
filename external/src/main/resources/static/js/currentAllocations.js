

        function updateClearAllFiltersButtonVisibility() {
            var searches = jQuery('input.global_filter, select.table-filter').filter(function () {
                return !!jQuery.trim(this.value);
            }).length;

            // we should show the 'Clear all filters' button if 
            // any of the fields are filled or if any dropdown filter is selected
            var showClearBtn = searches > 0;

            if (showClearBtn) {
                jQuery('#clear-filters-btn').removeClass('invisible')
            } else {
                jQuery('#clear-filters-btn').addClass('invisible')
            }
        }

        function filterGlobal() {
            jQuery('#productAllocated').DataTable().search(
                jQuery('#global_filter').val()
            ).draw();

            updateClearAllFiltersButtonVisibility();
        }

        function buildSelect(table) {
            const searchableColumns = { // Define which column is associated with which select dropdown
                5: '#model-filter',
                1: '#category-filter',
                4: '#supplier-filter',
                6: '#size-filter',
                0: '#status-filter'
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

                    /*column
                        .search(val ? '^' + val + '$' : '', true, false)
                        .draw();*/

                    updateClearAllFiltersButtonVisibility();
                });

                column.data().unique().sort().each(function (d, j) {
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
    		jQuery('#productAllocated').removeClass('hidden');
            setTableInputOrder();
            var table = jQuery('#productAllocated').DataTable({


	            "language": {
	          		"url": "js/datatables/dt.language-" + SDP_LANG + ".json"
	        	},


                fixedHeader: true,
                "order": [[0, "asc"]],
                lengthMenu: [10, 25, 50, 100],
                pageLength: jQuery('#page_size').data("page_size"),
                initComplete: function () {
                    jQuery('#productAllocated_info').appendTo(jQuery('#outside'))
                    //buildSelect(this.api());
                    buildDataTablesFiltering("productAllocated");
                    buildDataTablesSorting("productAllocated");
                    buildDataTablesPaginate("productAllocated");
					//initialize tabindex of control column
					jQuery("#productAllocated td.control").each(function () {
						jQuery(this).attr('tabindex', '-1');
					});
					
					
					/*var element = document.querySelector("#productAllocated td.control");
					if (element) {
            var observer = new MutationObserver(function(mutations) {
                mutations.forEach(function(mutation) {
                  if (mutation.type == "attributes") {
                    jQuery("#productAllocated td.control").each(function () {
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
					}*/
					
                },
                "dom": '<"top">rt<"bottom"il><"clear"p>', // Update how Datatables is rendered in the DOM
                responsive: {
                    details: {
                        type: 'column',
                        target: -1,
                        "renderer": function ( api, rowIdx ) {
                            // Select hidden columns for the given ro
                        var data = api.cells(rowIdx, ':hidden').eq(0).map(function(cell){
                        var header = jQuery(api.column(cell.column).header());
                        //console.log(header.index(), header.text());
                        var morecols=jQuery("<dl></dl>").append(jQuery("<dt></dt>",{
                            "text": header.text()+':'
                         }));
                        var dd= api.cell(cell).data();
                        if(header.index()==9){
                            if(dd !='' && dd !=null){
                                var linkFragement;
                                if(Array.isArray(dd)){
                                    linkFragement=generateManufactorLink(dd, rowIdx);
                                }else{
                                    let links = getAttachmentLinks(dd, 'Mfg. Technical Specification');
                                    linkFragement = generateLinkFragement(links, 9);
                                }
                                morecols.append(jQuery("<dd></dd>",{
                                    "html": linkFragement
                                 }));
                            }else{
                                morecols.append(jQuery("<dd></dd>",{
                                    "html": (dd == '' || dd == null )? (SDP_LANG=='en'?'No data':'aucune donnée'): dd
                                 }));
                            }                            
                        }else if(header.index()==10){
                            if(dd!='' && dd!=null){
                                var linkFragement;
                                if(Array.isArray(dd)){
                                    linkFragement=generatePHACLink(dd, rowIdx);
                                }else{
                                    let links = getAttachmentLinks(dd);
                                    linkFragement = generateLinkFragement(links, 10);
                                }
                                morecols.append(jQuery("<dd></dd>",{
                                    "html": linkFragement
                                }));
                            }else{
                                morecols.append(jQuery("<dd></dd>",{
                                    "html": (dd == '' || dd == null )? (SDP_LANG=='en'?'No data':'aucune donnée'): dd
                                 }));
                            }
                        } else {
                            morecols.append(jQuery("<dd></dd>",{
                                "html": (dd == '' || dd == null )? (SDP_LANG=='en'?'No data':'aucune donnée'): dd
                             }));
                        }
                        
                        return morecols.prop('outerHTML');
                    }).toArray().join('');
                    return data ?
                    data :  false;
                        }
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
                            return expandIcon("productAllocated");
                        },
                        "targets": -1
                    },
                    {
                        className: 'text-left',
                        targets: ["_all"]
                    },
                    {
                        responsivePriority: 1,
                        data: "status",
			            name: "status",
			            targets: 0
                    },
                    {
                        responsivePriority: 1,
                        data: "productDTO.productCategory",
            			name: "category",
                        targets: 1
                    },
                    {
                        responsivePriority: 2,
                        data: "highPriorityItem",
			            name: "highPriorityItem",
			            "render": function (data) {
			              if(typeof data !== "boolean")
			                return data;
			              return booleanToYesOrNo(data);
			            },
                        targets: 2
                    },
                    {
                        responsivePriority: 3,
                        data: "productDTO.productDescription",
            			name: "productDescription",
                        targets: 3
                    },
                    {
                        responsivePriority: 4,
                        data: "supplier",
            			name: "supplier",
                        targets: 4
                    },
                    {
                        responsivePriority: 5,
                        data: "productDTO.modelNumber",
            			name: "modelNumber",
                        targets: 5
                    },
                    {
                        responsivePriority: 6,
                        data: "productDTO.size",
            			name: "size",
                        targets: 6
                    },
                    {
                        responsivePriority: 7,
                        data: "productDTO.quality",
            			name: "quality",
                        targets: 7
                    },
                    {
                        responsivePriority: 11,
                        data: "productDTO.attribute",
            			name: "attribute",
                        targets: 8
                    },
                    {
                        responsivePriority: 11,
                        data: "masterListAttachments",                        
                        "render": function (data, type, row, meta) {
                          if(!Array.isArray(data))
                            return getManufacturerSpecSheet(data);
                          else{
                            return generateManufactorLink(data, meta.row);
                          }
                        }, 
            			name: "manufacturerSpecSheetLink",
                        targets: 9
                    },
                    {
                        responsivePriority: 8,
                        data: "masterListAttachments",                        
                        "render": function (data, type, row, meta) {
                           if(!Array.isArray(data))
                             return getPhacProductInfoSheet(data);
                           else{
                            return generatePHACLink(data, meta.row);
                           }
                         },
            			name: "phacProductInfoSheet",
                        targets: 10
                    },
                    {
                        responsivePriority: 10,
                        data: "inPhacPossession",
            			name: "inPhacPossession",
            			"render": function (data) {
            			  if(typeof data !== "boolean")
			                return data;
			              return booleanToYesOrNo(data);
			            },
                        targets: 11
                    },
                    {
                        responsivePriority: 10,
                        data: "vaccineSupplies",
            			name: "vaccineSupplies",
                 "render": function (data) {
                    return yNToYesOrNo(data);
                        },
                        targets: 12
                    }
                ],
                buttons: [{
                    extend: 'excel',
                    messageTop:null,
                    title: '',
                    filename: function () { 
                        return getExportFileName();
                    },
                    exportOptions: {
                      rows: {search: 'none'},
                      columns: [':not(#moreInfoEmptyHeader)']
                    }
                }],
                createdRow: function (row, data, dataIndex, cells) {
                  if (data.status === 'Newly Added' || data.status === 'Ajouté récemment') {
                    jQuery(row).addClass('green-highlight');
                  }
                }
            }, dataTableCallback());

            table.on('order.dt', function () {
                table.columns.adjust();
            });

            table.on('draw', function () {
                //buildSelect(table);

                //Set aria attributes on the th element
                jQuery("#productAllocated th").each(function(i) {
                  var th = jQuery(this).closest('th');
                  var label = jQuery(th).attr('id');
                  jQuery(this).attr('aria-labelledby', label);
                  jQuery(this).removeAttr('aria-label');
                  jQuery(this).attr("tabindex", '0');
                });

                // Set aria attributes on the td.control element
                // which is responsible for expanding/collapsing the row details
                jQuery("#productAllocated td.control .toggle-row").each(function() {
                    var tr = jQuery(this).closest('tr');
                    var label = `${messageButtonExpandrow} ${messageButtonRow} ${tr[0].rowIndex}.`;
                    jQuery(this).attr('aria-label', label);
                    jQuery(this).attr("tabindex", '0');
                });

                //initialize all cells to have tabindex 0
                jQuery("#productAllocated td.text-left").each(function () {
                  var tr = jQuery(this).closest('tr');
                  var td = (('en'===SDP_LANG) ? "Value: " : "Valeur: ") + (jQuery(this)[0].innerHTML == "" ? (('en'===SDP_LANG) ? "Blank" : "Blanc") : jQuery(this)[0].innerHTML);
                  var label = `${messageButtonRow} ${tr[0].rowIndex}. ${td}.`;
                  jQuery(this).attr('aria-label', label);
                  //jQuery(this).attr('tabindex', '0');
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

            jQuery('#productAllocated tbody').on('click', 'td.control', function () {
                rowExpandOrCollapse(jQuery(this), table);
            });
            /*
            table.on('click', 'td.control', function (e) {
                let tr = e.target.closest('tr');
                let row = table.row(tr);
             
                if (row.child.isShown()) {
                    // This row is already open - close it
                    row.child.hide();
                }
                else {
                    // Open this row
                    row.child(formatDataTableRow(row.data())).show();
                }
            });  */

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
            });

            setProductsAllocatedAria();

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
         function download(e){
          var table =jQuery("#productAllocated").DataTable();
          table.button(0).trigger();
          return false;
        }

        function setProductsAllocatedAria(){
            //Aria Described By
            const desc = SDP_LANG === 'en' ? 'Clear all filters to show all allocation plan records' : "Effacez tous les filtres pour afficher tous les plan d'allocation enregistrés";
            jQuery("#clear-filters-btn").attr('aria-description',desc);
            jQuery("#global_filter").attr('aria-describedby','productAllocated_info');
        }
          
function getAttachmentLinks(data, type) {
  var anchors = jQuery('<div />', {html:data})
      .find('a').map(function() {
          var title = jQuery(this).attr('title');
          if((type === undefined && 'Mfg. Technical Specification' != title) 
              || type === title) return jQuery(this);
      }).get();
  return anchors;
}

function getPhacProductInfoSheet(data) {
  var links = getAttachmentLinks(data);
  var linkFragement = generateLinkFragement(links, 10);
  return linkFragement;
}
function getManufacturerSpecSheet(data) {
  var links = getAttachmentLinks(data, 'Mfg. Technical Specification');
  var linkFragement = generateLinkFragement(links, 9);
  return linkFragement;
}

function generateLinkFragement(links, col) {
  var fragement = '';
  if(Array.isArray(links)) {
    links.forEach(function(link, idx) {
      var href = link.attr('href');
      var aId = 'alb_' + col + '_' + link.attr('id');
      var titleId = link.attr('title');
      var name = link.attr('data-name');
      var label = link.text();
      fragement = fragement 
          + '<a href="' + href 
          + '" class="ml-2 font-medium text-blue-800 underline hover:text-blue-900 transition ease-in-out">'         
          + '<svg class="inline-flex -mt-1 mr-2 h-4 w-4" focusable="false" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512" aria-labelledby="' + aId + '">'
          +   '<title id="' + aId + '">' + name + '</title>'
          +   '<path fill="currentColor" d="M216 0h80c13.3 0 24 10.7 24 24v168h87.7c17.8 0 26.7 21.5 14.1 34.1L269.7 378.3c-7.5 7.5-19.8 7.5-27.3 0L90.1 226.1c-12.6-12.6-3.7-34.1 14.1-34.1H192V24c0-13.3 10.7-24 24-24zm296 376v112c0 13.3-10.7 24-24 24H24c-13.3 0-24-10.7-24-24V376c0-13.3 10.7-24 24-24h146.7l49 49c20.1 20.1 52.5 20.1 72.6 0l49-49H488c13.3 0 24 10.7 24 24zm-124 88c0-11-9-20-20-20s-20 9-20 20 9 20 20 20 20-9 20-20zm64 0c0-11-9-20-20-20s-20 9-20 20 9 20 20 20 20-9 20-20z" class="">'
          +   '</path>'
          + '</svg>'
          +   '<span>'
          +     label 
          +   '</span>'          
          +'</a>';
    });
  }
  return fragement;
}

function generatePHACLink(data, rowIndex){
    var html = "";
    var attachment_path=jQuery('#attachment_path').data("attachment_path");
    var default_file_size_unit=jQuery('#default_file_size_unit').data("default_file_size_unit");
    var attachment_link_tooltip=jQuery('#attachment_link_tooltip').data("attachment_link_tooltip");
    for(masterListAttachment of data) {
        var toolTip = attachment_link_tooltip.replace(/_LABEL_/g, masterListAttachment.label)
            .replace(/_FILENAME_/g,masterListAttachment.fileName);
        if(masterListAttachment.fileType !== 'Mfg. Technical Specification'){
        html = html
        + ' '
        + '<a href="'+baseURL+'/'+attachment_path+'/' + masterListAttachment.attachmentId + '" class="ml-2 font-medium text-blue-800 underline hover:text-blue-900 transition ease-in-out">' 					  	       
        + '<svg class="inline-flex -mt-1 mr-2 h-4 w-4" focusable="false" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512" aria-labelledby="10_txt_' + rowIndex + '_' + masterListAttachment.attachmentId + '">'
            +'<title id="10_txt_' + rowIndex + '_' + masterListAttachment.attachmentId +'">' + toolTip + '</title>'
            +'<path fill="currentColor" d="M216 0h80c13.3 0 24 10.7 24 24v168h87.7c17.8 0 26.7 21.5 14.1 34.1L269.7 378.3c-7.5 7.5-19.8 7.5-27.3 0L90.1 226.1c-12.6-12.6-3.7-34.1 14.1-34.1H192V24c0-13.3 10.7-24 24-24zm296 376v112c0 13.3-10.7 24-24 24H24c-13.3 0-24-10.7-24-24V376c0-13.3 10.7-24 24-24h146.7l49 49c20.1 20.1 52.5 20.1 72.6 0l49-49H488c13.3 0 24 10.7 24 24zm-124 88c0-11-9-20-20-20s-20 9-20 20 9 20 20 20 20-9 20-20zm64 0c0-11-9-20-20-20s-20 9-20 20 9 20 20 20 20-9 20-20z" class="">'
            +'</path>'
        +'</svg>'
        + '<span>'
            + masterListAttachment.label
            + ' ('
            + masterListAttachment.fileSize
            + '&nbsp;' + default_file_size_unit + ')'
        +'</span>'
        + '</a>';
        }
    }
    return html;
}

function generateManufactorLink(data, rowIndex){
    var html = "";
    var attachment_path=jQuery('#attachment_path').data("attachment_path");
    var default_file_size_unit=jQuery('#default_file_size_unit').data("default_file_size_unit");
    var attachment_link_tooltip=jQuery('#attachment_link_tooltip').data("attachment_link_tooltip");
    for(masterListAttachment of data) {
    var toolTip = attachment_link_tooltip.replace(/_LABEL_/g, masterListAttachment.label)
            .replace(/_FILENAME_/g,masterListAttachment.fileName);
    if(masterListAttachment.fileType === 'Mfg. Technical Specification'){
        html = html 
        + ' '
        + '<a href="'+baseURL+'/'+attachment_path+'/' + masterListAttachment.attachmentId + '" class="ml-2 font-medium text-blue-800 underline hover:text-blue-900 transition ease-in-out">'					  	        
        + '<svg class="inline-flex -mt-1 mr-2 h-4 w-4" focusable="false" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 512 512" aria-labelledby="9_txt_' + rowIndex + '_' + masterListAttachment.attachmentId + '">'
            +'<title id="9_txt_' + rowIndex + '_' + masterListAttachment.attachmentId +'">'+toolTip+'</title>'
            +'<path fill="currentColor" d="M216 0h80c13.3 0 24 10.7 24 24v168h87.7c17.8 0 26.7 21.5 14.1 34.1L269.7 378.3c-7.5 7.5-19.8 7.5-27.3 0L90.1 226.1c-12.6-12.6-3.7-34.1 14.1-34.1H192V24c0-13.3 10.7-24 24-24zm296 376v112c0 13.3-10.7 24-24 24H24c-13.3 0-24-10.7-24-24V376c0-13.3 10.7-24 24-24h146.7l49 49c20.1 20.1 52.5 20.1 72.6 0l49-49H488c13.3 0 24 10.7 24 24zm-124 88c0-11-9-20-20-20s-20 9-20 20 9 20 20 20 20-9 20-20zm64 0c0-11-9-20-20-20s-20 9-20 20 9 20 20 20 20-9 20-20z" class="">'
            +'</path>'
        +'</svg>'					  	        
        + '<span>'
            + masterListAttachment.label 
            + ' ('
            + masterListAttachment.fileSize
            + '&nbsp;' + default_file_size_unit + ')' 
        +'</span>'
        + '</a>';
    }
    }                          
    return html;
}