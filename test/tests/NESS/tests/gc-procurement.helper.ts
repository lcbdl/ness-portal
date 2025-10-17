import { expect } from "@playwright/test";
import { ENGLISH, FRENCH } from "../pages";
import { NESSLogin, TIMEOUT_LONG } from "./common";

export async function accessGCProcurement(username, password, inEnglish, page){
    if ('LOCAL' === process.env.ENV) {
        if (inEnglish) {
            await page.goto(process.env.SERVER_URL + 'future-expected-shipments', { timeout: 300000 });
        } else {
            await page.goto(process.env.SERVER_URL + 'approvisionnement-du-gc', { timeout: 300000 });
        }
    }
    else {
        await page.goto(process.env.SERVER_URL + 'future-expected-shipments', { timeout: 300000 });
        await NESSLogin(username, password, inEnglish, page);
    }
}



export async function Test2407Eng(page, gcProcurementPage){

    // Filter Shipment Status
    await gcProcurementPage.filterShipmentStatus();
    await page.waitForSelector(ENGLISH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}

export async function Test2407Fr(page, gcProcurementPage){

    // Filter Shipment Status
    await gcProcurementPage.filterShipmentStatus();
    await page.waitForSelector(FRENCH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}


export async function Test2408Eng(page, gcProcurementPage){

    // Filter Product Type
    await gcProcurementPage.filterProductType();
    await page.waitForSelector(ENGLISH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}

export async function Test2408Fr(page, gcProcurementPage){

    // Filter Product Type
    await gcProcurementPage.filterProductType();
    await page.waitForSelector(FRENCH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}


export async function Test2409Eng(page, gcProcurementPage){

    // Filter Category
    await gcProcurementPage.filterCategory();
    await page.waitForSelector(ENGLISH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}

export async function Test2409Fr(page, gcProcurementPage){

    // Filter Category
    await gcProcurementPage.filterCategory();
    await page.waitForSelector(FRENCH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}


export async function Test2410Eng(page, gcProcurementPage){

    // Filter Size
    await gcProcurementPage.filterSize();
    await page.waitForSelector(ENGLISH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}

export async function Test2410Fr(page, gcProcurementPage){

    // Filter Size
    await gcProcurementPage.filterSize();
    await page.waitForSelector(FRENCH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}


export async function Test2411Eng(page, gcProcurementPage){

    // Filter Supplier
    await gcProcurementPage.filterSupplier();
    await page.waitForSelector(ENGLISH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}

export async function Test2411Fr(page, gcProcurementPage){

    // Filter Supplier
    await gcProcurementPage.filterSupplier();
    await page.waitForSelector(FRENCH.PROCUREMENTTABLE, { timeout: TIMEOUT_LONG });

    // Check table was filtered
    // await expect(page.getByRole('cell', { name: '', exact: true }).first()).toBeVisible({ timeout: 100000 });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PROCUREMENTINFO).innerText()).split(' ')[5]);
    const actualNumEntries = await page.locator('table tbody tr').count();

    await expect(actualNumEntries).toEqual(expectedNumEntries);

}
