var filteredTypeItems = "";

var prodTypeSpaceHolderId = 'prodTypeContainer',
    prodTypeFieldId = 'productType',
    prodTypeFieldName = 'dto.assetTypeId';

var prodCategorySpaceHolderId = 'prodCategoryContainer',
    prodCategoryFieldId = 'productCategory',
    prodCategoryFieldName = 'dto.productCategoryId';

var prodManufacturerSpaceHolderId = 'prodManufacturerContainer',
    prodManufacturerFieldId = 'productManufacturer',
    prodManufacturerFieldName = 'dto.manufacturerId';

var prodSizeSpaceHolderId = 'prodSizeContainer',
    prodSizeFieldId = 'productSize',
    prodSizeFieldName = 'dto.productSizeId';

var prodQualitySpaceHolderId = 'prodQualityContainer',
    prodQualityFieldId = 'productQuality',
    prodQualityFieldName = 'dto.productQualityId';

var prodAttributeSpaceHolderId = 'prodAttributeContainer',
    prodAttributeFieldId = 'productAttribute',
    productAttributeFieldName = 'dto.productAttributeId';

var selProdCategoryId = 'selProdCategory';

var checkboxAllIdPrefix = "all_";

// on load
jQuery(function() {
    console.log('start ajax loading...' + productGroupsUrl);
    jQuery('#' + prodTypeSpaceHolderId).html(loadingLabel);
    jQuery.ajax({
        type: "GET",
        url: productGroupsUrl,
        dataType: 'json', // convert the returned string to json automatically
        cache: false,
        timeout: 60000, // timeout after 60 sec
        success: function(data) {
            console.log("SUCCESS : ", data);
            productHierarchyJson = data;
            // get the product types
            var types = uniqueArrayElements(productHierarchyJson.map(d => d.type), "code");

            jQuery('#' + prodTypeSpaceHolderId).html(
                createDropdown(prodTypeFieldId, prodTypeFieldName, prodTypeFieldLabel, types, true));
        },
        error: function(e) {
            console.log("ERROR : ", e);
            window.location.replace(contextRoot + "error");
        }
    });
});

// handle change of the product type
jQuery(document).on('change', 'select[id="' + prodTypeFieldId + '"]', function() {
    var selectedType = jQuery(this).val();

    clearElementsContent([prodCategorySpaceHolderId, selProdCategoryId, prodManufacturerSpaceHolderId, prodSizeSpaceHolderId, prodQualitySpaceHolderId, prodAttributeSpaceHolderId]);
    toggleElement('prodOthersContainer', false);
    disableElements(['proceedToReview']);
    
    filteredTypeItems = filterDataByPropertyNameAndValue(productHierarchyJson, "type", "code", selectedType);
    var categories = filteredTypeItems.map(d => d.category);
    jQuery('#' + prodCategorySpaceHolderId).html(
        createDropdown(prodCategoryFieldId, prodCategoryFieldName, prodCategoryFieldLabel, categories, true));
});

// handle change of product category
jQuery(document).on('change', 'select[id="' + prodCategoryFieldId + '"]', function() {
    var selectedCategory = jQuery(this).val();
    var selectedCategoryText = jQuery(this).children("option").filter(":selected").text();
    console.log(filteredTypeItems);
    
    clearElementsContent([selProdCategoryId, prodManufacturerSpaceHolderId, prodSizeSpaceHolderId, prodQualitySpaceHolderId, prodAttributeSpaceHolderId]);

    jQuery('#' + selProdCategoryId).text(selectedCategoryText);

    var filteredCategoryItems = filterDataByPropertyNameAndValue(filteredTypeItems, "category", "code", selectedCategory);
    console.log(filteredCategoryItems);

    var otherArray = filteredCategoryItems.map(d => d.other);
    console.log(otherArray.length + "    " + otherArray + "  " + (typeof otherArray));

    createManufactuerDropdown(otherArray);
    createSizeCheckbox(otherArray);
    createQualityCheckbox(otherArray);
    createAttributeCheckbox(otherArray);

    toggleElement('prodOthersContainer', true);
    enableElements(['proceedToReview']);
});

