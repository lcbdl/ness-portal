import { type Locator, type Page } from '@playwright/test';
import { ENGLISH, FRENCH } from './base_pages/predefined_values';

export class ProductShippedPage {

    // page variables
    readonly page: Page;

    readonly changeLanguageButton: Locator;

    readonly userDropDownButton: Locator;
    readonly signOutButton: Locator;

    readonly clearAllFilter: Locator;

    isEnglish: boolean;

    constructor(page: Page, isEnglish: boolean) {

        this.page = page;
        this.isEnglish = isEnglish;

        // language specific elements
        if (this.isEnglish) {

            this.changeLanguageButton = page.getByRole('link', { name: ENGLISH.CHANGELANGUAGE });

            this.userDropDownButton = page.locator(ENGLISH.USERDROPDOWN);
            this.signOutButton = page.getByRole('link', { name: ENGLISH.SIGNOUT });

            this.clearAllFilter = page.getByRole('button', { name: ENGLISH.CLEAR_ALL_FILTER });
        }
        else {

            this.changeLanguageButton = page.getByRole('link', { name: FRENCH.CHANGELANGUAGE });

            this.userDropDownButton = page.locator(FRENCH.USERDROPDOWN);
            this.signOutButton = page.getByRole('link', { name: FRENCH.SIGNOUT });

            this.clearAllFilter = page.getByRole('button', { name: FRENCH.CLEAR_ALL_FILTER });
        }


    }



    // element functions

    async changeLanguage() {
        await this.changeLanguageButton.click({ timeout: 5000 });
    }

    async signOut() {
        await this.userDropDownButton.click();
        await this.signOutButton.click();
    }
}