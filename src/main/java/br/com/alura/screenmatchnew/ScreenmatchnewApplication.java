package br.com.alura.screenmatchnew;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.alura.screenmatchnew.model.DadosSerie;
import br.com.alura.screenmatchnew.service.ConsumoApi;
import br.com.alura.screenmatchnew.service.ConverteDados;

@SpringBootApplication
public class ScreenmatchnewApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchnewApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ConsumoApi consumoApi = new ConsumoApi();
		var json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=269bf3f2");
		System.out.println(json);
		ConverteDados converteDados = new ConverteDados();
		var dadosSerie = converteDados.obterDados(json, DadosSerie.class);
		System.out.println(dadosSerie);	
	}

}