function createManufactuerDropdown(otherArray) {
    var manufacturerArray = filterDataByPropertyName(otherArray, "manufacturer");
    jQuery('#' + prodManufacturerSpaceHolderId).html(
        createDropdown(prodManufacturerFieldId, prodManufacturerFieldName, prodManufacturerFieldLabel, manufacturerArray));
}

function createSizeCheckbox(otherArray) {
    var sizeArray = filterDataByPropertyName(otherArray, "size");
    jQuery('#' + prodSizeSpaceHolderId).html(
        createCheckbox(prodSizeFieldId, prodSizeFieldName, sizeArray));
}

function createQualityCheckbox(otherArray) {
    var qualityArray = filterDataByPropertyName(otherArray, "quality");
    jQuery('#' + prodQualitySpaceHolderId).html(
        createCheckbox(prodQualityFieldId, prodQualityFieldName, qualityArray));
}

function createAttributeCheckbox(otherArray) {
    var attributeArray = filterDataByPropertyName(otherArray, "attribute");
    jQuery('#' + prodAttributeSpaceHolderId).html(
        createCheckbox(prodAttributeFieldId, productAttributeFieldName, attributeArray));
}

function createDropdown(id, name, label, obj, required) {
    console.log("createDropdown obj===>" + JSON.stringify(obj));
    if (hasTruthyValue(obj)) {
        var dropdownHtml = '';
        if (obj.length == 0) {
            dropdownHtml = ropdownHtml = '<label>' + label + '</label><br />' + naLabel;
        } else {
            if (required) {
                dropdownHtml = '<label for="' + name + '" class="required"><span class="field-name">' + label + '</span>' + strongRequired + ' </label>' +
                    '<select class="form-control trd-qrt-width" id="' + id + '" name="' + name + '" required="required">';
            } else {
                dropdownHtml = '<label for="' + name + '" class="control-label">' + label + '</label>' +
                    '<select class="form-control trd-qrt-width" id="' + id + '" name="' + name + '">';
            }
            dropdownHtml = dropdownHtml + selectOneOption;

            jQuery.each(obj, function(index, entry) {
                console.log("entry===>" + entry)
                dropdownHtml = dropdownHtml + '<option value="' + entry.code + '">' + entry.description + '</option>';
            });
        }
        return dropdownHtml;
    } else {
        return "";
    }
}

function createCheckbox(id, name, obj) {
    console.log("createCheckbox obj===>" + JSON.stringify(obj));
    var openDiv = '<div class="row col-md-6 col-lg-3 col-sm-12">';
    var closeDiv = '</div>';
    var checkboxHtml = '';

    if (hasTruthyValue(obj)) {
        if (obj.length == 0) {
            checkboxHtml = naLabel;
        } else {
            jQuery.each(obj, function(index, entry) {
                var checkboxId = id + entry.code; // make the id unique
                checkboxHtml += openDiv + '<label class="checkbox-inline" for="' + checkboxId + '">' +
                    '<input type="checkbox" id="' + checkboxId + '" name="' + name + '" value="' + entry.code + '">' + entry.description +
                    '</label>' + closeDiv;
            });
            var checkboxAllId = checkboxAllIdPrefix + id;
            checkboxHtml = openDiv +
                '<label for="' + checkboxAllId + '"><input id="' + checkboxAllId + '" name="' + name + '" type="checkbox" value="'+allVal+'">' + allLabel + '</label>' +
                closeDiv + checkboxHtml;
        }
    }

    return checkboxHtml;
}

//handle change of the product size/quality/attribute checkboxes
jQuery(document).on('click', 'input:checkbox[id^="' + checkboxAllIdPrefix + '"]', function() {
    var checkboxAllId = jQuery(this).attr('id');
    var targetFieldIdPrefix = checkboxAllId.replace(checkboxAllIdPrefix, '');
    console.log(jQuery('input:checkbox[id^="' + targetFieldIdPrefix + '"]').length);
    var targetFields = jQuery('input:checkbox[id^="' + targetFieldIdPrefix + '"]');

    if (jQuery(this).is(':checked')) {
        targetFields.each(function(index) {
            jQuery(this).attr("disabled", "disabled");
            clearElementValue(jQuery(this), jQuery(this).prop('tagName'), jQuery(this).prop('type'));

        });
    } else {
        targetFields.each(function(index) {
            jQuery(this).removeAttr("disabled");
        });
    }
});