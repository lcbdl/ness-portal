const letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
const removeAccents = str => str.normalize('NFD').replace(/[\u0300-\u036f]/g, '');
var loginUsername = '';

populateMemberDirectory(memberDirectory);

jQuery(document).ready(function(){
  hideMemberDirectory();
  //jQuery('#loadPage').hide();
  //jQuery('#mainCols').show();

  /*jQuery(document).on('dragover', '#upload-files', function(e) {
      styleUploadArea(true);
      e.preventDefault();
      e.stopPropagation();
  });

  jQuery(document).on('dragenter', '#upload-files', function(e) {
      styleUploadArea(true);
      e.preventDefault();
      e.stopPropagation();
  });

  jQuery(document).on('dragleave', '#upload-files', function(e) {
      styleUploadArea(false);
      e.preventDefault();
      e.stopPropagation();
  });

  jQuery(document).on('drop', '#upload-files', function(e) {
      styleUploadArea(false);
      e.preventDefault();
      e.stopPropagation();
      jQuery("#file-upload")[0].files = e.originalEvent.dataTransfer.files;
      jQuery("#file-upload").trigger('change');
  });*/

});

function hideMemberDirectory(){
  for(let i = 0; i < letters.length; i++){
    let relativeHeader = jQuery("#"+letters[i]+"-members");
    if(relativeHeader.children().last().children().length === 0){
      relativeHeader.addClass("hidden");
    }
  }
}

function filterMemberDirectory(){
  let input, filter, nav, li, p, i, txtValue;
  let idSet = new Set();
  let filteredCount = 0;
  input = document.getElementById('memberDirectoryInput');
  filter = input.value.toUpperCase();
  nav = document.getElementById("memberDirectory");
  li = nav.getElementsByClassName('member-li');

  // Loop through all list items, and hide those who don't match the search query
  // O(n^2) in total sadly
  for (i = 0; i < li.length; i++) {
    p = li[i].getElementsByTagName("p")[0];
    txtValue = p.textContent;
    //O(n)
    if (txtValue.toUpperCase().indexOf(filter) > -1) {
      filteredCount ++;
      li[i].style.display = "";
      idSet.add(li[i].parentElement.parentElement.id);
    } else {
      li[i].style.display = "none";
      li[i].parentElement.parentElement.className = "relative hidden";
    }
  }
  //Go through the ids and show
  //O(n)
  idSet.forEach((value) => {
    jQuery("#"+value).attr("class","relative");
  });
  const msg = SDP_LANG === 'fr' ? `Affichage de ${filteredCount} sur ${li.length} membres` : `Showing ${filteredCount} of ${li.length} members`;
  jQuery("#member-result-info").text(msg);
}

function populateMemberDirectory(list){
  //Go through each member, add to the appropriate member based on the last name
  //Uses split to extract the last name, and the first letter
  let name,lname,number,email,province = "";
  let provinceId = 0;
  for (let i = 0; i < list.length; i++) {
    name = list[i].contactName;
    lname = list[i].lastName;
    number = list[i].contactPhoneNumber;
    email = list[i].contactEmail;
    province = list[i].requestorProvName;
    provinceId = list[i].requestorId;

    //Validation Checks
    if(lname === null || provinceId === null)
      continue;
    if(number === null)
      number = "N/A";
    if(email === null)
      email = "N/A";

    //Strip accents using removeAccents first-order function
    let letter = removeAccents(lname[0].toLocaleUpperCase());

    try {
      let li = createMemberDirectoryDiv(name,number,email,province,provinceId);
      jQuery("#"+letter+"-members").children().last().append(li);
      const msg = SDP_LANG === 'fr' ? `Affichage de ${list.length} sur ${list.length} membres` : `Showing ${list.length} of ${list.length} members`;
       jQuery("#member-result-info").text(msg);
    } catch (error) {
      console.error(error);
      console.log("An invalid user was detected - excluded from member directory!");
      continue;
    }
  }
}

