package br.com.diegossilva.dsbank.utils;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
@ConfigurationProperties(prefix = "dsbank.config.mongodb")
public class MongoDBProperties {
	
	
	private String connectionString;
	private String databaseString;
	private String collectionString;
	
	public String[] setVariaveisConexao() {
		
		String[] varsConex = new String[3];
		
		varsConex[0] = connectionString;
		varsConex[1] = databaseString;
		varsConex[2] = collectionString;
		
		return varsConex;
		
	}
   
	
}
