package ca.gc.hc.sdp.tests;

import org.springframework.web.servlet.view.InternalResourceViewResolver;

public class BaseTest {

	protected static final int BASIC_APPLICANT = 0;
	protected static final int AFFILIATE_APPLICANT_1 = 1;
	protected static final int AFFILIATE_APPLICANT_2 = 2;
	protected static final int AFFILIATE_APPLICANT_BAD = 3;
	protected static String email = "arun.sobti@canada.ca";
	protected static String sgAccountId = "6fbba2cabf3b4b4c9a45715bab4d2f97";

	protected InternalResourceViewResolver getViewResolver() {
		InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
		viewResolver.setPrefix("/src/main/resources/templates/");
		viewResolver.setSuffix(".html");

		return viewResolver;

	}

	// Basic Application
	// protected ApplicationForm getBasicApplication() {
	// return getCompany(BASIC_APPLICANT);
	// }
	//
	// protected ApplicationForm getBadApplicantApplication() {
	// return getCompany(AFFILIATE_APPLICANT_BAD);
	// }
	//
	// // Application with one affiliate
	// protected ApplicationForm getOneAffiliateApplication() {
	// List<ApplicationForm> affiliates = new ArrayList<ApplicationForm>();
	// affiliates.add(getCompany(AFFILIATE_APPLICANT_1));
	//
	// ApplicationForm applicationForm = getBasicApplication();
	// applicationForm.setAffiliates(affiliates);
	//
	// return applicationForm;
	//
	// }
	//
	// // Application with multiple affiliate
	// protected ApplicationForm getMultiAffiliateApplication() {
	// List<ApplicationForm> affiliates = new ArrayList<ApplicationForm>();
	// affiliates.add(getCompany(AFFILIATE_APPLICANT_1));
	// affiliates.add(getCompany(AFFILIATE_APPLICANT_2));
	//
	// ApplicationForm applicationForm = getBasicApplication();
	// applicationForm.setAffiliates(affiliates);
	//
	// return applicationForm;
	//
	// }
	//
	// protected ApplicationForm getMultiAffiliateWithBadApplicantApplication() {
	// List<ApplicationForm> affiliates = new ArrayList<ApplicationForm>();
	// affiliates.add(getCompany(AFFILIATE_APPLICANT_1));
	// affiliates.add(getCompany(AFFILIATE_APPLICANT_2));
	//
	// ApplicationForm applicationForm = getBadApplicantApplication();
	// applicationForm.setAffiliates(affiliates);
	//
	// return applicationForm;
	//
	// }
	//
	// protected ApplicationDTO getApplicationDTO() throws Exception {
	// ApplicationBusinessService applicationBusinessService = new
	// ApplicationBusinessService();
	// return
	// applicationBusinessService.convertApplicationFormToDTO(getBasicCompletedApplication());
	// }
	//
	// // Completed Application
	// protected ApplicationForm getBasicCompletedApplication() {
	// ApplicationForm basicCompletedForm = getCompany(BASIC_APPLICANT);
	//
	// basicCompletedForm.setContactEmail("123@home.com");
	// basicCompletedForm.setContactName("Tester");
	// basicCompletedForm.setContactPhoneNumber("123456789");
	// basicCompletedForm.setFiscalYearEndDate("2019-12-31");
	// basicCompletedForm.setSigningOfficialFirstName("Jon");
	// basicCompletedForm.setSigningOfficialLastName("Snow");
	// basicCompletedForm.setSigningOfficialEmail("jon@snow.com");
	// basicCompletedForm.setHasSignedElectronically(true);
	//
	// return basicCompletedForm;
	// }
	//
	// // Construct company
	// private ApplicationForm getCompany(int type) {
	// ApplicationForm company = new ApplicationForm();
	//
	// switch (type) {
	// case BASIC_APPLICANT:
	// company.setCompanyName("Lannister Medical");
	// company.setCompanyCode("123456");
	// company.setCompanyType(Constants.MedicalDevice_CO_TYPE);
	// company.setNumberOfFTEmployee(5);
	// company.setAnnualGrossRevenue(new BigDecimal(5000000));
	// company.setAffiliates(new ArrayList<ApplicationForm>());
	// break;
	// case AFFILIATE_APPLICANT_1:
	// company.setCompanyName("ABC Affiliate #1");
	// company.setCompanyCode("223456");
	// company.setNumberOfFTEmployee(5);
	// company.setAnnualGrossRevenue(new BigDecimal(500000));
	// break;
	// case AFFILIATE_APPLICANT_2:
	// company.setCompanyName("ABC Affiliate #2");
	// company.setCompanyCode("323456");
	// company.setNumberOfFTEmployee(5);
	// company.setAnnualGrossRevenue(new BigDecimal(500000));
	// break;
	// case AFFILIATE_APPLICANT_BAD:
	// company.setCompanyName("ABC Affiliate #2");
	// company.setNumberOfFTEmployee(5);
	// company.setAnnualGrossRevenue(new BigDecimal(500000));
	// break;
	// default:
	// break;
	// }
	//
	// return company;
	//
	// }
	//
	// // Test data for canDoNewApplicantion test
	// protected List<ApplicantBean> getApplicantListForCanDoTest(Locale locale,
	// boolean canDo) {
	// ArrayList<ApplicantBean> applicants = new ArrayList<ApplicantBean>();
	//
	// LineOfBusinessDTO device = new LineOfBusinessDTO();
	// device.setDescriptionEn("Device");
	// device.setDescriptionFr("[FR]Device");
	// device.setLineOfBusinessCode("MDS");
	// device.setLineOfBusinessId(1L);
	//
	// LineOfBusinessDTO drugs = new LineOfBusinessDTO();
	// device.setDescriptionEn("Drugs");
	// device.setDescriptionFr("[FR]Drugs");
	// device.setLineOfBusinessCode("DPD");
	// device.setLineOfBusinessId(2L);
	//
	// ApplicantBean applicant1 = new ApplicantBean();
	// applicant1.setName("Lannister Medical");
	// applicant1.setCode("123456");
	// applicant1.setStatus(CommonConstants.NO_STATUS);
	// applicant1.setType(Constants.MedicalDevice_CO_TYPE);
	// applicant1.setTypeName(device.getLineOfBusinessCode());
	// applicant1.setExpirationDate("N/A");
	// applicant1.setLineOfBusinesss(device);
	// ApplicantBean applicant2 = new ApplicantBean();
	// applicant2.setName("North of Westeros Drugs");
	// applicant2.setCode("234567");
	// applicant2.setStatus(CommonConstants.NO_STATUS);
	// applicant2.setType(Constants.HumanVeterinary_CO_TYPE);
	// applicant2.setTypeName(drugs.getLineOfBusinessCode());
	// applicant2.setExpirationDate("N/A");
	// applicant2.setLineOfBusinesss(drugs);
	// ApplicantBean applicant3 = new ApplicantBean();
	// applicant3.setName("King's Landing");
	// applicant3.setCode("ABCDEF");
	// applicant3.setStatus(CommonConstants.GRANTED);
	// applicant3.setStatusText("Granted");
	// applicant3.setType(Constants.HumanVeterinary_CO_TYPE);
	// applicant3.setTypeName(drugs.getLineOfBusinessCode());
	// applicant3.setExpirationDate("2020/03/31");
	// applicant3.setLineOfBusinesss(drugs);
	//
	// if (canDo) {
	// applicants.add(applicant1);
	// applicants.add(applicant2);
	// applicants.add(applicant3);
	// } else {
	// applicants.add(applicant3);
	// }
	//
	// return applicants;
	// }
	//
	// // Test data for potential applicant list
	// protected List<ApplicantBean> getApplicantList() {
	// ArrayList<ApplicantBean> applicants = new ArrayList<ApplicantBean>();
	//
	// ApplicantBean applicant1 = new ApplicantBean();
	// applicant1.setName("Lannister Medical");
	// applicant1.setCode("123456");
	// applicant1.setStatus(CommonConstants.NO_STATUS);
	// applicant1.setType(Constants.MedicalDevice_CO_TYPE);
	// applicant1.setExpirationDate("N/A");
	// ApplicantBean applicant2 = new ApplicantBean();
	// applicant2.setName("North of Westeros Drugs");
	// applicant2.setCode("234567");
	// applicant2.setStatus(CommonConstants.NO_STATUS);
	// applicant2.setType(Constants.HumanVeterinary_CO_TYPE);
	// applicant2.setExpirationDate("N/A");
	// ApplicantBean applicant3 = new ApplicantBean();
	// applicant3.setName("King's Landing");
	// applicant3.setCode("ABCDEF");
	// applicant3.setStatus(CommonConstants.GRANTED);
	// applicant3.setType(Constants.HumanVeterinary_CO_TYPE);
	// applicant3.setExpirationDate("2020/03/31");
	//
	// applicants.add(applicant1);
	// applicants.add(applicant2);
	// applicants.add(applicant3);
	//
	// return applicants;
	// }

