package ca.gc.hc.sdp.client;

import java.util.List;

import org.springframework.beans.factory.ObjectFactory;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.support.SpringEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.common.dtos.FileUploadResponse;
import ca.gc.hc.sdp.common.dtos.ScanResponseDTO;
import ca.gc.hc.sdp.config.FeignCustomErrorDecoder;
import feign.Retryer;
import feign.codec.Encoder;
import feign.codec.ErrorDecoder;
import feign.form.spring.SpringFormEncoder;

@FeignClient(name = "fileClient", url = "${operation.baseUrl}", configuration = FileClient.Configuration.class)
public interface FileClient {

	@PostMapping(value = "/responseHub/uploadFiles/{requestorId}/{requestorProfileId}/{eventId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	void uploadFiles(@PathVariable("requestorId") String requestorId,
			@PathVariable("requestorProfileId") String requestorProfileId, @PathVariable("eventId") String eventId,
			@RequestPart("files") List<MultipartFile> files, @RequestHeader("Accept-Language") String language);

	@PostMapping(value = "/requestor/{id}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	void uploadFile(@PathVariable("id") String id, @RequestPart("files") List<MultipartFile> files,
			@RequestHeader("Accept-Language") String language);

	@PostMapping(value = "/rfa/uploadFiles/requestHeader/{requestHeaderId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	ResponseEntity<ScanResponseDTO> uploadAttachmentsByRequestHeaderId(
			@PathVariable("requestHeaderId") final Long requestHeaderId,
			@RequestPart(required = true, value = "multipleFiles") MultipartFile[] files);

	@PostMapping(value = "/rfa/uploadFiles/{requestorId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	ScanResponseDTO uploadAttachments(@PathVariable("requestorId") final String requestorId,
			@RequestPart(required = true, value = "multipleFiles") List<MultipartFile> files);

	@PostMapping(value = "/newresponsehub/uploadFile/{folderId}/{requestorId}/{requestorProfileId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	FileUploadResponse uploadRequestorFile(@PathVariable("folderId") String folderId,
			@PathVariable("requestorId") String requestorId,
			@PathVariable("requestorProfileId") String requestorProfileId, @RequestPart("file") MultipartFile file,
			@RequestHeader("Accept-Language") String language);

	class Configuration {

		@Bean
		public ErrorDecoder errorDecoder() {
			return new FeignCustomErrorDecoder();
		}

		@Bean
		Encoder feignFormEncoder(ObjectFactory<HttpMessageConverters> converters) {
			return new SpringFormEncoder(new SpringEncoder(converters));
		}

		@Bean
		public Retryer feignRetryer() {
			return new Retryer.Default(2000, 10000, 3);
		}
	}
}
