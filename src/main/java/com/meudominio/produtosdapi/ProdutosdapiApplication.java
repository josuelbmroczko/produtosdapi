package com.meudominio.produtosdapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class ProdutosdapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProdutosdapiApplication.class, args);
	}

}
