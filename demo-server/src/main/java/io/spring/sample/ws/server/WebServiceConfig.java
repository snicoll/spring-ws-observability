package io.spring.sample.ws.server;

import io.micrometer.observation.ObservationRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ws.WebServiceMessageFactory;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import org.springframework.ws.transport.http.WebServiceMessageReceiverHandlerAdapter;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;

@Configuration(proxyBeanMethods = false)
class WebServiceConfig {

	@Bean
	SaajSoapMessageFactory messageFactory() {
		return new SaajSoapMessageFactory();
	}

	@Bean
	WebServiceMessageReceiverHandlerAdapter messageReceiverHandlerAdapter(WebServiceMessageFactory messageFactory,
			ObservationRegistry observationRegistry) {
		WebServiceMessageReceiverHandlerAdapter adapter = new WebServiceMessageReceiverHandlerAdapter();
		adapter.setMessageFactory(messageFactory);
		adapter.setObservationRegistry(observationRegistry);
		return adapter;
	}

	@Bean
	DefaultWsdl11Definition countriesWsdlDefinition(SimpleXsdSchema countries) {
		DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
		wsdl11Definition.setName("countries");
		wsdl11Definition.setPortTypeName("CountriesPort");
		wsdl11Definition.setLocationUri("/services");
		wsdl11Definition.setTargetNamespace("https://spring.io/guides/gs-producing-web-service");
		wsdl11Definition.setSchema(countries);
		return wsdl11Definition;
	}

}
