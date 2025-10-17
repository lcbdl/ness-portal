import { expect, type Locator, type Page } from '@playwright/test';

export const USERADMIN = 'admin.ness';
export const PASSADMIN = 'Canada123!';
export const USERNONADMIN = 'non-admin.ness';
export const PASSNONADMIN = 'Canada123!';
export const USER = 'rachelfml';
export const PASS = 'Canada0!';

// english names of main page elements
export enum ENGLISH {
    
    // START PAGE
    GCKEY = 'Continue to GCKey',


    // GCKEY SIGN IN PAGE
    SIGNIN = "Sign In",
    EXIT = "Exit",
    SIGNUP = "Sign Up",
    USERNAME = "Username",
    PASSWORD = "Password",


    // WELCOME PAGE
    CONTINUE = 'Continue',


    // NESS HOME PAGE
    CHANGELANGUAGE = 'Fran\u00e7ais',

    USERDROPDOWN = '#templateuserlogout',
    SIGNOUT = 'Sign out',

    CHANGEJURISDICTION = '#requestorsBtn',
    ALBERTA = 'Alberta',
    BRITISHCOLUMBIA = 'British Columbia',
    CAF = 'CAF',
    CORRECTIONALSERVICESCANADA = 'Correctional Services Canada',
    DND = 'DND',
    ISC = 'ISC',
    MANITOBA = 'Manitoba',
    NEWBRUNSWICK = 'New Brunswick',
    NEWFOUNDLANDANDLABRADOR = 'Newfoundland and Labrador',
    NORTHWESTTERRITORIES = 'Northwest Territories',
    NOVASCOTIA = 'Nova Scotia',
    NUNAVUT = 'Nunavut',
    ONTARIO = 'Ontario',
    PRINCEEDWARDISLAND = 'Prince Edward Island',
    QUEBEC = 'Quebec',
    SASKATCHEWAN = 'Saskatchewan',
    YUKON = 'Yukon',

    PRODUCTTYPEFILTER = 'Product Type Filter',
    GLOVES = 'Gloves',
    BAGS = 'Bags',
    RESPIRATORS = 'Respirators',

    ANNOUNCEMENTS = 'Announcements',

    TOTALSHIPPEDPRODUCT = 'Total Shipped Product',
    FLATCHART = '#flat-chart',
    TOTALSHIPPEDTABLE = '#totalShipped-table',

    VIEWALLSHIPMENTS = 'View all shipments',
    VIEWALLOCATIONPLAN = 'View allocation plan',
    VIEWACTIVESTOPSHIPMENTS = 'View active stop shipments',

    REQUESTS = 'Requests',
    RESPONSEHUB = 'Response Hub Shared files and',


    // PRODUCT SHIPPED PAGE
    PRODUCT_SHIPPED = 'Product Shipped',
    CLEAR_ALL_FILTER = 'Clear all filters',
    LOADING_TABLE_DATA = 'Loading table data...',
    


    // ALLOCATION PLAN PAGE
    ALLOCATIONPLAN = 'Allocation Plan',
    PRODUCTALLOCATEDINFO = '#productAllocated_info',
    ALLOCATIONTABLE = '#productAllocated',

    ALLOCATIONSTATUS = '#status-filter',
    NEWLYADDED = 'Newly Added',

    MODEL = '#model-filter',
    CANADIANSHIELD = 'CANADIAN SHIELD',

    CATEGORY = 'Category',
    FACESHIELDS = 'Face Shields',
    
    SIZE = 'Size',
    M = 'M',

    SUPPLIER = 'Supplier',
    SOUTHMEDICINC = 'SOUTHMEDIC INC.',

    // ACTIVE STOP SHIPMENT PAGE
    ACTIVESTOPSHIPMENTS = 'Active Stop Shipments',
    STOPSHIPMENTSINFO = '#stopShipmentsTable_info', 
    STOPSHIPMENTSTABLE = '#stopShipmentsTable',

    // REQUESTSTATUS = 'Request Status',
    REQUESTSTATUSFILTER = '#status-filter',
    ACTIVE = 'Active',

    DISPOSABLEGOWNS = 'Disposable Gowns', 
    
    CATEGORYFILTER = '#category-filter',
    SIZEFILTER = '#size-filter',
    SUPPLIERFILTER = '#supplier-filter',
    DATEFILTER = '#dateRange',

    ALL = 'ALL',
    CARDINALHEALTH = 'CARDINAL HEALTH',
    LAST30DAYS = 'Last 30 days',
    NODATAAVAILABLE = 'No data available in table',

    DATE = 'Date',
    CUSTOM = 'custom',
    FROM = 'From',

    CLEARALLFILTERS = 'Clear all filters',
    


    // GC PROCUREMENT
    PROCUREMENTINFO = '#procurementDatatable_info',
    PROCUREMENTTABLE = '#procurementDatatable',

