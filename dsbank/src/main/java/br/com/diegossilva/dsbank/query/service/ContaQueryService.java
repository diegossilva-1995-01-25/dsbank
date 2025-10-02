package br.com.diegossilva.dsbank.query.service;

import static com.mongodb.client.model.Filters.eq;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

import br.com.diegossilva.dsbank.command.service.ContaCommandService;
import br.com.diegossilva.dsbank.utils.MongoDBProperties;

@Service
public class ContaQueryService {
	
	@Autowired
	private ContaCommandService serviceCommand;
	
	@Autowired
	private MongoDBProperties props;
	
	private MongoClient mongoClient;
	
	MongoDatabase database;
	
	public String consultarSaldo(String login) {
		
		String extrato = "";
		
		StringBuilder b = new StringBuilder();
		
		String[] varsConexao = props.setVariaveisConexao();
				
		try {
			mongoClient = MongoClients.create(varsConexao[0]);
			database = mongoClient.getDatabase(varsConexao[1]);
	        System.out.println("Bem-vindo ao MongoDB!");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
		MongoCollection<Document> collection = database.getCollection(varsConexao[2]);
		
		FindIterable<Document> documents = collection.find(eq("login", login));
		
	    try (MongoCursor<Document> cursor = documents.iterator()) {
	    	
	        while (cursor.hasNext()) {
	            b.append(cursor.next().toJson());
	        }
	        
	        extrato = b.toString();
	    }
	    
	    if(extrato.equals("")) {
	    	serviceCommand.saldoZero(login);
	    	
	    	documents = collection.find(eq("login", login));
			
		    try (MongoCursor<Document> cursor = documents.iterator()) {
		    	
		        while (cursor.hasNext()) {
		            b.append(cursor.next().toJson());
		        }
		        
		        extrato = b.toString();
		    }
	    	
	    }
		
		return extrato;
		
	}
	
}
