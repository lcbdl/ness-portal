import { expect, type Locator, type Page } from '@playwright/test';
import { ENGLISH, FRENCH } from './base_pages/predefined_values';
import { TIMEOUT_LONG, TIMEOUT_MEDIUM, TIMEOUT_SHORT } from '../tests/common';

export class HomePage {

    // page variables
    readonly page: Page;

    readonly changeLanguageButton: Locator;

    readonly userDropDownButton: Locator;
    readonly signOutButton: Locator;

    readonly jurisdictionDropDownButton: Locator;
    readonly ontarioOption: Locator;
    readonly dndOption: Locator;
    readonly britishColumbiaOption: Locator;

    readonly productTypeDropDownButton: Locator;

    readonly viewAllShipmentsButton: Locator;
    readonly viewAllocationPlanButton: Locator;
    readonly viewActiveStopShipmentsButton: Locator;

    readonly requestsButton: Locator;
    readonly responseHubButton: Locator;


    isEnglish: boolean;

    constructor(page: Page, isEnglish: boolean){

        this.page = page;
        this.isEnglish = isEnglish;

        // language specific elements
        if(this.isEnglish){

            this.changeLanguageButton = page.getByRole('link', { name : ENGLISH.CHANGELANGUAGE} );

            this.userDropDownButton = page.locator(ENGLISH.USERDROPDOWN);
            
            this.signOutButton = page.getByRole('link', { name: ENGLISH.SIGNOUT });
            
            this.jurisdictionDropDownButton = page.locator(ENGLISH.CHANGEJURISDICTION);
            this.ontarioOption = page.getByRole('option', { name: ENGLISH.ONTARIO });
            this.dndOption = page.getByRole('option', { name: ENGLISH.DND });
            this.britishColumbiaOption = page.getByRole('option', { name : ENGLISH.BRITISHCOLUMBIA });

            this.productTypeDropDownButton = page.getByLabel(ENGLISH.PRODUCTTYPEFILTER);

            this.viewAllShipmentsButton = page.getByRole('link', { name: ENGLISH.VIEWALLSHIPMENTS });
            this.viewAllocationPlanButton = page.getByRole('link', { name: ENGLISH.VIEWALLOCATIONPLAN });
            this.viewActiveStopShipmentsButton = page.getByRole('link', { name: ENGLISH.VIEWACTIVESTOPSHIPMENTS });

            this.requestsButton = page.getByRole('button', { name : ENGLISH.REQUESTS });
            this.responseHubButton = page.getByRole('menuitem', { name : ENGLISH.RESPONSEHUB });
        
        }
        else{

            this.changeLanguageButton = page.getByRole('link', { name : FRENCH.CHANGELANGUAGE} );

            this.userDropDownButton = page.locator(FRENCH.USERDROPDOWN).getByRole('button');
            this.signOutButton = page.getByRole('link', { name: FRENCH.SIGNOUT });

            this.jurisdictionDropDownButton = page.locator(FRENCH.CHANGEJURISDICTION);
            this.ontarioOption = page.getByRole('option', { name: FRENCH.ONTARIO });
            this.dndOption = page.getByRole('option', { name: FRENCH.DND });
            this.britishColumbiaOption = page.getByRole('option', { name : FRENCH.BRITISHCOLUMBIA });

            this.productTypeDropDownButton = page.getByLabel(FRENCH.PRODUCTTYPEFILTER);

            this.viewAllShipmentsButton = page.getByRole('link', { name: FRENCH.VIEWALLSHIPMENTS });
            this.viewAllocationPlanButton = page.getByRole('link', { name: FRENCH.VIEWALLOCATIONPLAN });
            this.viewActiveStopShipmentsButton = page.getByRole('link', { name: FRENCH.VIEWACTIVESTOPSHIPMENTS });

            this.requestsButton = page.getByRole('button', { name : FRENCH.REQUESTS });
            this.responseHubButton = page.getByRole('menuitem', { name : FRENCH.RESPONSEHUB });
        
        }


    }



    // element functions

    async changeLanguage(){
        await this.changeLanguageButton.click({ timeout: TIMEOUT_LONG });
    }

    async signOut(){
        await expect(this.userDropDownButton).toBeVisible({timeout: TIMEOUT_LONG});
        await this.page.screenshot();
        await this.userDropDownButton.click();
        await this.page.screenshot();
        await expect(this.signOutButton).toBeVisible({timeout: TIMEOUT_LONG});
        await this.signOutButton.click({timeout: TIMEOUT_LONG});
    }

    async openJurisdictionDropdown(){
        await this.jurisdictionDropDownButton.click({timeout: TIMEOUT_LONG});
    }

    async changeJurisdictionToOntario(){
        await this.ontarioOption.click();
    }

    async changeJurisdictionToBC(){
        await this.britishColumbiaOption.click();
    }

    async openProductTypeDropdown(){
        await this.productTypeDropDownButton.click();
    }

    async changeProductTypeToGloves(){
        if(this.isEnglish){
            await this.productTypeDropDownButton.selectOption(ENGLISH.GLOVES);
        } else{
            await this.productTypeDropDownButton.selectOption(FRENCH.GLOVES);
        }
    }

    async viewAllShipments(){
        await this.viewAllShipmentsButton.click();
    }

    async viewAllocationPlan(){
        await this.viewAllocationPlanButton.click();
    }

    async viewActiveStopShipments(){
        await this.viewActiveStopShipmentsButton.click();
    }

    async viewResponseHub(){
        await this.requestsButton.click();
        await this.responseHubButton.click();
    }

}