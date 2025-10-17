import { test } from '@playwright/test';

import {
    ActiveStopShipmentsPage,
    ENGLISH,
    FRENCH,
    PASS,
    USER,
} from '../pages/index.ts';

import {
    Test2425Eng,
    Test2425Fr,
    Test2426Eng,
    Test2426Fr,
    Test2427Eng,
    Test2427Fr,
    Test2428Eng,
    Test2428Fr,
    Test2429Eng,
    Test2429Fr,
    Test2430Eng,
    Test2430Fr,
    accessStopShipments
} from './active-stop-shipments.helper.ts';
import { TIMEOUT_LONG } from './common.ts';


test('@SMS-2425 - Request Status filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessStopShipments(USER, PASS, true, page);
    const activeStopShipmentsPageEng = new ActiveStopShipmentsPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: 30000 });
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageEng.changeJurisdictionToAlberta();
    await activeStopShipmentsPageEng.clearFilters();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in English
    await Test2425Eng(page, activeStopShipmentsPageEng);

    // Change page to French
    await activeStopShipmentsPageEng.changeLanguage();
    const activeStopShipmentsPageFr = new ActiveStopShipmentsPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageFr.changeJurisdictionToAlberta();
    await activeStopShipmentsPageFr.clearFilters();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in French
    await Test2425Fr(page, activeStopShipmentsPageFr);

});


test('@SMS-2426 - Product Type filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessStopShipments(USER, PASS, true, page);
    const activeStopShipmentsPageEng = new ActiveStopShipmentsPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: 30000 });
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageEng.changeJurisdictionToAlberta();
    await activeStopShipmentsPageEng.clearFilters();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in English
    await Test2426Eng(page, activeStopShipmentsPageEng);

    // Change page to French
    await activeStopShipmentsPageEng.changeLanguage();
    const activeStopShipmentsPageFr = new ActiveStopShipmentsPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageFr.changeJurisdictionToAlberta();
    await activeStopShipmentsPageFr.clearFilters();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in French
    await Test2426Fr(page, activeStopShipmentsPageFr);

});


test('@SMS-2427 - Category filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessStopShipments(USER, PASS, true, page);
    const activeStopShipmentsPageEng = new ActiveStopShipmentsPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: 30000 });
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageEng.changeJurisdictionToAlberta();
    await activeStopShipmentsPageEng.clearFilters();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in English
    await Test2427Eng(page, activeStopShipmentsPageEng);

    // Change page to French
    await activeStopShipmentsPageEng.changeLanguage();
    const activeStopShipmentsPageFr = new ActiveStopShipmentsPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageFr.changeJurisdictionToAlberta();
    await activeStopShipmentsPageFr.clearFilters();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in French
    await Test2427Fr(page, activeStopShipmentsPageFr);

});


test('@SMS-2428 - Size filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessStopShipments(USER, PASS, true, page);
    const activeStopShipmentsPageEng = new ActiveStopShipmentsPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: 30000 });
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageEng.changeJurisdictionToAlberta();
    await activeStopShipmentsPageEng.clearFilters();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in English
    await Test2428Eng(page, activeStopShipmentsPageEng);

    // Change page to French
    await activeStopShipmentsPageEng.changeLanguage();
    const activeStopShipmentsPageFr = new ActiveStopShipmentsPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageFr.changeJurisdictionToAlberta();
    await activeStopShipmentsPageFr.clearFilters();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in French
    await Test2428Fr(page, activeStopShipmentsPageFr);

});


test('@SMS-2429 - Supplier filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessStopShipments(USER, PASS, true, page);
    const activeStopShipmentsPageEng = new ActiveStopShipmentsPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: 30000 });
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageEng.changeJurisdictionToAlberta();
    await activeStopShipmentsPageEng.clearFilters();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in English
    await Test2429Eng(page, activeStopShipmentsPageEng);

    // Change page to French
    await activeStopShipmentsPageEng.changeLanguage();
    const activeStopShipmentsPageFr = new ActiveStopShipmentsPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageFr.changeJurisdictionToAlberta();
    await activeStopShipmentsPageFr.clearFilters();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in French
    await Test2429Fr(page, activeStopShipmentsPageFr);

});


test('@SMS-2430 - Date filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessStopShipments(USER, PASS, true, page);
    const activeStopShipmentsPageEng = new ActiveStopShipmentsPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: 30000 });
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageEng.changeJurisdictionToAlberta();
    await activeStopShipmentsPageEng.clearFilters();
    await page.waitForSelector(ENGLISH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in English
    await Test2430Eng(page, activeStopShipmentsPageEng);

    // Change page to French
    await activeStopShipmentsPageEng.changeLanguage();
    const activeStopShipmentsPageFr = new ActiveStopShipmentsPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.STOPSHIPMENTSINFO, { timeout: TIMEOUT_LONG });

    // Change jurisdiction to Alberta and clear filters
    await activeStopShipmentsPageFr.changeJurisdictionToAlberta();
    await activeStopShipmentsPageFr.clearFilters();
    await page.waitForSelector(FRENCH.STOPSHIPMENTSTABLE, { timeout: TIMEOUT_LONG });

    // Run test in French
    await Test2430Fr(page, activeStopShipmentsPageFr);

});
