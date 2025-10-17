import { test } from '@playwright/test';

import {
	PASSADMIN,
	ResponseHubPage,
	USERADMIN
} from '../pages/index.ts';

import {
	accessResponseHub,
	Test2273Eng, Test2273Fr,
	Test2274Eng, Test2274Fr,
	Test2278Eng, Test2278Fr,
	Test2284Eng, Test2284Fr,
	Test2285Eng, Test2285Fr,
} from './response-hub.helper.ts';
import { TIMEOUT_LONG } from './common.ts';

const short = 1000;
const medium = 2000;
//const long = 5000;

test('@SMS-2273EN - Active events filter', async ({page}) =>{

	test.slow();

	// Access Response Hub
	await accessResponseHub(USERADMIN, PASSADMIN, true, page);
	const responseHubPageEng = new ResponseHubPage(page, true);
	await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

	// Run test in English
	await Test2273Eng(page, responseHubPageEng);
	
	// Change to French page
	//await responseHubPageEng.changeLanguage();
	
	//await page.waitForLoadState('domcontentloaded', { timeout: 100000 });
	//const responseHubPageFr = new ResponseHubPage(page, false);
	// Run test in French
	//await Test2273Fr(page, responseHubPageFr);

});

test('@SMS-2273FR - Active events filter', async ({page}) =>{

	test.slow();

	// Access Response Hub
	await accessResponseHub(USERADMIN, PASSADMIN, false, page);
	const responseHubPage = new ResponseHubPage(page, false);
	await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });
	await Test2273Fr(page, responseHubPage);
	
});

test('@SMS-2274 - Upload and delete a file', async ({page}) => {

	test.setTimeout(500000);

	// Access NESS Portal
	await accessResponseHub(USERADMIN, PASSADMIN, true, page);
	const responseHubPageEng = new ResponseHubPage(page, true);
	await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

	// Run test in English
	await Test2274Eng(page, responseHubPageEng);

	// Change to French page
	await responseHubPageEng.changeLanguage();
	const responseHubPageFr = new ResponseHubPage(page, false);
	await page.waitForLoadState('domcontentloaded', { timeout: 100000 });

	// Run test in French
	await Test2274Fr(page, responseHubPageFr);


});

// NOT FINISHED
test('@SMS-2278 - Create new calendar event', async ({page}) => {

	test.setTimeout(300000);

	// Access Response Hub
	await accessResponseHub(USERADMIN, PASSADMIN, true, page);
	const responseHubPageEng = new ResponseHubPage(page, true);
	await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

	// Run test in English
	await Test2278Eng(page, responseHubPageEng);

	// Change to French page
	await responseHubPageEng.changeLanguage();
	const responseHubPageFr = new ResponseHubPage(page, false);
	await page.waitForLoadState('domcontentloaded', { timeout: 100000 });

	// Run test in French
	await Test2278Fr(page, responseHubPageFr);

})

test('@SMS-2284 - Archived events filter', async ({page}) => {

	test.slow();

	// Access Response Hub
	await accessResponseHub(USERADMIN, PASSADMIN, true, page);
	const responseHubPageEng = new ResponseHubPage(page, true);
	await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

	// Run test in English
	await Test2284Eng(page, responseHubPageEng);

	// Change to French page
	await responseHubPageEng.changeLanguage();
	const responseHubPageFr = new ResponseHubPage(page, false);
	await page.waitForLoadState('domcontentloaded', { timeout: 100000 });

	// Run test in French
	await Test2284Fr(page, responseHubPageFr);

})

test('@SMS-2285 - Member directory', async ({page}) => {

	test.slow();

	// Access Response Hub
	await accessResponseHub(USERADMIN, PASSADMIN, true, page);
	const responseHubPageEng = new ResponseHubPage(page, true);
	await page.waitForLoadState("domcontentloaded", { timeout: TIMEOUT_LONG });

	// Run test in English
	await Test2285Eng(page, responseHubPageEng);

	await responseHubPageEng.changeLanguage();
	const responseHubPageFr = new ResponseHubPage(page, false);
	await Test2285Fr(page, responseHubPageFr);

})




