package br.com.diegossilva.dsbank.command.service;

import static com.mongodb.client.model.Filters.eq;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.json.JsonMode;
import org.bson.json.JsonWriterSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.stereotype.Service;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Updates;

import static com.mongodb.client.model.Updates.set;

import br.com.diegossilva.dsbank.entity.Conta;
import br.com.diegossilva.dsbank.entity.Historico;
import br.com.diegossilva.dsbank.utils.MongoDBProperties;

@Service
public class ContaCommandService {
	
	@Autowired
	private MongoDBProperties props;
	
	private MongoClient mongoClient;
	
	MongoDatabase database;
	
	public String depositar(String login, double valor) {
		
		String msg = "";
		
		String[] varsConexao = props.setVariaveisConexao();
		
		double valorAtual = 0.00;
		
		try {
			mongoClient = MongoClients.create(varsConexao[0]);
			database = mongoClient.getDatabase(varsConexao[1]);
	        System.out.println("Bem-vindo ao MongoDB!");
	    } catch (Exception e) {
	        msg = "Banco indisponível";
	        return msg;
	    }
		
		MongoCollection<Document> collection = database.getCollection(varsConexao[2]);
		
		Document document = collection.find(eq("login", login)).first();
		
		Conta conta = new Conta();
	    conta.setSaldoTotal(document.getDouble("SaldoTotal"));
	    
	    if(conta.getSaldoTotal() < 0) {
	    	conta.setSaldoTotal(conta.getSaldoTotal() + (valor - (valor * 0.02)));
	    } else {
	    	conta.setSaldoTotal(conta.getSaldoTotal() + valor);
	    }
	    
	    Historico h = new Historico();
	    h.setData(new Date(System.currentTimeMillis()));
	    h.setType("depósito");
	    h.setValor(valor);

	    Document historicoDoc = new Document()
	        .append("data", h.getData())
	        .append("acao", h.getType())
	        .append("valor", h.getValor());
	    
	    collection.updateOne(eq("login", login), set("SaldoTotal", conta.getSaldoTotal()));
	    collection.updateOne(eq("login", login),
	    	    Updates.push("Historico", historicoDoc));
	    msg = "Depósito efetuado. Atualizado com sucesso.";
		
		return msg;
		
	}
	
	public String sacar(String login, double valor) {
		
		String msg = "";
		
		String[] varsConexao = props.setVariaveisConexao();
		
		double valorAtual = 0.00;
		
		try {
			mongoClient = MongoClients.create(varsConexao[0]);
			database = mongoClient.getDatabase(varsConexao[1]);
	        System.out.println("Bem-vindo ao MongoDB!");
	    } catch (Exception e) {
	        msg = "Banco indisponível";
	        return msg;
	    }
		
		MongoCollection<Document> collection = database.getCollection(varsConexao[2]);
		
		Document document = collection.find(eq("login", login)).first();
		
		Conta conta = new Conta();
	    conta.setSaldoTotal(document.getDouble("SaldoTotal"));
	    
	    
	    conta.setSaldoTotal(conta.getSaldoTotal() - valor);
	    
	    Historico h = new Historico();
	    h.setData(new Date(System.currentTimeMillis()));
	    h.setType("saque");
	    h.setValor(valor);

	    Document historicoDoc = new Document()
	        .append("data", h.getData())
	        .append("acao", h.getType())
	        .append("valor", h.getValor());
	    
	    collection.updateOne(eq("login", login), set("SaldoTotal", conta.getSaldoTotal()));
	    collection.updateOne(eq("login", login),
	    	    Updates.push("Historico", historicoDoc));
	    msg = "Depósito efetuado. Atualizado com sucesso.";
		
		return msg;
		
	}
	
	public void saldoZero(String login) {
		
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
		
		List<Historico> historico = new ArrayList<Historico>();
		
		Conta c = new Conta();
		
		c.setHistorico(historico);
		c.setSaldoTotal(0.00);

	    Document doc = new Document("login", login)
	            .append("SaldoTotal", c.getSaldoTotal())
	            .append("Historico", c.getHistorico());
	    collection.insertOne(doc);
	    
	    System.out.println("Conta criada");
		
	}

}
