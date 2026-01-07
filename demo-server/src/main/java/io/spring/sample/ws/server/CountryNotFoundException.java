package io.spring.sample.ws.server;

public class CountryNotFoundException extends RuntimeException {

	private final String country;

	public CountryNotFoundException(String country) {
		super("Country not found: " + country);
		this.country = country;
	}

	public String getCountry() {
		return this.country;
	}

}
