package ca.gc.hc.sdp.client;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

import feign.Retryer;
import org.apache.http.ssl.SSLContexts;
import org.apache.http.conn.ssl.TrustSelfSignedStrategy;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.support.SpringEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.common.dtos.ScanResponseDTO;
import ca.gc.hc.sdp.common.dtos.ScanResultDTO;
import ca.gc.hc.sdp.config.FeignCustomErrorDecoder;
import feign.Client;
//import feign.Logger;
import feign.codec.Encoder;
import feign.codec.ErrorDecoder;
import feign.form.spring.SpringFormEncoder;

@FeignClient(name = "clamAvClient", url = "${operation.clamAVURL}", configuration = ca.gc.hc.sdp.client.ClamAvClient.Configuration.class)
public interface ClamAvClient {
	@GetMapping(value = "/health")
	String isHealthy();

	@GetMapping(value = "/scan/{sha256}")
	ScanResultDTO checkScanCache(@PathVariable("sha256") String sha256);

	@PostMapping(value = "/scan", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	ScanResponseDTO scanFiles(@RequestPart("multipleFiles") MultipartFile[] files);

	class Configuration {
		@Bean
		public ErrorDecoder errorDecoder() {
			return new FeignCustomErrorDecoder();
		}
		/*
		 * @Bean Logger.Level feignLoggerLevel() { return Logger.Level.FULL; }
		 */
		@Bean
		public Client feignClient() {
			return new Client.Default(getSSLSocketFactory(), new org.apache.http.conn.ssl.NoopHostnameVerifier());
		}

		private SSLSocketFactory getSSLSocketFactory() {
			try {
				SSLContext sslContext = SSLContexts.custom().loadTrustMaterial(null, new TrustSelfSignedStrategy())
						.build();
				return sslContext.getSocketFactory();
			} catch (Exception ex) {
				throw new RuntimeException(ex);
			}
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
