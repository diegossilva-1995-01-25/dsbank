package br.com.diegossilva.dsbank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class DsbankApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsbankApplication.class, args);
	}

}
