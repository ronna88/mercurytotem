package br.com.suxberger.mercury.infrastructure.web.storage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.web.multipart.MultipartFile;

import br.com.suxberger.mercury.domain.pessoa.Pessoa;

public class CSVHelper {
	
	public static String TYPE = "application/vnd.ms-excel";
	
	static String[] HEADERs = {"id", "active", "cartao", "matricula", "nome"};
	
	public static boolean hasCSVFormat (MultipartFile file) {
		if (!TYPE.equals(file.getContentType())) {
			return false;
		}
		return true;
	}
	
	public static List<Pessoa> csvToPessoas(InputStream is) {
		try (BufferedReader fileReader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
		        CSVParser csvParser = new CSVParser(fileReader,
		            CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim());) {

		      List<Pessoa> pessoas = new ArrayList<Pessoa>();

		      Iterable<CSVRecord> csvRecords = csvParser.getRecords();

		      for (CSVRecord csvRecord : csvRecords) {
		        Pessoa pessoa = new Pessoa(
		        		csvRecord.get("nome"),
		        		csvRecord.get("matricula"),
		        		csvRecord.get("cartao")
		            );

		        pessoas.add(pessoa);
		      }

		      return pessoas;
		    } catch (IOException e) {
		      throw new RuntimeException("fail to parse CSV file: " + e.getMessage());
		    }
	}

}
