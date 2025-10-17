import { expect, Page } from "@playwright/test";
import { AllocationPlanPage, ENGLISH, FRENCH } from "../pages";
import { NESSLogin, TIMEOUT_LONG } from "./common";

export async function accessAllocationPlan(username, password, inEnglish, page){
    if ('LOCAL' === process.env.ENV) {
        if (inEnglish) {
            await page.goto(process.env.SERVER_URL + 'current-allocations', { timeout: 300000 });
        } else {
            await page.goto(process.env.SERVER_URL + 'plan-dattribution', { timeout: 300000 });
        }
    }
    else {
        await page.goto(process.env.SERVER_URL + 'current-allocations', { timeout: 300000 });
        await NESSLogin(username, password, inEnglish, page);
    }
}

export async function test2377Eng(page: Page, allocationPlanPage: AllocationPlanPage){

    const responsePromise = page.waitForResponse(resp => resp.url().includes('status=%20Newly%20Added') && resp.status() === 200);
	// Filter Allocation Status to Recently Added
    await allocationPlanPage.filterAllocationStatusToNewlyAdded();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(ENGLISH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    await expect(actualNumEntries).toEqual(expectedNumEntries);
}

export async function test2377Fr(page: Page, allocationPlanPage: AllocationPlanPage){
    const responsePromise = page.waitForResponse(resp => resp.url().includes('status=%20Ajout%C3%A9%20r%C3%A9cemment') && resp.status() === 200);
    // Filter Allocation Status to Recently Added
    await allocationPlanPage.filterAllocationStatusToNewlyAdded();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(FRENCH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    await expect(actualNumEntries).toEqual(expectedNumEntries);
}


export async function test2379Eng(page:Page, allocationPlanPage: AllocationPlanPage){

    const responsePromise = page.waitForResponse(resp => resp.url().includes('model=%20CANADIAN%20SHIELD') && resp.status() === 200);
	// Filter Model to CANADIAN SHIELD
    await allocationPlanPage.filterModelToCanadianShield();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(ENGLISH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    await expect(actualNumEntries).toEqual(expectedNumEntries);
}

export async function test2379Fr(page:Page, allocationPlanPage:AllocationPlanPage){

    const responsePromise = page.waitForResponse(resp => resp.url().includes('model=%20CANADIAN%20SHIELD') && resp.status() === 200);
    // Filter Model to CANADIAN SHIELD
    await allocationPlanPage.filterModelToCanadianShield();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(FRENCH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    
    await expect(actualNumEntries).toEqual(expectedNumEntries);
}


export async function test2381Eng(page: Page, allocationPlanPage: AllocationPlanPage){

    const responsePromise = page.waitForResponse(resp => resp.url().includes('category=%20Face%20Shields') && resp.status() === 200);
    // Filter Category to Face Shields
    await allocationPlanPage.filterCategorytoFaceShields();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(ENGLISH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    
    await expect(actualNumEntries).toEqual(expectedNumEntries);

}

export async function test2381Fr(page: Page, allocationPlanPage: AllocationPlanPage){

    const responsePromise = page.waitForResponse(resp => resp.url().includes('category=%20%C3%89crans%20faciaux') && resp.status() === 200);
    // Filter Category to Face Shields
    await allocationPlanPage.filterCategorytoFaceShields();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(FRENCH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    
    await expect(actualNumEntries).toEqual(expectedNumEntries);

}


export async function test2382Eng(page: Page, allocationPlanPage: AllocationPlanPage){

    const responsePromise = page.waitForResponse(resp => resp.url().includes('size=%20M') && resp.status() === 200);
    // Filter Category to Face Shields
    await allocationPlanPage.filterSizetoM();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(ENGLISH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    
    await expect(actualNumEntries).toEqual(expectedNumEntries);
}

export async function test2382Fr(page: Page, allocationPlanPage: AllocationPlanPage){

    const responsePromise = page.waitForResponse(resp => resp.url().includes('size=%20M') && resp.status() === 200);
    // Filter Size to M
    await allocationPlanPage.filterSizetoM();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(FRENCH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    
    await expect(actualNumEntries).toEqual(expectedNumEntries);
}


export async function test2383Eng(page: Page, allocationPlanPage: AllocationPlanPage){

    const responsePromise = page.waitForResponse(resp => resp.url().includes('supplier=%20SOUTHMEDIC%20INC.') && resp.status() === 200);
    // Filter Supplier to SOUTHMEDIC INC.
    await allocationPlanPage.filterSupplierToSouthMedic();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(ENGLISH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(ENGLISH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    
    await expect(actualNumEntries).toEqual(expectedNumEntries);
}

export async function test2383Fr(page: Page, allocationPlanPage: AllocationPlanPage){

    const responsePromise = page.waitForResponse(resp => resp.url().includes('supplier=%20SOUTHMEDIC%20INC.') && resp.status() === 200);
    // Filter Supplier to SOUTHMEDIC INC.
    await allocationPlanPage.filterSupplierToSouthMedic();
    const response = await responsePromise;
    const actualNumEntries = (await response.json()).recordsTotal;

    await page.waitForSelector(FRENCH.ALLOCATIONTABLE, { timeout: TIMEOUT_LONG });

    // Ensure number of entries is same as expected
    const expectedNumEntries = parseInt((await page.locator(FRENCH.PRODUCTALLOCATEDINFO).innerText()).split(' ')[5]);
    
    await expect(actualNumEntries).toEqual(expectedNumEntries);

}