package io.spring.sample.ws.client;

import io.spring.sample.ws.client.wsdl.GetCountryRequest;
import io.spring.sample.ws.client.wsdl.GetCountryResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

class CountryClient extends WebServiceGatewaySupport {

	private static final Logger log = LoggerFactory.getLogger(CountryClient.class);

	public GetCountryResponse getCountry(String country) {
		GetCountryRequest request = new GetCountryRequest();
		request.setName(country);
		log.info("Requesting location for " + country);

		return (GetCountryResponse) getWebServiceTemplate().marshalSendAndReceive(
				"http://localhost:8080/services/countries", request,
				new SoapActionCallback("https://spring.io/guides/gs-producing-web-service/GetCountryRequest"));
	}

}
