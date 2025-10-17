import { expect, type Locator, type Page } from '@playwright/test';


export class LanguagePage{

    // page variables
    readonly page: Page;
    readonly englishButton: Locator;
    readonly frenchButton: Locator;
    readonly englishTermsButton: Locator;
    readonly frenchTermsButton: Locator;

    isEnglish: boolean;

    constructor(page: Page){
        this.page = page;
        this.englishButton = page.getByRole('link', { name: 'English' });
        this.frenchButton = page.getByRole('link', { name: 'Français' });
        this.englishTermsButton = page.getByRole('link', { name: "Terms and conditions" });
        this.frenchTermsButton = page.getByRole('link', { name: "Avis" });
    }

    // element functions
        //-------- Element Functions -----------

        async english(){
            await this.englishButton.click();
        }
    
        async french(){
            await this.frenchButton.click();
        }
    
        async englishTerms (){
            await this.englishTermsButton.click();
        }
    
        async frenchTerms (){
            await this.frenchTermsButton.click();
        }

}