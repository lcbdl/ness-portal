import { expect, test } from '@playwright/test';

import {
    ENGLISH,
    FRENCH,
    HomePage,
    PASSADMIN,
    USERADMIN
} from '../pages/index.ts';

import { TIMEOUT_LONG } from './common.ts';
import {
    accessHomePage,
    test2236Eng, test2236Fr,
    test2238Eng, test2238Fr,
    Test2239Eng, Test2239Fr,
    testSignOutEng, testSignOutFr
} from './home-page.helper.ts';


test('Sign in/out - English', async ({page}) => {
    
    test.slow();

    // Run test in English
    await testSignOutEng(page);

});

test('Sign in/out - French', async ({page}) => {
    
    test.slow();

    // Run test in French
    await testSignOutFr(page);

});


test('@SMS-2236 - Product Type Filter drop-down', async ({page}) =>{

    // Access NESS Portal
    await accessHomePage(USERADMIN, PASSADMIN, true, page);
    const homePageEng = new HomePage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

    // Run test in English
    await test2236Eng(page, homePageEng);

    // Change page to French
    await homePageEng.changeLanguage();
    const homePageFr = new HomePage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

    // Run test in French
    await test2236Fr(page, homePageFr);

})


test('@SMS-2237 - Total Shipped Product Chart', async({page}) => {

    // 1. Access NESS Portal
    await accessHomePage(USERADMIN, PASSADMIN, true, page);
    const homePageEng = new HomePage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

    // Check for Total Shipped Product Chart on English page
    await expect(page.locator(ENGLISH.FLATCHART)).toBeVisible({ timeout: 100000 });
    
    // Change page to French
    await homePageEng.changeLanguage();
    const homePageFr = new HomePage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

    // Check for Total Shipped Product Chart on French page
    await expect(page.locator(FRENCH.FLATCHART)).toBeVisible({ timeout: 100000 });

})


test('@SMS-2238 - Jurisdiction/Requestor Dropdown List', async ({page}) => {

    test.slow();

    // Access NESS Portal using a user has the "Ness Admin" role
    await accessHomePage(USERADMIN, PASSADMIN, true, page);
    const homePageEng = new HomePage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    
    // Run test in English
    await test2238Eng(page, homePageEng);
    
    // Change to French page
    await homePageEng.changeLanguage();
    const homePageFr = new HomePage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

    // Run test in French
    await test2238Fr(page, homePageFr);

});


test('@SMS-2239 - right section of home page', async ({page}) =>{

    test.slow();
    
    // 1. Access NESS Portal
    await accessHomePage(USERADMIN, PASSADMIN, true, page);
    const homePageEng = new HomePage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

    // Run test in English
    await Test2239Eng(page, homePageEng);

    // Change to French page
    await homePageEng.changeLanguage();
    const homePageFr = new HomePage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    
    // Run test in French
    await Test2239Fr(page, homePageFr);

})

  
