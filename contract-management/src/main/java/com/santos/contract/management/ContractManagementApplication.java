package com.santos.contract.management; // <-- minha classe pertence a esse pacote

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication 
/* essa anotação é equivalente a usar as três anotações abaixo juntas: 
	@Configuration
	@EnableAutoConfiguration
	@ComponentScan */
public class ContractManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContractManagementApplication.class, args);
	}

}
