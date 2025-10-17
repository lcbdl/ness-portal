import { expect, type Locator, type Page } from '@playwright/test';
import { ENGLISH, FRENCH } from './base_pages/predefined_values';

export class ActiveStopShipmentsPage {

    // page variables
    readonly page: Page;

    readonly changeLanguageButton: Locator;
    
    readonly jurisdictionDropDownButton: Locator;
    readonly albertaOption: Locator;

    readonly requestStatusFilter: Locator;
    readonly productTypeFilter: Locator;
    readonly categoryFilter: Locator;
    readonly sizeFilter: Locator;
    readonly supplierFilter: Locator;
    readonly dateFilter: Locator;

    readonly clearFiltersButton: Locator;

    // readonly fromField: Locator;
    // readonly applyButton: Locator;
    
    isEnglish: boolean;

    constructor(page: Page, isEnglish: boolean){

        this.page = page;
        this.isEnglish = isEnglish;

        if(this.isEnglish){

            this.changeLanguageButton = page.getByRole('link', { name : ENGLISH.CHANGELANGUAGE} );

            this.jurisdictionDropDownButton = page.locator(ENGLISH.CHANGEJURISDICTION);
            this.albertaOption = page.getByRole('option', { name: ENGLISH.ALBERTA });
            
            this.requestStatusFilter = page.locator(ENGLISH.REQUESTSTATUSFILTER);
            this.productTypeFilter = page.locator(ENGLISH.PRODUCTTYPEFILTER);
            this.categoryFilter = page.locator(ENGLISH.CATEGORYFILTER);
            this.sizeFilter = page.locator(ENGLISH.SIZEFILTER);
            this.supplierFilter = page.locator(ENGLISH.SUPPLIERFILTER);
            this.dateFilter = page.locator(ENGLISH.DATEFILTER);

            // this.requestStatusFilter = page.getByLabel(ENGLISH.REQUESTSTATUS, { exact: true });
            // this.productTypeFilter = page.getByLabel(ENGLISH.PRODUCTTYPE, { exact: true });
            // this.categoryFilter = page.getByLabel(ENGLISH.CATEGORY, { exact: true });
            // this.sizeFilter = page.getByLabel(ENGLISH.SIZE, { exact: true });
            // this.supplierFilter = page.getByLabel(ENGLISH.SUPPLIER, { exact: true });
            // this.dateFilter = page.getByLabel(ENGLISH.DATE, { exact: true });

            this.clearFiltersButton = page.getByRole('button', { name: ENGLISH.CLEARALLFILTERS });
            // this.fromField = page.getByLabel(ENGLISH.FROM);
            // this.applyButton = page.getByRole('button', { name: ENGLISH.APPLY });

        } else{

            this.changeLanguageButton = page.getByRole('link', { name : FRENCH.CHANGELANGUAGE} );

            this.jurisdictionDropDownButton = page.locator(FRENCH.CHANGEJURISDICTION);
            this.albertaOption = page.getByRole('option', { name: FRENCH.ALBERTA });

            this.requestStatusFilter = page.locator(FRENCH.REQUESTSTATUSFILTER);
            this.productTypeFilter = page.locator(FRENCH.PRODUCTTYPEFILTER);
            this.categoryFilter = page.locator(FRENCH.CATEGORYFILTER);
            this.sizeFilter = page.locator(FRENCH.SIZEFILTER);
            this.supplierFilter = page.locator(FRENCH.SUPPLIERFILTER);
            this.dateFilter = page.locator(FRENCH.DATEFILTER);

            // this.requestStatusFilter = page.locator(FRENCH.REQUESTSTATUS);
            // this.productTypeFilter = page.getByLabel(FRENCH.PRODUCTTYPE, { exact: true });
            // this.categoryFilter = page.getByLabel(FRENCH.CATEGORY, { exact: true });
            // this.sizeFilter = page.getByLabel(FRENCH.SIZE, { exact: true });
            // this.supplierFilter = page.getByLabel(FRENCH.SUPPLIER, { exact: true });
            // this.dateFilter = page.getByLabel(FRENCH.DATE, { exact: true });

            this.clearFiltersButton = page.getByRole('button', { name: FRENCH.CLEARALLFILTERS });

            // this.fromField = page.getByLabel(FRENCH.FROM);
            // this.applyButton = page.getByRole('button', { name: FRENCH.APPLY });

        }

    }


    // element functions

    async changeLanguage(){
        await this.changeLanguageButton.click();
    }

    async changeJurisdictionToAlberta(){
        await this.jurisdictionDropDownButton.click();
        await this.albertaOption.click();
    }

    async clearFilters(){
        await this.clearFiltersButton.click();
    }

    async filterRequestStatusToActive(){
        await this.requestStatusFilter.click();
        if(this.isEnglish){
            await this.requestStatusFilter.selectOption(ENGLISH.ACTIVE);
        } else{
            await this.requestStatusFilter.selectOption(FRENCH.ACTIVE);
        }
    }

    async filterProductTypeToGloves(){
        await this.productTypeFilter.click();
        if(this.isEnglish){
            await this.productTypeFilter.selectOption(ENGLISH.GLOVES);
        } else{
            await this.productTypeFilter.selectOption(FRENCH.GLOVES);
        }
    }

    async filterCategoryToGowns(){
        await this.categoryFilter.click();
        if(this.isEnglish){
            await this.categoryFilter.selectOption(ENGLISH.DISPOSABLEGOWNS);
        } else{
            await this.categoryFilter.selectOption(FRENCH.DISPOSABLEGOWNS);
        }
    }

    async filterSizeToAll(){
        await this.sizeFilter.click();
        if(this.isEnglish){
            await this.sizeFilter.selectOption(ENGLISH.ALL);
        } else{
            await this.sizeFilter.selectOption(FRENCH.ALL);
        }
    }

    async filterSupplierToAll(){
        await this.supplierFilter.click();
        if(this.isEnglish){
            await this.supplierFilter.selectOption(ENGLISH.ALL);
        } else{
            await this.supplierFilter.selectOption(FRENCH.ALL);
        }
    }

    async filterDateToLastMonth(){
        await this.dateFilter.click();
        if(this.isEnglish){
            await this.dateFilter.selectOption(ENGLISH.LAST30DAYS);
        } else{
            await this.dateFilter.selectOption(FRENCH.LAST30DAYS);
        }
    }


}