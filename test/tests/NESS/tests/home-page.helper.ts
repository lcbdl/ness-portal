import {
    ENGLISH,
    FRENCH,
    HomePage,
    PASSADMIN,
    USERADMIN
} from "../pages/index";

import { expect, Page } from '@playwright/test';
import { NESSLogin, TIMEOUT_LONG, TIMEOUT_SHORT } from "./common";

export async function accessHomePage(username, password, inEnglish, page){
    if ('LOCAL' === process.env.ENV) {
        if (inEnglish) {
            await page.goto(process.env.SERVER_URL, { timeout: 300000 });
        } else {
            await page.goto(process.env.SERVER_URL + '?lang=fre', { timeout: 300000 });
        }
    }
    else {
        await page.goto(process.env.SERVER_URL, { timeout: 300000 });
        await NESSLogin(username, password, inEnglish, page);
    }
}

export async function testSignOutEng(page: Page){

    await accessHomePage(USERADMIN, PASSADMIN, true, page);

    const homePage = new HomePage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await expect(page.getByText("NESS Portal:")).toBeVisible({timeout: TIMEOUT_LONG});
    await homePage.signOut();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
}

export async function testSignOutFr(page){

    await accessHomePage(USERADMIN, PASSADMIN, false, page);

    const homePage = new HomePage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await expect(page.getByText("Portail de la RNSU:")).toBeVisible({timeout: TIMEOUT_LONG});
    await homePage.signOut();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
}


export async function test2236Eng(page: Page, homePage: HomePage){

    // select gloves in product filter
    await homePage.openProductTypeDropdown();
    await homePage.changeProductTypeToGloves();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_SHORT });
    await expect(page.getByText("NESS Portal:")).toBeVisible({timeout: TIMEOUT_LONG});
    await expect(page.getByRole('cell', { name: ENGLISH.GLOVES })).toBeVisible({ timeout: TIMEOUT_SHORT });

    // ensure there is only one row (correctly filtered)
    const totalRows = page.locator(ENGLISH.TOTALSHIPPEDTABLE);
    await expect(totalRows).toHaveCount(1);

}

export async function test2236Fr(page: Page, homePage: HomePage){

    // select gloves in product filter
    await homePage.openProductTypeDropdown();
    await homePage.changeProductTypeToGloves();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_SHORT });
    await expect(page.getByText("Portail de la RNSU:")).toBeVisible({timeout: TIMEOUT_LONG});
    await expect(page.getByRole('cell', { name: FRENCH.GLOVES })).toBeVisible({ timeout: TIMEOUT_SHORT });

    // ensure there is only one row (correctly filtered)
    const totalRows = page.locator(FRENCH.TOTALSHIPPEDTABLE);
    await expect(totalRows).toHaveCount(1);
    
}


export async function test2238Eng(page: Page, homePage: HomePage){

    const jurisdictionListEng = [ 
        ENGLISH.ALBERTA, ENGLISH.BRITISHCOLUMBIA, ENGLISH.CAF, ENGLISH.CORRECTIONALSERVICESCANADA,
        ENGLISH.DND, ENGLISH.ISC, ENGLISH.MANITOBA, ENGLISH.NEWBRUNSWICK, ENGLISH.NEWFOUNDLANDANDLABRADOR,
        ENGLISH.NORTHWESTTERRITORIES, ENGLISH.NOVASCOTIA, ENGLISH.NUNAVUT, ENGLISH.ONTARIO, ENGLISH.PRINCEEDWARDISLAND,
        ENGLISH.QUEBEC, ENGLISH.SASKATCHEWAN, ENGLISH.YUKON 
    ];
    await expect(page.getByText("NESS Portal:")).toBeVisible({timeout: TIMEOUT_LONG});
    await homePage.openJurisdictionDropdown();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.screenshot();
    await expect((await page.locator('#requestorsList li').all()).length).toEqual(jurisdictionListEng.length)

}

export async function test2238Fr(page:Page , homePage: HomePage){

    const jurisdictionListFr = [ 
        FRENCH.ALBERTA, FRENCH.BRITISHCOLUMBIA, FRENCH.CAF, FRENCH.CORRECTIONALSERVICESCANADA,
        FRENCH.DND, FRENCH.ISC, FRENCH.MANITOBA, FRENCH.NEWBRUNSWICK, FRENCH.NEWFOUNDLANDANDLABRADOR,
        FRENCH.NORTHWESTTERRITORIES, FRENCH.NOVASCOTIA, FRENCH.NUNAVUT, FRENCH.ONTARIO, FRENCH.PRINCEEDWARDISLAND,
        FRENCH.QUEBEC, FRENCH.SASKATCHEWAN, FRENCH.YUKON 
    ];
    await expect(page.getByText("Portail de la RNSU:")).toBeVisible({timeout: TIMEOUT_LONG});
    await homePage.openJurisdictionDropdown();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.screenshot();
    await expect((await page.locator('#requestorsList li').all()).length).toEqual(jurisdictionListFr.length)

}

export async function Test2239Eng(page: Page, homePage: HomePage){

    await expect(page.getByRole('heading', { name: ENGLISH.TOTALSHIPPEDPRODUCT })).toBeVisible({timeout: 100000});
    await expect(page.getByRole('heading', { name: ENGLISH.ANNOUNCEMENTS })).toBeVisible({timeout: TIMEOUT_SHORT});
    await expect(page.getByText("NESS Portal:")).toBeVisible({timeout: TIMEOUT_LONG});

    // Access pages
    await homePage.viewAllShipments();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await expect(page.getByRole('heading', { name: ENGLISH.PRODUCT_SHIPPED })).toBeVisible({timeout: TIMEOUT_SHORT});
    await page.goBack();

    await homePage.viewAllocationPlan();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await expect(page.getByRole('heading', { name: ENGLISH.ALLOCATIONPLAN })).toBeVisible({timeout: TIMEOUT_SHORT});
    await page.goBack();

    await homePage.viewActiveStopShipments();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await expect(page.getByRole('heading', { name: ENGLISH.ACTIVESTOPSHIPMENTS })).toBeVisible({timeout: TIMEOUT_SHORT});
    await page.goBack();

}

export async function Test2239Fr(page, homePage){

    await expect(page.getByRole('heading', { name: FRENCH.TOTALSHIPPEDPRODUCT })).toBeVisible({timeout: 100000});
    await expect(page.getByRole('heading', { name: FRENCH.ANNOUNCEMENTS })).toBeVisible({timeout: TIMEOUT_SHORT});
    await expect(page.getByText("Portail de la RNSU:")).toBeVisible({timeout: TIMEOUT_LONG});

    // Access pages
    await homePage.viewAllShipments();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await expect(page.getByRole('heading', { name: FRENCH.PRODUCT_SHIPPED })).toBeVisible({timeout: TIMEOUT_SHORT});
    await page.goBack();

    await homePage.viewAllocationPlan();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await expect(page.getByRole('heading', { name: FRENCH.ALLOCATIONPLAN })).toBeVisible({timeout: TIMEOUT_SHORT});
    await page.goBack();

    await homePage.viewActiveStopShipments();
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await expect(page.getByRole('heading', { name: FRENCH.ACTIVESTOPSHIPMENTS })).toBeVisible({timeout: TIMEOUT_SHORT});
    await page.goBack();

}