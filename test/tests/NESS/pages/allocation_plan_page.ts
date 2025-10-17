import { expect, type Locator, type Page } from '@playwright/test';
import { ENGLISH, FRENCH } from './base_pages/predefined_values';

export class AllocationPlanPage {

    // page variables
    readonly page: Page;

    readonly changeLanguageButton: Locator;

    readonly jurisdictionDropDownButton: Locator;
    readonly ontarioOption: Locator;
    readonly dndOption: Locator;
    readonly britishColumbiaOption: Locator;

    readonly allocationStatusFilter: Locator;
    readonly modelFilter: Locator;
    readonly categoryFilter: Locator;
    readonly sizeFilter: Locator;
    readonly supplierFilter: Locator;
    
    isEnglish: boolean;

    constructor(page: Page, isEnglish: boolean){

        this.page =page;
        this.isEnglish = isEnglish;

        if(this.isEnglish){

            this.changeLanguageButton = page.getByRole('link', { name : ENGLISH.CHANGELANGUAGE} );

            this.jurisdictionDropDownButton = page.locator(ENGLISH.CHANGEJURISDICTION);
            this.ontarioOption = page.getByRole('option', { name: ENGLISH.ONTARIO });
            this.dndOption = page.getByRole('option', { name: ENGLISH.DND });
            this.britishColumbiaOption = page.getByRole('option', { name : ENGLISH.BRITISHCOLUMBIA });

            this.allocationStatusFilter = page.locator('#status-filter');
            this.modelFilter = page.locator('#model-filter');
            this.categoryFilter = page.locator('#category-filter');
            this.sizeFilter = page.locator('#size-filter');
            this.supplierFilter = page.locator('#supplier-filter');


        } else{

            this.changeLanguageButton = page.getByRole('link', { name : FRENCH.CHANGELANGUAGE} );

            this.jurisdictionDropDownButton = page.locator(FRENCH.CHANGEJURISDICTION);
            this.ontarioOption = page.getByRole('option', { name: FRENCH.ONTARIO });
            this.dndOption = page.getByRole('option', { name: FRENCH.DND });
            this.britishColumbiaOption = page.getByRole('option', { name : FRENCH.BRITISHCOLUMBIA });

            this.allocationStatusFilter = page.locator('#status-filter');
            this.modelFilter = page.locator('#model-filter');
            this.categoryFilter = page.locator('#category-filter');
            this.sizeFilter = page.locator('#size-filter');
            this.supplierFilter = page.locator('#supplier-filter');

        }

    }


    // element functions

    async changeLanguage(){
        await this.changeLanguageButton.click();
    }

    
    async openJurisdictionDropdown(){
        await this.jurisdictionDropDownButton.click();
    }

    async changeJurisdictionToOntario(){
        await this.ontarioOption.click();
    }

    async changeJurisdictionToBC(){
        await this.britishColumbiaOption.click();
    }

    async filterAllocationStatusToNewlyAdded(){
        await this.allocationStatusFilter.click();
        if(this.isEnglish){
            await this.allocationStatusFilter.selectOption(ENGLISH.NEWLYADDED);
        } else{
            await this.allocationStatusFilter.selectOption(FRENCH.NEWLYADDED);
        }
    }

    async filterModelToCanadianShield(){
        await this.modelFilter.click();
        await this.modelFilter.selectOption(ENGLISH.CANADIANSHIELD);
    }

    async filterCategorytoFaceShields(){
        await this.categoryFilter.click();
        if(this.isEnglish){
            await this.categoryFilter.selectOption(ENGLISH.FACESHIELDS);
        } else{
            await this.categoryFilter.selectOption(FRENCH.FACESHIELDS);
        }
    }

    async filterSizetoM(){
        await this.sizeFilter.click();
        await this.sizeFilter.selectOption(ENGLISH.M);
    }

    async filterSupplierToSouthMedic(){
        await this.supplierFilter.click();
        if(this.isEnglish){
            await this.supplierFilter.selectOption(ENGLISH.SOUTHMEDICINC);
        } else{
            // await this.supplierFilter.selectOption(FRENCH.SOUTHMEDICINC);
        }
    }


}