import { expect, Page, test } from '@playwright/test';

import {
	ENGLISH,
	FRENCH,
	PASSADMIN,
	ProductShippedPage,
	USERADMIN
} from '../pages/index.ts';

import {
	accessProductShipped,
	clearAllFilter,
	testLoadProductShipPageEng,
	testLoadProductShipPageFr,
} from './product-shipped.helper.ts';

test('Test Load Product Shipped Page', async ({ page }) => {
	test.slow();

	// Access Product Shipped Page
	await accessProductShipped(USERADMIN, PASSADMIN, true, page);
	const productShippedPageEng = new ProductShippedPage(page, true);
	await page.waitForLoadState("domcontentloaded", { timeout: 10000 });

	// Run test in English
	await testLoadProductShipPageEng(page, productShippedPageEng);

	// Change to French page
	await productShippedPageEng.changeLanguage();
	const productShippedPageFr = new ProductShippedPage(page, false);
	await page.waitForLoadState('domcontentloaded', { timeout: 10000 });

	// Run test in French
	await testLoadProductShipPageFr(page, productShippedPageFr);
});

test('Test table filters', async ({ page }) => {
	test.slow();

	// Access Product Shipped Page
	await accessProductShipped(USERADMIN, PASSADMIN, true, page);
	const productShippedPageEng = new ProductShippedPage(page, true);
	await page.waitForLoadState("domcontentloaded", { timeout: 10000 });

	// Clear all filters
	const recordsTotal = await clearAllFilter(page, ENGLISH.CLEAR_ALL_FILTER);

	// Filter by Product Type
	const responsePromise2 = page.waitForResponse(resp => resp.url().includes('dashboard?searchBy=&filters=productType=%20Gloves') && resp.status() === 200);
	const productTypeFilter = page.locator('#table-filter').getByLabel('Product Type');
	await productTypeFilter.selectOption({ label: "Gloves" });
	const response2 = await responsePromise2;
	const recordsTotalFilteredByProductType = (await response2.json()).recordsTotal;
	expect(recordsTotalFilteredByProductType).toBeLessThan(recordsTotal);

	// Clear all filters
	await clearAllFilter(page, ENGLISH.CLEAR_ALL_FILTER);

	// Filter by Category
	const responsePromise3 = page.waitForResponse(resp => resp.url().includes('category=%20Face%20Shields') && resp.status() === 200);
	const categoryFilter = page.locator('#table-filter').getByLabel('Category');
	await categoryFilter.selectOption({ label: "Face Shields" });
	const response3 = await responsePromise3;
	const recordsTotalFilteredByCategory = (await response3.json()).recordsTotal;
	expect(recordsTotalFilteredByCategory).toBeLessThan(recordsTotal);

	// Clear all filters
	await clearAllFilter(page, ENGLISH.CLEAR_ALL_FILTER);

	// Filter by Size
	const responsePromise4 = page.waitForResponse(resp => resp.url().includes('size=%20L') && resp.status() === 200);
	const sizeFilter = page.locator('#table-filter').getByLabel('Size');
	await sizeFilter.selectOption({ label: "L" });
	const response4 = await responsePromise4;
	const recordsTotalFilteredBySize = (await response4.json()).recordsTotal;
	expect(recordsTotalFilteredBySize).toBeLessThan(recordsTotal);

	// Filter by Quality
	const responsePromise5 = page.waitForResponse(resp => resp.url().includes('quality=%20Lev%201') && resp.status() === 200);
	const qualityFilter = page.locator('#table-filter').getByLabel('Quality');
	await qualityFilter.selectOption({ label: "Lev 1" });
	const response5 = await responsePromise5;
	const recordsTotalFilteredByQuality = (await response5.json()).recordsTotal;
	expect(recordsTotalFilteredByQuality).toBeLessThan(recordsTotal);

	// Clear all filters
	await clearAllFilter(page, ENGLISH.CLEAR_ALL_FILTER);

	// Filter by Supplier
	const responsePromise6 = page.waitForResponse(resp => resp.url().includes('supplier=%20PRIMED') && resp.status() === 200);
	const supplierFilter = page.locator('#table-filter').getByLabel('Supplier');
	await supplierFilter.selectOption({ label: "PRIMED" });
	const response6 = await responsePromise6;
	const recordsTotalFilteredBySupplier = (await response6.json()).recordsTotal;
	expect(recordsTotalFilteredBySupplier).toBeLessThan(recordsTotal);
})

test('Download filtered data', async ({ page }) => {
	test.slow();

	// Access Product Shipped Page
	await accessProductShipped(USERADMIN, PASSADMIN, true, page);
	const productShippedPageEng = new ProductShippedPage(page, true);
	await page.waitForLoadState("domcontentloaded", { timeout: 10000 });

	// Clear all filters
	const recordsTotal = await clearAllFilter(page, ENGLISH.CLEAR_ALL_FILTER);

	// Filter by Product Type
	const responsePromise2 = page.waitForResponse(resp => resp.url().includes('dashboard?searchBy=&filters=productType=%20Gloves') && resp.status() === 200);
	const productTypeFilter = page.locator('#table-filter').getByLabel('Product Type');
	await productTypeFilter.selectOption({ label: "Gloves" });
	const response2 = await responsePromise2;
	const recordsTotalFilteredByProductType = (await response2.json()).recordsTotal;
	expect(recordsTotalFilteredByProductType).toBeLessThan(recordsTotal);

	const downloadPromise = page.waitForEvent('download');
	await page.getByText('Download filtered data (.xlsx)').click();
	const download = await downloadPromise;

	// Wait for the download process to complete and save the downloaded file somewhere.
	await download.saveAs('test-results/' + download.suggestedFilename());
});

test('Download full data', async ({ page }) => {
	test.slow();

	// Access Product Shipped Page
	await accessProductShipped(USERADMIN, PASSADMIN, true, page);
	const productShippedPageEng = new ProductShippedPage(page, true);
	await page.waitForLoadState("domcontentloaded", { timeout: 10000 });

	// Clear all filters
	const recordsTotal = await clearAllFilter(page, ENGLISH.CLEAR_ALL_FILTER);

	const downloadPromise = page.waitForEvent('download');
	await page.getByText('Download full data (.xlsx)').click();
	const download = await downloadPromise;

	// Wait for the download process to complete and save the downloaded file somewhere.
	await download.saveAs('test-results/' + download.suggestedFilename());
});
