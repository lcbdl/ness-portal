import { expect } from "@playwright/test";
import { ENGLISH, FRENCH } from "../pages";
import { NESSLogin, TIMEOUT_LONG, TIMEOUT_MEDIUM, TIMEOUT_SHORT } from "./common";

export async function accessResponseHub(username, password, inEnglish, page){
    if ('LOCAL' === process.env.ENV) {
        if (inEnglish) {
            await page.goto(process.env.SERVER_URL + 'responseHub', { timeout: 300000 });
        } else {
            await page.goto(process.env.SERVER_URL + 'hub-de-reponse', { timeout: 300000 });
        }
    }
    else {
        await page.goto(process.env.SERVER_URL + 'responseHub', { timeout: 300000 });
        await NESSLogin(username, password, inEnglish, page);
    }
}

// Response Hub Page Tests

export async function Test2273Eng(page, responseHubPage){

    // Check that active events are displayed
	await expect(page.getByText(ENGLISH.ACTIVEEVENTS)).toBeVisible( {timeout: 100000 });
    const waitforClickPromise= page.waitForResponse(resp=>resp.url().includes("responseHub/eventFolders/status"));
    await page.locator("#toggleEventView").click();
    await waitforClickPromise;
	const firstId=await responseHubPage.firstFilter();
	//await page.waitForLoadState('domcontentloaded', { timeout: TIMEOUT_MEDIUM });
    const eventFolderId='#'+firstId;    
    const responsePromise=page.waitForResponse(resp=>resp.url().includes('responseHub/eventFolders/summaryField'));
    
    await page.locator(eventFolderId).click();
    const response=await responsePromise;
    const json=await response.json();
    const expectedNumFiles=json[0].totalCount;
    const eventId=firstId.substring(firstId.indexOf("_"));
    // Check that number of files is correct
    let locatorId="#filesSummaryField"+eventId;
    
	const actualNumFiles = parseInt((await page.locator(locatorId,{exact: true}).innerText({ timeout: TIMEOUT_MEDIUM })).split(' ')[0]);
    await expect(actualNumFiles).toEqual(expectedNumFiles);

}

export async function Test2273Fr(page, responseHubPage){

    // Check that active events are displayed
	await expect(page.getByText(FRENCH.ACTIVEEVENTS)).toBeVisible( {timeout: 100000 });
    const waitforClickPromise= page.waitForResponse(resp=>resp.url().includes("responseHub/eventFolders/status"));
    await page.locator("#toggleEventView").click();
    await waitforClickPromise;

    const firstId=await responseHubPage.firstFilter();
	//await page.waitForLoadState('domcontentloaded', { timeout: TIMEOUT_MEDIUM });
    const eventFolderId='#'+firstId;    
    const responsePromise=page.waitForResponse(resp=>resp.url().includes('responseHub/eventFolders/summaryField'));
    
    await page.locator(eventFolderId).click();
    const response=await responsePromise;
    const json=await response.json();
    const expectedNumFiles=json[0].totalCount;
    const eventId=firstId.substring(firstId.indexOf("_"));
    // Check that number of files is correct
    let locatorId="#filesSummaryField"+eventId;
    
	const actualNumFiles = parseInt((await page.locator(locatorId,{exact: true}).innerText({ timeout: TIMEOUT_MEDIUM })).split(' ')[0]);
    await expect(actualNumFiles).toEqual(expectedNumFiles);

}


export async function Test2274Eng(page, responseHubPage){

    const prevNumFiles = parseInt((await page.locator(ENGLISH.ATTACHMENTLISTINFO).innerText()).split(' ')[5]);
    
    // Upload a file
    await responseHubPage.uploadTestFile();
    await page.reload();
	await page.waitForLoadState('domcontentloaded', { timeout: TIMEOUT_LONG });

    // Ensure file uploaded properly
    await expect(page.getByRole('cell', { name: 'txt.svg testfile.txt'}).first()).toBeVisible();
    // await expect(page.getByRole('cell', { name: 'testfile.txt', exact: true })).toBeVisible();
    const currentNumFiles = parseInt((await page.locator(ENGLISH.ATTACHMENTLISTINFO).innerText()).split(' ')[5]);
    await expect(currentNumFiles).toEqual(prevNumFiles+1);

	// Delete file
	await responseHubPage.deleteTestFile();
    await page.reload();
	await page.waitForLoadState('domcontentloaded', { timeout: 100000 });

	// Ensure file was deleted properly
	const lastNumFiles = parseInt((await page.locator(ENGLISH.ATTACHMENTLISTINFO).innerText({ timeout : 100000 })).split(' ')[5]);
	await expect(lastNumFiles).toEqual(prevNumFiles);

}

