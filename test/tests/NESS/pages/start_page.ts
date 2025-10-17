import { expect, type Locator, type Page } from '@playwright/test';
import { ENGLISH, FRENCH } from './base_pages/predefined_values';

export class StartPage {

    // page variables
    readonly page: Page;
    readonly GCKeyButton: Locator;

    // state variable
    isEnglish: boolean;

    constructor(page: Page, isEnglish: boolean){
        
        this.page = page;
        this.isEnglish = isEnglish;

        if(this.isEnglish){ 
            this.GCKeyButton = page.getByRole('link', { name: ENGLISH.GCKEY })
        } else{
            this.GCKeyButton = page.getByRole('link', { name : FRENCH.GCKEY})
        }

    }

    async GCKey (){
        await this.GCKeyButton.click();
    }

}