    SHIPMENTSTATUS = 'Shipment Status',
    PRODUCTTYPE = 'Product Type',


    // RESPONSE HUB PAGE
    NATIONALDOCUMENTREPOSITORY = 'National Document Repository',
    ACTIVEEVENTS = 'Active Events',
    VIEWACTIVEEVENTS = 'View Active Events',
    ARCHIVEDEVENTS = 'Archived Events',
    VIEWARCHIVEDEVENTS = 'View Archived Events',

    EVENTFOLDERNAME = '#eventFolderName',
    ATTACHMENTLIST = '#attachmentList',
    ATTACHMENTLISTINFO = '#attachmentTable_info',

    MEMBERDIRECTORY = 'Member Directory',
    DIRECTORY = 'Directory',

    NUCLEARPOWERPLANTLEAK = 'Nuclear Powerplant Leak',
    NUCLEARPOWERPLANTLEAKINFO = '#filesSummaryField_1839',
    BIRDFLU = 'Bird Flu',
    BIRDFLUINFO = '#filesSummaryField_1838',

    ADDFILE = 'Add file',
    UPLOADAFILE = 'Upload a file',
    TESTFILE = 'tests/NESS/testfile.txt',
    ASSOCIATEDRESPONSE = 'Associated response',
    CONFIRMUPLOAD = 'Confirm upload',
    DELETEFILE = 'Delete file',

    ADDNEW = 'Add new',
    EVENTTITLE = 'Event title',
    LOCATIONOFEVENT = 'Location of event',
    EVENTORGANIZER = 'Event Organizer',
    STARTDATE = 'Start date',
    ENDDATE = 'End date',
    APPLY = 'Apply',
    EVENTDESCRIPTION = 'Event description',
    ADDEVENT = 'Add event',

    DELETEUPCOMINGEVENT = 'Delete Upcoming Event: ',
    DELETECALENDAREVENT = 'Delete Calendar Event',    

}

export enum FRENCH {

    // START PAGE
    GCKEY = 'Poursuivez vers la Cl\u00e9GC',


    // GCKEY SIGN IN PAGE
    SIGNIN = "Se connecter",
    EXIT = "Sortir",
    SIGNUP = "S\'enregistrer",
    USERNAME = 'Nom d\'utilisateur',
    PASSWORD = 'Mot de passe',


    // WELCOME PAGE
    CONTINUE = 'Continuer',


    // NESS HOME PAGE
    CHANGELANGUAGE = 'English',

    USERDROPDOWN = '#templateuserlogout',
    // SIGNOUT = 'Se d\u00e9connecter',
    SIGNOUT = 'Se déconnecter',

    CHANGEJURISDICTION = '#requestorsBtn',
    ALBERTA = 'Alberta',
    BRITISHCOLUMBIA = 'Colombie-Britannique',
    CAF = 'CAF_fr',
    CORRECTIONALSERVICESCANADA = 'Correctional Services Canada_fr',
    DND = 'DND_fr',
    ISC = 'ISC_fr',
    MANITOBA = 'Manitoba',
    NEWBRUNSWICK = 'Nouveau-Brunswick',
    NEWFOUNDLANDANDLABRADOR = 'Terre-Neuve-et-Labrador',
    NORTHWESTTERRITORIES = 'Territoires du nord-ouest',
    NOVASCOTIA = 'Nouvelle-\u00c9cosse',
    NUNAVUT = 'Nunavut',
    ONTARIO = 'Ontario',
    PRINCEEDWARDISLAND = '\u00cele-du-Prince-\u00c9douard',
    QUEBEC = 'Qu\u00e9bec',
    SASKATCHEWAN = 'Saskatchewan',
    YUKON = 'Yukon',

    PRODUCTTYPEFILTER = 'Filtre de type de produit',
    GLOVES = 'Gants',
    BAGS = 'Sacs',
    RESPIRATORS = 'Respirateurs',

    ANNOUNCEMENTS = 'Annonces',

    TOTALSHIPPEDPRODUCT = 'Total des produits exp\u00e9di\u00e9s',
    FLATCHART = '#flat-chart',
    TOTALSHIPPEDTABLE = '#totalShipped-table',

    VIEWALLSHIPMENTS = 'Voir toutes les exp\u00e9ditions',
    VIEWALLOCATIONPLAN = 'Afficher le plan des attributions',
    VIEWACTIVESTOPSHIPMENTS = 'Afficher les arr\u00eats d\'envois actifs',

    REQUESTS = 'Demandes',
    RESPONSEHUB = '(fr) Response Hub (fr) Shared',


    // PRODUCT SHIPPED PAGE
    PRODUCT_SHIPPED = 'Produit Exp\u00e9di\u00e9',
    CLEAR_ALL_FILTER = 'Effacer tous les filtres',
    LOADING_TABLE_DATA = 'Chargement des donn\u00e9es du',