	public static String testApplicantJSon = "{\n" + "    \"userId\":1, \n"
			+ "    \"sgAccountId\": \"6fbba2cabf3b4b4c9a45715bab4d2f97\", \n"
			+ "    \"email\": \"Arun.Sobti@Canada.ca\", \n" + "    \"companyCodes\":[\n" + "         {\n"
			+ "             \"id\":160,\n" + "             \"companyName\":null,\n"
			+ "             \"companyCode\":9024,\n" + "             \"lineOfBusiness\":{\n"
			+ "                 \"lineOfBusinessId\":1,\n" + "                 \"lineOfBusinessCode\":\"DPD\",\n"
			+ "                 \"descriptionEn\":\"Human or Veterinary Drug Company Code\",\n"
			+ "                 \"descriptionFr\":\"[FR]Human or Veterinary Drug Company Code\"},\n"
			+ "                 \"status\":null,\n" + "                 \"expiryDate\":null\n" + "         },\n"
			+ "         {\n" + "             \"id\":157,\n" + "             \"companyName\":null,\n"
			+ "             \"companyCode\":121,\n" + "             \"lineOfBusiness\":{\n"
			+ "                 \"lineOfBusinessId\":1,\n" + "                 \"lineOfBusinessCode\":\"DPD\",\n"
			+ "                 \"descriptionEn\":\"Human or Veterinary Drug Company Code\",\n"
			+ "                 \"descriptionFr\":\"[FR]Human or Veterinary Drug Company Code\"},\n"
			+ "                 \"status\":null,\n" + "                 \"expiryDate\":null\n" + "         }]}";

