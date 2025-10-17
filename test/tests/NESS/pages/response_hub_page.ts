import { expect, type Locator, type Page } from '@playwright/test';
import { ENGLISH, FRENCH } from './base_pages/predefined_values';
import { getNextMonthFirstDate } from '../tests/common';

export class ResponseHubPage {

    // page variables
    readonly page: Page;
    
    readonly changeLanguageButton: Locator;
    readonly viewArchivedEventsButton: Locator

    readonly nuclearFilterButton: Locator;
    readonly birdFluFilterButton: Locator;

    readonly addFileButton: Locator;
    readonly uploadAFileButton: Locator;
    readonly associatedResponseButton: Locator;
    readonly confirmUploadButton: Locator;
    
    readonly deleteTestFileButton: Locator;
    readonly deleteFileButton: Locator;

    readonly addNewButton: Locator;
    readonly eventTitleField: Locator;
    readonly locationOfEventField: Locator;
    readonly eventOrganizerField: Locator;
    readonly startDateField: Locator;
    readonly endDateField: Locator;
    readonly applyButton: Locator;
    readonly eventDescriptionField: Locator;
    readonly addEventButton: Locator;

    readonly deleteUpcomingEventButton: Locator;
    readonly deleteCalendarEventButton: Locator;

    isEnglish: boolean;

    constructor(page: Page, isEnglish: boolean){

        this.page = page;
        this.isEnglish = isEnglish;

        if(this.isEnglish){

            this.changeLanguageButton = page.getByRole('link', { name : ENGLISH.CHANGELANGUAGE} );
            this.viewArchivedEventsButton = page.getByRole('button', { name : ENGLISH.VIEWARCHIVEDEVENTS });

            this.nuclearFilterButton = page.getByRole('link', { name : ENGLISH.NUCLEARPOWERPLANTLEAK });
            this.birdFluFilterButton = page.getByRole('link', { name : ENGLISH.BIRDFLU });

            this.addFileButton = page.getByRole('button', { name : ENGLISH.ADDFILE });
            this.uploadAFileButton = page.getByLabel(ENGLISH.UPLOADAFILE);
            this.associatedResponseButton = page.getByLabel(ENGLISH.ASSOCIATEDRESPONSE);
            this.confirmUploadButton = page.getByRole('button', { name : ENGLISH.CONFIRMUPLOAD });

            this.deleteTestFileButton = page.getByLabel( ENGLISH.DELETEFILE + ' testfile.txt');
            this.deleteFileButton = page.getByRole('button', { name : ENGLISH.DELETEFILE, exact : true });

            this.addNewButton = page.getByRole('button', { name : ENGLISH.ADDNEW, exact : true });
            this.eventTitleField = page.getByLabel(ENGLISH.EVENTTITLE);
            this.locationOfEventField = page.getByLabel(ENGLISH.LOCATIONOFEVENT);
            this.eventOrganizerField = page.getByLabel(ENGLISH.EVENTORGANIZER);
            this.startDateField = page.getByLabel(ENGLISH.STARTDATE);
            this.endDateField = page.getByLabel(ENGLISH.ENDDATE);
            this.eventDescriptionField = page.getByLabel(ENGLISH.EVENTDESCRIPTION);
            this.addEventButton = page.getByRole('button', { name : ENGLISH.ADDEVENT });

            this.deleteUpcomingEventButton = page.getByLabel(ENGLISH.DELETEUPCOMINGEVENT + 'playwright test').last();
            this.deleteCalendarEventButton = page.getByRole('button', { name : ENGLISH.DELETECALENDAREVENT, exact : true });

        } else{

            this.changeLanguageButton = page.getByRole('link', { name : FRENCH.CHANGELANGUAGE} );
            this.viewArchivedEventsButton = page.getByRole('button', { name : FRENCH.VIEWARCHIVEDEVENTS });

            this.nuclearFilterButton = page.getByRole('link', { name : FRENCH.NUCLEARPOWERPLANTLEAK });
            this.birdFluFilterButton = page.getByRole('link', { name : ENGLISH.BIRDFLU });

            this.addFileButton = page.getByRole('button', { name : FRENCH.ADDFILE });
            this.uploadAFileButton = page.getByLabel(FRENCH.UPLOADAFILE);
            this.associatedResponseButton = page.getByLabel(FRENCH.ASSOCIATEDRESPONSE);
            this.confirmUploadButton = page.getByRole('button', { name : FRENCH.CONFIRMUPLOAD });

            this.deleteTestFileButton = page.getByLabel( ENGLISH.DELETEFILE + ' testfile.txt');
            this.deleteFileButton = page.getByRole('button', { name : FRENCH.DELETEFILE, exact : true });

            this.addNewButton = page.getByRole('button', { name : FRENCH.ADDNEW, exact : true });
            this.eventTitleField = page.getByLabel(FRENCH.EVENTTITLE);
            this.locationOfEventField = page.getByLabel(FRENCH.LOCATIONOFEVENT);
            this.eventOrganizerField = page.getByLabel(FRENCH.EVENTORGANIZER);
            this.startDateField = page.getByLabel(FRENCH.STARTDATE);
            this.endDateField = page.getByLabel(FRENCH.ENDDATE);
            this.eventDescriptionField = page.getByLabel(FRENCH.EVENTDESCRIPTION);
            this.addEventButton = page.getByRole('button', { name : FRENCH.ADDEVENT });

            this.deleteUpcomingEventButton = page.getByLabel(FRENCH.DELETEUPCOMINGEVENT + 'playwright test').last();
            this.deleteCalendarEventButton = page.getByRole('button', { name : FRENCH.DELETECALENDAREVENT, exact : true });

        }

    }

    // element functions

    async changeLanguage(){
        await this.changeLanguageButton.click();
    }

    async viewArchivedEvents(){
        await this.viewArchivedEventsButton.click();
    }

    async firstFilter(){
        const first=await this.page.locator("#eventFolderButtons").getByRole("link").first();
        //await first.click();
        return await first.getAttribute("id");
    }

    async nuclearFilter(){
        await this.nuclearFilterButton.click();
    }

    async birdFluFilter(){
        await this.birdFluFilterButton.click();
    }

    async uploadTestFile(){
        await this.addFileButton.click();
        await this.uploadAFileButton.setInputFiles(ENGLISH.TESTFILE);
        await this.associatedResponseButton.selectOption('1');
        await this.page.locator("#addFile_checkbox").click();
        await this.confirmUploadButton.click();
    }

    async deleteTestFile(){
        await this.deleteTestFileButton.click();
        await this.deleteFileButton.click();
    }

    async createCalendarEvent(){

        await this.addNewButton.click();

        await this.eventTitleField.click();
        await this.eventTitleField.fill('playwright test');
        
        await this.locationOfEventField.click();
        await this.locationOfEventField.fill('test');
        
        await this.eventOrganizerField.click();
        await this.eventOrganizerField.fill('test');

        await this.startDateField.click();
        await this.startDateField.fill(getNextMonthFirstDate()+' 12:00');

        await this.endDateField.click();
        await this.endDateField.fill(getNextMonthFirstDate()+' 16:00');

        await this.eventDescriptionField.click()
        await this.eventDescriptionField.fill('test');

        await this.addEventButton.click();
        
    }

    async deleteCalendarEvent(){
        await this.deleteUpcomingEventButton.click();
        await this.deleteCalendarEventButton.click();
    }



}