    // ALLOCATION PLAN PAGE
    ALLOCATIONPLAN = 'Plan d\'attribution',
    PRODUCTALLOCATEDINFO = '#productAllocated_info',
    ALLOCATIONTABLE = '#productAllocated',

    ALLOCATIONSTATUS = '#status-filter',
    NEWLYADDED = 'Ajout\u00e9 r\u00e9cemment',
    
    MODEL = '#model-filter',
    CANADIANSHIELD = 'CANADIAN SHIELD',

    CATEGORY = 'Cat\u00e9gorie',
    FACESHIELDS = '\u00c9crans faciaux',
    
    SIZE = 'Grandeur',
    M = 'M',

    SUPPLIER = 'Fournisseur',
    SOUTHMEDICINC = '',


    // ACTIVE STOP SHIPMENT PAGE
    ACTIVESTOPSHIPMENTS = 'Arr\u00eats d\'envois actifs', 
    STOPSHIPMENTSINFO = '#stopShipmentsTable_info', 
    STOPSHIPMENTSTABLE = '#stopShipmentsTable',

    // REQUESTSTATUS = 'Statut de la demande',
    REQUESTSTATUSFILTER = '#status-filter',
    ACTIVE = 'Actif',

    DISPOSABLEGOWNS = 'Chemises d\'h\u00f4pital jetables',

    CATEGORYFILTER = '#category-filter',
    SIZEFILTER = '#size-filter',
    SUPPLIERFILTER = '#supplier-filter',
    DATEFILTER = '#dateRange',

    ALL = 'TOUT',
    CARDINALHEALTH = 'CARDINAL HEALTH',
    LAST30DAYS = '30 derniers jours',
    NODATAAVAILABLE = 'Aucune donn\u00e9e disponible dans le tableau',

    DATE = 'Date',
    CUSTOM = 'personnalis\u00e9e',
    FROM = 'De',

    CLEARALLFILTERS = 'Effacer tous les filtres',


    // GC PROCUREMENT
    PROCUREMENTINFO = '#procurementDatatable_info',
    PROCUREMENTTABLE = '#procurementDatatable',

    SHIPMENTSTATUS = 'Statut des exp\u00e9ditions',
    // PRODUCTTYPE = 'Type de produit',
    PRODUCTTYPE = '#productType-filter',

    // RESPONSE HUB PAGE
    NATIONALDOCUMENTREPOSITORY = '(fr)National Document Repository',
    ACTIVEEVENTS = '\u00c9v\u00e9nements actifs',
    VIEWACTIVEEVENTS = 'Voir les \u00e9v\u00e9nements actifs',
    ARCHIVEDEVENTS = '\u00c9v\u00e9nements archivés',
    VIEWARCHIVEDEVENTS = 'Voir les \u00e9v\u00e9nements archiv\u00e9s',

    EVENTFOLDERNAME = '#eventFolderName',
    ATTACHMENTLIST = '#attachmentList',
    ATTACHMENTLISTINFO = '#attachmentTable_info',

    MEMBERDIRECTORY = 'Annuaire des membres',
    DIRECTORY = 'Directory',

    NUCLEARPOWERPLANTLEAK = 'Nuclear Powerplant Leak',
    NUCLEARPOWERPLANTLEAKINFO = '#filesSummaryField_1839',    
    BIRDFLU = 'Bird Flu',
    BIRDFLUINFO = '#filesSummaryField_1838',

    ADDFILE = 'Ajouter un fichier',
    UPLOADAFILE = 'T\u00e9l\u00e9charger un fichier',
    TESTFILE = 'tests/NESS/testfile.txt',
    ASSOCIATEDRESPONSE = 'R\u00e9ponse associ\u00e9e',
    CONFIRMUPLOAD = 'Confirmer le t\u00e9l\u00e9chargement',
    DELETEFILE = 'Supprimer le fichier',

    ADDNEW = 'Ajouter un nouveau',
    EVENTTITLE = "Titre de l'\u00e9v\u00e9nement",
    LOCATIONOFEVENT = "Lieu de l'\u00e9v\u00e9nement",
    EVENTORGANIZER = "Organisateur d'\u00e9v\u00e9nements",
    STARTDATE = "Date de d\u00e9but",
    ENDDATE = 'Date de fin',
    APPLY = 'Appliquer',
    EVENTDESCRIPTION = "Description de l'\u00e9v\u00e9nement",
    ADDEVENT = 'Ajouter un \u00e9v\u00e9nement',

    DELETEUPCOMINGEVENT = 'Supprimer l’\u00e9v\u00e9nement \u00e0 venir: ',
    DELETECALENDAREVENT = "Supprimer un \u00e9v\u00e9nement du calendrier",

}
