import {
    LanguagePage,
    SignInPage,
    StartPage,
    WelcomePage
} from "../pages/index";

export const TIMEOUT_SHORT = 4000;
export const TIMEOUT_MEDIUM = 8000;
export const TIMEOUT_LONG = 15000;

export async function NESSLogin(username, password, inEnglish, page) {

    // select lang
    const language = new LanguagePage(page);
    if (inEnglish) {
        language.english()
    } else {
        language.french()
    };
    await page.waitForLoadState("domcontentloaded", {
        timeout: TIMEOUT_MEDIUM
    });

    // select gckey sign in
    const start = new StartPage(page, inEnglish);
    await start.GCKey();
    await page.waitForLoadState("domcontentloaded", {
        timeout: TIMEOUT_MEDIUM
    });

    // sign in, enter user and pass
    const signIn = new SignInPage(page, inEnglish);
    await signIn.username(username);
    await page.waitForLoadState("domcontentloaded", {
        timeout: TIMEOUT_SHORT
    });
    await signIn.password(password);
    await page.waitForLoadState("domcontentloaded", {
        timeout: TIMEOUT_SHORT
    });
    await signIn.signIn();
    await page.waitForLoadState("domcontentloaded", {
        timeout: TIMEOUT_LONG
    });

    // continue after signing in
    const welcome = new WelcomePage(page, inEnglish);
    welcome.continue();
    await page.waitForLoadState("domcontentloaded", {
        timeout: TIMEOUT_LONG
    });
}

export function getNextMonthFirstDate() {
    const today=new Date();
    let yyyy=today.getFullYear();
    let mm: string|number;
    let dd='01';
    if(today.getMonth()==11){
        yyyy=yyyy+1;
        mm='01';
    }else{
        mm=today.getMonth()+2;
        if(mm<10) mm = '0'+mm;
    }
        
    const day = `${mm}/${dd}/${yyyy}`;
    return day;
}