function createMemberDirectoryDiv(name,number,email,province,provinceId){
  const phoneLabelPrefix = SDP_LANG === 'en' ? 'phone number ' : 'numéro de téléphone ';
  const emailLabelPrefix = SDP_LANG === 'en' ? 'email ' : 'e-mail ';
  let li = '';
  li = li + '<div class="member-li flex gap-x-4 px-6 py-5 justify-between ">\n'
          + ' <div class="min-w-0">\n'
          + '   <p class="text-sm font-semibold leading-tight text-gray-900">'+name+'\n'
          + '     <span class="text-xs bg-gray-100 rounded-md px-2 py-1 ml-.5">'+province+'</span></p>\n'
          + '   <div class="flex flex-col">\n'
          + '     <a href="tel:' + number + '" aria-label="' + phoneLabelPrefix + number + '" class="mt-1.5 truncate text-sm text-gray-600 flex flex-row">\n'
          + '       <svg aria-hidden="true" class="mr-2 h-3 w-3 my-auto" fill="currentColor" viewBox="0 0 512 512"\n'
          + '         xmlns="http://www.w3.org/2000/svg">\n'
          + '           <path clip-rule="evenodd" d="M487.8 24.1L387 .8c-14.7-3.4-29.8 4.2-35.8 18.1l-46.5 108.5c-5.5 12.7-1.8 27.7 8.9 36.5l53.9 44.1c-34 69.2-90.3 125.6-159.6 159.6l-44.1-53.9c-8.8-10.7-23.8-14.4-36.5-8.9L18.9 351.3C5 357.3-2.6 372.3.8 387L24 487.7C27.3 502 39.9 512 54.5 512 306.7 512 512 307.8 512 54.5c0-14.6-10-27.2-24.2-30.4zM55.1 480l-23-99.6 107.4-46 59.5 72.8c103.6-48.6 159.7-104.9 208.1-208.1l-72.8-59.5 46-107.4 99.6 23C479.7 289.7 289.6 479.7 55.1 480z" fill-rule="evenodd"></path>\n'
          + '       </svg>\n'
          + '       <span>'+number+'</span>\n'
          + '     </a>\n'
          + '     <a href="mailto:'+email+'" aria-label="' + emailLabelPrefix + email + '" \n' 
          + '       class="mt-1 truncate text-sm text-cyan-800 flex flex-row hover:underline hover:underline-offset-2"> \n'
          + '       <svg aria-hidden="true" class="mr-2 h-3 w-3 text-gray-600 my-auto" fill="currentColor"\n'
          + '         viewBox="0 0 532 512" xmlns="http://www.w3.org/2000/svg">\n'
          + '         <path clip-rule="evenodd"\n'
          + '           d="M464 64H48C21.5 64 0 85.5 0 112v288c0 26.5 21.5 48 48 48h416c26.5 0 48-21.5 48-48V112c0-26.5-21.5-48-48-48zM48 96h416c8.8 0 16 7.2 16 16v41.4c-21.9 18.5-53.2 44-150.6 121.3-16.9 13.4-50.2 45.7-73.4 45.3-23.2.4-56.6-31.9-73.4-45.3C85.2 197.4 53.9 171.9 32 153.4V112c0-8.8 7.2-16 16-16zm416 320H48c-8.8 0-16-7.2-16-16V195c22.8 18.7 58.8 47.6 130.7 104.7 20.5 16.4 56.7 52.5 93.3 52.3 36.4.3 72.3-35.5 93.3-52.3 71.9-57.1 107.9-86 130.7-104.7v205c0 8.8-7.2 16-16 16z" fill-rule="evenodd"></path>\n'
          + '       </svg>\n'
          + '       <span class="text-wrap">'+email+'</span></a>\n'
          + '     </div>\n'
          + '    </div>\n'
          + '   <div>\n'
          + '     <img class="w-10 flex-none bg-gray-50" src="img/flag-'+provinceId+'.svg" alt="">\n'
          + '   </div>\n'
          + '</div>\n';
   return li;
}

function styleUploadArea(mouseOver) {
  if(mouseOver) {
    jQuery("#upload-files").removeClass('border-gray-300');
    jQuery("#upload-files").addClass('border-green-600');
    jQuery("#upload-files").addClass('bg-green-50');
  } else {
    jQuery("#upload-files").addClass('border-gray-300');
    jQuery("#upload-files").removeClass('border-green-600');
    jQuery("#upload-files").removeClass('bg-green-50');
  }
}

function getResponseHubURL(baseURL) {
  var actionIndex = baseURL.lastIndexOf('/');
  var action = baseURL.substring(0,actionIndex);
  return action+DASHBOARD_RESPONSE_HUB_URL_MAPPING;
}
