package ca.gc.hc.sdp.services;

import static java.nio.charset.StandardCharsets.UTF_8;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;
import ca.gc.hc.sdp.common.dtos.PortalUserDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.CustomUserDetails;

@Service
public class LocalTestDataBusinessService {

	@Value("classpath:/testdata/productMasterList.json")
	private Resource productMasterListTestDataResource;

	@Value("classpath:/testdata/draftStopShipmentRequests.json")
	private Resource draftStopShipmentRequestsTestDataResource;

	@Value("classpath:/testdata/stopShipmentRequests.json")
	private Resource stopShipmentRequestsTestDataResource;

	@Value("classpath:/testdata/portalUser.json")
	private Resource portalUserTestDataResource;

	@Value("classpath:/testdata/productGroups.json")
	private Resource productGroupsTestDataResource;

	@Value("classpath:/testdata/productsShipped.json")
	private Resource productsShippedTestDataResource;

	@Value("classpath:/testdata/totalShipped.json")
	private Resource totalShippedTestDataResource;

	@Autowired
	private JSonBusinessService jsonBusinessService;

	// Test data when bypassing secure gateway
	public void setSessionLoginInfoTestData(HttpSession session) {
		session.setAttribute(Constants.EMAIL, "arun.sobti@canada.ca");
		session.setAttribute(Constants.FIRST_NAME, "Fristname");
		session.setAttribute(Constants.LAST_NAME, "Lastname");
		session.setAttribute(Constants.USER_ID, "6fbba2cabf3b4b4c9a45715bab4d2f97");
	}

	public CustomUserDetails getUserDetailsTestData() {
		PortalUserDTO _user = jsonBusinessService.deserializeJsonStringToObject(getTestData(portalUserTestDataResource),
				PortalUserDTO.class);
		CustomUserDetails userDetails = new CustomUserDetails(_user);
		return userDetails;
	}

	public String loadTestData() {
		return getTestData(productGroupsTestDataResource);
	}

	public String getProductMasterListTestData() {
		return getTestData(productMasterListTestDataResource);
	}

	public String getDraftStopShipmentRequestsTestData() {
		return getTestData(draftStopShipmentRequestsTestDataResource);
	}

	public String getStopShipmentRequestsHistoryTestData() {
		return getTestData(stopShipmentRequestsTestDataResource);
	}

	public String getProductsShippedTestDataResourceTestData() {
		return getTestData(productsShippedTestDataResource);
	}

	public String getTotalShippedTestDataResourceTestData() {
		return getTestData(totalShippedTestDataResource);
	}

	private String getTestData(Resource testResource) {
		Reader reader;
		try {
			reader = new InputStreamReader(testResource.getInputStream(), UTF_8);
			return FileCopyUtils.copyToString(reader);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "";
		}
	}

}
