import { expect, type Locator, type Page } from '@playwright/test';
import { ENGLISH, FRENCH } from './base_pages/predefined_values';
import { TIMEOUT_LONG } from '../tests/common';

export class WelcomePage {

    // page bariables
    readonly page: Page;
    readonly continueButton: Locator;

    isEnglish: boolean;

    constructor(page: Page, isEnglish: boolean){
        this.page = page;
        this.isEnglish = isEnglish;

        if(this.isEnglish){
            this.continueButton = page.getByRole('button', { name: ENGLISH.CONTINUE });
        }
        else{
            this.continueButton = page.getByRole('button', { name: FRENCH.CONTINUE });
        }
    }

    
    // element functions

    async continue(){
        await this.continueButton.click({timeout: TIMEOUT_LONG});
    }

}