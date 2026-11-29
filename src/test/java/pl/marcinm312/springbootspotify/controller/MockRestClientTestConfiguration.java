package pl.marcinm312.springbootspotify.controller;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

@TestConfiguration(proxyBeanMethods = false)
class MockRestClientTestConfiguration {

	@Bean
	MockRestServiceServer mockRestServiceServer(RestClient.Builder restClientBuilder) {
		return MockRestServiceServer.bindTo(restClientBuilder).build();
	}

	@Bean
	@Primary
	RestClient mockRestClient(RestClient.Builder restClientBuilder, MockRestServiceServer mockRestServiceServer) {
		return restClientBuilder.build();
	}
}
