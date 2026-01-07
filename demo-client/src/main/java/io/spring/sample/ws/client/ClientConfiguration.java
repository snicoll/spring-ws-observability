package io.spring.sample.ws.client;

import io.micrometer.observation.ObservationRegistry;
import org.springframework.boot.webservices.client.WebServiceTemplateBuilder;
import org.springframework.boot.webservices.client.WebServiceTemplateCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.Marshaller;
import org.springframework.oxm.Unmarshaller;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration(proxyBeanMethods = false)
class ClientConfiguration {

	@Bean
	Jaxb2Marshaller marshaller() {
		Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
		marshaller.setContextPath("io.spring.sample.ws.client.wsdl");
		return marshaller;
	}

	@Bean
	WebServiceTemplateCustomizer marshallerCustomizer(Marshaller marshaller, Unmarshaller unmarshaller,
			ObservationRegistry observationRegistry) {
		return (webServiceTemplate) -> {
			webServiceTemplate.setMarshaller(marshaller);
			webServiceTemplate.setUnmarshaller(unmarshaller);
			webServiceTemplate.setObservationRegistry(observationRegistry);
		};
	}

	@Bean
	CountryClient countryClient(WebServiceTemplateBuilder builder) {
		CountryClient client = new CountryClient();
		client.setWebServiceTemplate(builder.build());
		client.setDefaultUri("http://localhost:8080/services");
		return client;
	}

}