export async function Test2274Fr(page, responseHubPage){

    const prevNumFiles = parseInt((await page.locator(FRENCH.ATTACHMENTLISTINFO).innerText({ timeout : 100000 })).split(' ')[5]);
    
    // Upload a file
    await responseHubPage.uploadTestFile();
    await page.reload();
	await page.waitForLoadState('domcontentloaded', { timeout: TIMEOUT_LONG });

    // Ensure file uploaded properly
    // await expect(page.getByRole('cell', { name: 'testfile.txt', exact: true })).toBeVisible();
    await expect(page.getByRole('cell', { name: 'txt.svg testfile.txt'}).first()).toBeVisible();
    const currentNumFiles = parseInt((await page.locator(FRENCH.ATTACHMENTLISTINFO).innerText()).split(' ')[5]);
    await expect(currentNumFiles).toEqual(prevNumFiles+1);

	// Delete file
	await responseHubPage.deleteTestFile();
    await page.reload();
	await page.waitForLoadState('domcontentloaded', { timeout: 100000 });

	// Ensure file was deleted properly
	const lastNumFiles = parseInt((await page.locator(FRENCH.ATTACHMENTLISTINFO).innerText({ timeout : 100000 })).split(' ')[5]);
	await expect(lastNumFiles).toEqual(prevNumFiles);

}


export async function Test2278Eng(page, responseHubPage){

	// Create a new calendar event
    await responseHubPage.createCalendarEvent();

    // Check new calendar event is visible    
    //await expect(page.getByText('July 30, 2024 16:00 - July 31, 2024 16:00 EDT')).toBeVisible({ timeout : TIMEOUT_MEDIUM});
    await expect(page.getByText('playwright test').last()).toBeVisible({ timeout : TIMEOUT_MEDIUM });

    // Delete calendar event
    await responseHubPage.deleteCalendarEvent();

}

export async function Test2278Fr(page, responseHubPage){

	// Create a new calendar event
    await responseHubPage.createCalendarEvent();

    // Check new calendar event is visible
    //await expect(page.getByText('July 30, 2024 16:00 - July 31, 2024 16:00 EDT')).toBeVisible({ timeout : TIMEOUT_MEDIUM});
    await expect(page.getByText('playwright test').last()).toBeVisible({ timeout : TIMEOUT_MEDIUM });

    // Delete calendar event
    await responseHubPage.deleteCalendarEvent();

}


export async function Test2284Eng(page, responseHubPage){

    // View archived events
    await responseHubPage.viewArchivedEvents();
    await page.waitForLoadState('domcontentloaded', { timeout: TIMEOUT_LONG });

    // Check that active events are displayed
	await expect(page.getByText(ENGLISH.ARCHIVEDEVENTS)).toBeVisible( {timeout: 100000 });
    const waitforClickPromise= page.waitForResponse(resp=>resp.url().includes("responseHub/eventFolders/status"));
    await page.locator("#toggleEventView").click();
    const response=await waitforClickPromise;
    const json=await response.json();
    await expect(page.locator("#eventFolderButtons").getByRole("link")).toHaveCount(json.length);
    /*
    await json.map(eventfolder=>{
        let id="eventFolder_"+eventfolder.folderId;
        expect(page.locator(id)).toBeVisible({timeout: TIMEOUT_SHORT});
    });
    */
}

export async function Test2284Fr(page, responseHubPage){

    // View archived events
    await responseHubPage.viewArchivedEvents();
    await page.waitForLoadState('domcontentloaded', { timeout: TIMEOUT_LONG });

    // Check that active events are displayed
	await expect(page.getByText(FRENCH.ARCHIVEDEVENTS)).toBeVisible( {timeout: 100000 });
    const waitforClickPromise= page.waitForResponse(resp=>resp.url().includes("responseHub/eventFolders/status"));
    await page.locator("#toggleEventView").click();
    const response=await waitforClickPromise;
	const json=await response.json();
    await expect(page.locator("#eventFolderButtons").getByRole("link")).toHaveCount(json.length);
    
}


export async function Test2285Eng(page, responseHubPage){

    // Check member directory is visible
    await expect(page.getByRole('heading', { name : ENGLISH.MEMBERDIRECTORY })).toBeVisible({ timeout: 100000 });
    await expect(page.getByLabel(ENGLISH.DIRECTORY, { exact : true})).toBeVisible({ timeout : 100000 });

}

export async function Test2285Fr(page, responseHubPage){

    // Check member directory is visible
    await expect(page.getByRole('heading', { name : FRENCH.MEMBERDIRECTORY })).toBeVisible({ timeout: 100000 });
    await expect(page.getByLabel(FRENCH.DIRECTORY, { exact : true})).toBeVisible({ timeout : 100000 });

}