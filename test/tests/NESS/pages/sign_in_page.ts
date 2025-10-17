import { expect, type Locator, type Page } from '@playwright/test';
import { ENGLISH, FRENCH } from './base_pages/predefined_values';
import { TIMEOUT_LONG } from '../tests/common';

export class SignInPage {

    // page variables
    readonly page: Page;
    readonly signInButton: Locator;
    readonly exitButton: Locator;
    readonly signUpButton: Locator;

    readonly usernameField: Locator;
    readonly passwordField: Locator;

    isEnglish: boolean;

    constructor(page: Page, isEnglish: boolean){

        this.page = page;
        this.isEnglish = isEnglish;

        if(this.isEnglish){
            this.signInButton = page.getByRole('button', { name: ENGLISH.SIGNIN });
            this.exitButton = page.getByRole('button', { name: ENGLISH.EXIT });
            this.signUpButton = page.getByRole('link', { name: ENGLISH.SIGNUP });

            this.usernameField = page.getByPlaceholder( ENGLISH.USERNAME);
            this.passwordField = page.getByPlaceholder( ENGLISH.PASSWORD);
        } else{
            this.signInButton = page.getByRole('button', { name: FRENCH.SIGNIN });
            this.exitButton = page.getByRole('button', { name: FRENCH.EXIT });
            this.signUpButton = page.getByRole('link', { name: FRENCH.SIGNUP });

            this.usernameField = page.getByPlaceholder( FRENCH.USERNAME);
            this.passwordField = page.getByPlaceholder( FRENCH.PASSWORD);
        }

    }

    // element functions
    async signIn (){
        await this.signInButton.click({timeout: TIMEOUT_LONG});
    }

    async exit (){
        await this.exitButton.click();
    }

    async signUp (){
        await this.signUpButton.click();
    }

    async username (value: string){
        await this.usernameField.click();
        await this.usernameField.fill(value);

    }

    async password (value: string){
        await this.passwordField.click();
        await this.passwordField.fill(value);
    }

}