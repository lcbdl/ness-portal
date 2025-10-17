import { expect, Page } from "@playwright/test";
import { NESSLogin, TIMEOUT_LONG } from "./common";
import { ENGLISH, FRENCH, ProductShippedPage } from "../pages";

export async function accessProductShipped(username: string, password: string, inEnglish: boolean, page: Page){
    if ('LOCAL' === process.env.ENV) {
        if (inEnglish) {
            await page.goto(process.env.SERVER_URL + 'product-shipped', { timeout: 300000 });
        } else {
            await page.goto(process.env.SERVER_URL + 'produit-expedie', { timeout: 300000 });
        }
    }
    else {
        await page.goto(process.env.SERVER_URL + 'product-shipped', { timeout: 300000 });
        await NESSLogin(username, password, inEnglish, page);
    }
}

export async function clearAllFilter(page: Page, filterButtonName: string) {
	const clearAllFilter = page.getByRole('button', { name: filterButtonName });
	await expect(clearAllFilter).toBeVisible({ timeout: TIMEOUT_LONG });

	const responsePromise = page.waitForResponse(resp => resp.url().includes('dashboard?searchBy') && resp.status() === 200);
	await clearAllFilter.click();
	const response = await responsePromise;
	const recordsTotal = (await response.json()).recordsTotal;

	await expect(clearAllFilter).toBeHidden({ timeout: TIMEOUT_LONG });
	const statusText = page.getByRole('status');
	const statusBefore = await (statusText.textContent());
	const totalNumOfRecords = parseInt(statusBefore!.split(' ')[5])
	expect(recordsTotal).toEqual(totalNumOfRecords);
	return totalNumOfRecords;
}

// Product Shipped Page Tests

export async function testLoadProductShipPageEng(page: Page, productShippedPage: ProductShippedPage) {

	// Check that information is displayed
	await expect(page.getByRole('heading', { name: ENGLISH.PRODUCT_SHIPPED })).toBeVisible({ timeout: 10000 });

	const totalRecords = await clearAllFilter(page, ENGLISH.CLEAR_ALL_FILTER);

	await expect(page.getByRole('cell', { name: ENGLISH.LOADING_TABLE_DATA })).toBeHidden({ timeout: 30000 });
}

export async function testLoadProductShipPageFr(page: Page, productShippedPage: ProductShippedPage) {

	// Check that information is displayed
	await expect(page.getByRole('heading', { name: FRENCH.PRODUCT_SHIPPED })).toBeVisible({ timeout: 10000 });

	const totalRecords = await clearAllFilter(page, FRENCH.CLEAR_ALL_FILTER);

	await expect(page.getByRole('cell', { name: FRENCH.LOADING_TABLE_DATA })).toBeHidden({ timeout: 30000 });
}