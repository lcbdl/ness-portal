package ca.gc.hc.sdp.services;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ca.gc.hc.sdp.common.constants.CommonConstants;

@Service
public class ApiBusinessService {

	private static final Logger log = LoggerFactory.getLogger(ApiBusinessService.class);

	public HttpURLConnection getApiConnection(String theURL) {
		log.debug("::getAPIConnection: {}", theURL);
		try {
			// the URL: "https://the api address..."
			URL urlForGetRequest = new URL(theURL);
			return (HttpURLConnection) urlForGetRequest.openConnection();

		} catch (Exception ex) {
			// Something is wrong
			log.error(getClass().getName() + "::getAPIConnection: Unable to get connection.");
			log.error(ex.getMessage());
			log.debug(getClass().getName(), ex);
			return null;
		}
	}

	public Integer doGetRequest(HttpURLConnection connection, String acceptLanguage) {
		try {

			connection.setRequestMethod("GET");
			connection.setRequestProperty("Accept-Language",
					acceptLanguage == null ? CommonConstants.ENGLISH : acceptLanguage);
			return connection.getResponseCode();

		} catch (IOException ex) {
			// Something is wrong
			log.error(getClass().getName() + "::doGetRequest: Unable to do get request.");
			return null;
		}
	}
	/*
	 * public Integer doPostRequest(HttpURLConnection connection, String request,
	 * String acceptLanguage) { try {
	 * 
	 * connection.setRequestMethod("POST");
	 * connection.setRequestProperty("Content-Type", "application/json");
	 * connection.setRequestProperty("Accept-Language", acceptLanguage == null ?
	 * CommonConstants.ENGLISH : acceptLanguage);
	 * 
	 * connection.setDoOutput(true); OutputStream outputStream =
	 * connection.getOutputStream(); outputStream.write(request.getBytes());
	 * outputStream.flush(); outputStream.close();
	 * 
	 * return connection.getResponseCode();
	 * 
	 * } catch (IOException e) { log.error(getClass().getName() +
	 * "::doPostRequest: Unable to do post request."); return null; } }
	 * 
	 * public Integer doDeleteRequest(HttpURLConnection connection, String
	 * acceptLanguage) { try {
	 * 
	 * connection.setRequestMethod("DELETE");
	 * connection.setRequestProperty("Accept-Language", acceptLanguage == null ?
	 * CommonConstants.ENGLISH : acceptLanguage); return
	 * connection.getResponseCode();
	 * 
	 * } catch (IOException ex) { // Something is wrong
	 * log.error(getClass().getName() +
	 * "::doGetRequest: Unable to do get request."); return null; } }
	 * 
	 * public Integer doPostRequestForFileUpload(String requestUrl,
	 * List<MultipartFile> files, String acceptLanguage) { try { CloseableHttpClient
	 * httpClient = HttpClientBuilder.create().build(); HttpPost post = new
	 * HttpPost(requestUrl); post.setHeader("Accept-Language", acceptLanguage);
	 * 
	 * MultipartEntityBuilder multipartEntity = MultipartEntityBuilder.create()
	 * .setCharset(Charset.forName("UTF-8")); files.forEach(file -> { try {
	 * ContentType fileType = ContentType.create(file.getContentType());
	 * multipartEntity.addPart(file.getName(), new ByteArrayBody(file.getBytes(),
	 * fileType, file.getOriginalFilename())); } catch (IOException e) {
	 * e.printStackTrace(); } }); post.setEntity(multipartEntity.build());
	 * 
	 * // return connection.getResponseCode(); return
	 * httpClient.execute(post).getStatusLine().getStatusCode();
	 * 
	 * } catch (IOException e) { log.error(getClass().getName() +
	 * "::doPostRequestForFileUpload: Unable to do post request."); return null; } }
	 */
	public String getResponse(HttpURLConnection connection, boolean success) {
		try {
			String readLine = null;
			BufferedReader in = null;
			if (success) {
				in = new BufferedReader(new InputStreamReader(connection.getInputStream(), "UTF-8"));
			} else {
				in = new BufferedReader(new InputStreamReader(connection.getErrorStream(), "UTF-8"));
			}

			StringBuffer response = new StringBuffer();
			while ((readLine = in.readLine()) != null) {
				response.append(readLine);
			}
			in.close();
			// return the Json string
			return response.toString();

		} catch (Exception ex) {
			log.error(getClass().getName() + "::getResponse: Unable to get responsing json string.");
			return null;
		}
	}

}
