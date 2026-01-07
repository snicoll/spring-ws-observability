package io.spring.sample.ws.client;

import io.spring.sample.ws.client.wsdl.GetCountryResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
class CountryClientInvoker {

	private static final Logger logger = LoggerFactory.getLogger(CountryClientInvoker.class);

	private static final List<String> COUNTRY_NAMES = List.of("Spain", "Poland", "Does-Not-Exist");

	private static final Random random = new Random();

	private final CountryClient countryClient;

	CountryClientInvoker(CountryClient countryClient) {
		this.countryClient = countryClient;
	}

	@Scheduled(fixedRateString = "1s")
	public void lookup() {
		String country = getRandomCountryName();
		GetCountryResponse response = countryClient.getCountry(country);
		if (response.getCountry() != null) {
			logger.info("Country [%s] has currency [%s].".formatted(country, response.getCountry().getCurrency()));
		}
		else {
			logger.error("Country [%s] not found.".formatted(country));
		}
	}

	private String getRandomCountryName() {
		return COUNTRY_NAMES.get(random.nextInt(COUNTRY_NAMES.size()));
	}

}
