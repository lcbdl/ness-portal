import { test } from '@playwright/test';

import {
    AllocationPlanPage,
    ENGLISH,
    FRENCH,
    PASSADMIN,
    USERADMIN
} from '../pages/index.ts';

import {
    test2377Eng,
    test2377Fr,
    test2379Eng,
    test2379Fr,
    test2381Eng,
    test2381Fr,
    test2382Eng,
    test2382Fr,
    test2383Eng,
    test2383Fr,
    accessAllocationPlan
} from './allocation-plan.helper.ts';
import { TIMEOUT_LONG } from './common.ts';


test('@SMS-2377 - Allocation status filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessAllocationPlan(USERADMIN, PASSADMIN, true, page);
    const allocationPlanPageEng = new AllocationPlanPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(ENGLISH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });

    // Run test in English
    await test2377Eng(page, allocationPlanPageEng);

    // Change page to French
    await allocationPlanPageEng.changeLanguage();
    const allocationPlanPageFr = new AllocationPlanPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });


    // Run test in French
    await test2377Fr(page, allocationPlanPageFr);

});

test('@SMS-2379 - Model filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessAllocationPlan(USERADMIN, PASSADMIN, true, page);
    const allocationPlanPageEng = new AllocationPlanPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(ENGLISH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });

    // Run test in English
    await test2379Eng(page, allocationPlanPageEng);

    // Change page to French
    await allocationPlanPageEng.changeLanguage();
    const allocationPlanPageFr = new AllocationPlanPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });

    // Run test in French
    await test2379Fr(page, allocationPlanPageFr);

});

test('@SMS-2381 - Category filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessAllocationPlan(USERADMIN, PASSADMIN, true, page);
    const allocationPlanPageEng = new AllocationPlanPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(ENGLISH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });

    // Run test in English
    await test2381Eng(page, allocationPlanPageEng);

    // Change page to French
    await allocationPlanPageEng.changeLanguage();
    const allocationPlanPageFr = new AllocationPlanPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });

    // Run test in French
    await test2381Fr(page, allocationPlanPageFr);

});

test('@SMS-2382 - Size filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessAllocationPlan(USERADMIN, PASSADMIN, true, page);
    const allocationPlanPageEng = new AllocationPlanPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(ENGLISH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });

    // Run test in English
    await test2382Eng(page, allocationPlanPageEng);

    // Change page to French
    await allocationPlanPageEng.changeLanguage();
    const allocationPlanPageFr = new AllocationPlanPage(page, false);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(FRENCH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });

    // Run test in French
    await test2382Fr(page, allocationPlanPageFr);

});

test('@SMS-2383 - Supplier filter', async ({page}) => {

    test.slow();

    // Access NESS Portal
    await accessAllocationPlan(USERADMIN, PASSADMIN, true, page);
    const allocationPlanPageEng = new AllocationPlanPage(page, true);
    await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    await page.waitForSelector(ENGLISH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });

    // Run test in English
    await test2383Eng(page, allocationPlanPageEng);

    // Do not test French for now because there is no French Supplier.
    // Change page to French 
    // await allocationPlanPageEng.changeLanguage();
    // const allocationPlanPageFr = new AllocationPlanPage(page, false);
    // await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
    // await page.waitForSelector(FRENCH.PRODUCTALLOCATEDINFO, { timeout: TIMEOUT_LONG });

    // // Run test in French
    // await test2383Fr(page, allocationPlanPageFr);

});