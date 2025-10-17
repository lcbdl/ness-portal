import { expect } from "@playwright/test";
import { ENGLISH, FRENCH } from "../pages";
import { NESSLogin, TIMEOUT_LONG } from "./common";

export async function accessStopShipments(username, password, inEnglish, page){
    if ('LOCAL' === process.env.ENV) {
        if (inEnglish) {
            await page.goto(process.env.SERVER_URL + 'stop-shipments', { timeout: 300000 });
        } else {
            await page.goto(process.env.SERVER_URL + 'arrets-denvois-actifs', { timeout: 300000 });
        }
    }
    else {
        await page.goto(process.env.SERVER_URL + 'stop-shipments', { timeout: 300000 });
        await NESSLogin(username, password, inEnglish, page);
    }
}

export async function Test2425Eng(page, stopShipmentsPage){

    // Filter Request Status
    await stopShipmentsPage.filterRequestStatusToActive();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('record 1. Value: ' + ENGLISH.ACTIVE)).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}

export async function Test2425Fr(page, stopShipmentsPage){

    // Filter Request Status
    await stopShipmentsPage.filterRequestStatusToActive();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('enregistrement 1. Valeur: ' + FRENCH.ACTIVE)).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}


export async function Test2426Eng(page, stopShipmentsPage){

    // Filter Product Type
    await stopShipmentsPage.filterProductTypeToGloves();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('record 1. Value: ' + ENGLISH.GLOVES + '.')).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}

export async function Test2426Fr(page, stopShipmentsPage){

    // Filter Product Types
    await stopShipmentsPage.filterProductTypeToGloves();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('enregistrement 1. Valeur: ' + FRENCH.GLOVES + '.')).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}


export async function Test2427Eng(page, stopShipmentsPage){

    // Filter Category
    await stopShipmentsPage.filterCategoryToGowns();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('record 1. Value: ' + ENGLISH.DISPOSABLEGOWNS + '.')).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}

export async function Test2427Fr(page, stopShipmentsPage){

    // Filter Category
    await stopShipmentsPage.filterCategoryToGowns();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('enregistrement 1. Valeur: ' + FRENCH.DISPOSABLEGOWNS + '.')).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}


export async function Test2428Eng(page, stopShipmentsPage){

    // Filter Size
    await stopShipmentsPage.filterSizeToAll();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('record 1. Value: ' + ENGLISH.ALL + '.').first()).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}

export async function Test2428Fr(page, stopShipmentsPage){

    // Filter Size
    await stopShipmentsPage.filterSizeToAll();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('enregistrement 1. Valeur: ' + FRENCH.ALL + '.').first()).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}


export async function Test2429Eng(page, stopShipmentsPage){

    // Filter Supplier
    await stopShipmentsPage.filterSupplierToAll();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('record 1. Value: ' + ENGLISH.ALL + '.').nth(2)).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}

export async function Test2429Fr(page, stopShipmentsPage){

    // Filter Supplier
    await stopShipmentsPage.filterSupplierToAll();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByLabel('enregistrement 1. Valeur: ' + FRENCH.ALL + '.').nth(2)).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}


export async function Test2430Eng(page, stopShipmentsPage){

    // Filter Supplier
    await stopShipmentsPage.filterDateToLastMonth();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByRole('cell', { name: ENGLISH.NODATAAVAILABLE})).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = 0;

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}

export async function Test2430Fr(page, stopShipmentsPage){

    // Filter Supplier
    await stopShipmentsPage.filterDateToLastMonth();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    await expect(page.getByRole('cell', { name: FRENCH.NODATAAVAILABLE})).toBeVisible({ timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.STOPSHIPMENTSINFO).innerText()).split(' ')[5]);
    const actualNumEntries = 0;

    await expect(actualNumEntries).toEqual(expectedNumEntries);
    
}