	// TODO: Refactor testReturnData to protected once fake data is removed from
	// ThankYouController
	public static String testReturnData = "{\n" + "    \"applicationId\": 1,\n" + "    \"applicant\": {\n"
			+ "        \"companyId\": 1,\n" + "        \"companyName\": \"111 Canada Inc\",\n"
			+ "        \"companyCode\": 111111,\n" + "        \"isApplicant\": true,\n"
			+ "        \"businessNo\": null,\n" + "        \"totalEmployees\": null,\n"
			+ "        \"annualGrossRevenue\": null,\n"
			+ "        \"financialYearEndDate\": \"2019-12-31T05:00:00.000+0000\",\n"
			+ "        \"isFirstFinancialYear\": null,\n" + "        \"contactName\": null,\n"
			+ "        \"contactEmail\": null,\n" + "        \"contactPhoneNo\": null,\n"
			+ "        \"affiliates\": [\n" + "            {\n" + "                \"companyId\": 2,\n"
			+ "                \"companyName\": \"222 Canada Inc\",\n" + "                \"companyCode\": 222222,\n"
			+ "                \"isApplicant\": false,\n" + "                \"businessNo\": null,\n"
			+ "                \"totalEmployees\": null,\n" + "                \"annualGrossRevenue\": null,\n"
			+ "                \"financialYearEndDate\": \"2019-12-31T05:00:00.000+0000\",\n"
			+ "                \"isFirstFinancialYear\": null,\n" + "                \"contactName\": null,\n"
			+ "                \"contactEmail\": null,\n" + "                \"contactPhoneNo\": null,\n"
			+ "                \"affiliates\": []\n" + "            }\n" + "        ]\n" + "    },\n"
			+ "    \"signature\": {\n" + "        \"id\": 1,\n" + "        \"signingOfficial\": \"Alex Gagnon\",\n"
			+ "        \"signingDate\": \"2019-12-18T05:00:00.000+0000\",\n" + "        \"electronicSignature\": true\n"
			+ "    },\n" + "    \"status\": {\n" + "        \"statusId\": 1,\n" + "        \"statusCode\": \"1\"\n"
			+ "    },\n" + "    \"lineOfBusiness\": {\n" + "        \"lineOfBusinessId\": 1,\n"
			+ "        \"lineOfBusinessCode\": \"DPD\",\n"
			+ "        \"descriptionEn\": \"Human or Veterinary Drug Company Code\",\n"
			+ "        \"descriptionFr\": \"FR_Human or Veterinary Drug Company Code\"\n" + "    },\n"
			+ "    \"confirmationCode\": \"FDG87ZCN\",\n" + "    \"effectiveDate\": \"2019-02-01T05:00:00.000+0000\",\n"
			+ "    \"expiryDate\": \"2019-12-31T05:00:00.000+0000\",\n" + "    \"firstRenewalDate\": null\n" + "}";

	public static String provincesJSon = "[{\"description\": \"Alberta\",\"code\": \"AB\"},{\"description\": \"British Columbia\",\"code\": \"BC\"}]";

	public static String prodcutTypesJSon = "[{\"value\": \"Bags\",\"id\": \"14\"},{\"value\": \"Cleaning Products\",\"id\": \"1\"}]";

	public static String requestorNameParameter = "firstName lastName";
	public static String requestorNameParameterWithH1Tag = "<h1>firstName lastName</h1>";

	public static String emailParameter = "a.b@hc-sc.gc.ca";
	public static String emailParameterWithH1Tag = "<h1>a.b@hc-sc.gc.ca</h1>";

	public static String scriptParameter = "";
	public static String scriptParameterWithScriptTag = "<script>document.getElementById('demo').innerHTML = 'Hello JavaScript!'</script>";

	public static String hrefValidation = "<a href=\"https://example.com\">Link</a>";

	public static String hrefResult = "<a href=\"https://example.com\">Link</a>";

	public static String alignVerification = "<p align=\"justify\">Justified text</p>";

	public static String alignResult = "<p>Justified text</p>";

	public static String imbeddedAttackInput = "<a href=\"javascript:alert('XSS')\">Click me</a>";

	public static String imbeddedAttackRemoved = "Click me";

	public static String invalidHTMlInput = "This is <link>invalid HTML";

	public static String invalidHTMLResult = "This is invalid HTML";

}
