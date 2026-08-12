package com.example.printing;

import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.boot.web.servlet.server.ConfigurableServletWebServerFactory;
import org.springframework.stereotype.Component;

@Component
public class ServerPortCustomizer implements WebServerFactoryCustomizer<ConfigurableServletWebServerFactory> {
	@Override
	public void customize(ConfigurableServletWebServerFactory factory) {
		String port = System.getenv("X_ZOHO_CATALYST_LISTEN_PORT");
		int listenPort;
		System.out.println("Port" + port);
		if (port != null && !port.isEmpty()) {
			System.out.println("Port---" + port);
			listenPort = Integer.parseInt(System.getenv("X_ZOHO_CATALYST_LISTEN_PORT"));
		} else {
			listenPort = 9000;
		}
		System.out.println("listenPort" + listenPort);
		factory.setPort(listenPort);
	}
}
