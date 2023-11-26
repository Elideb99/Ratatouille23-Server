package com.youract.springserver;

import com.youract.springserver.model.admin.Amministratore;
import com.youract.springserver.model.admin.AmministratoreRepository;
import com.youract.springserver.model.dipendente.Dipendente;
import com.youract.springserver.model.dipendente.DipendenteDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@SpringBootApplication(scanBasePackages = "com.youract.springserver")
@EnableAutoConfiguration
public class SpringServerApplication{

	public static void main(String[] args) {

		SpringApplication.run(SpringServerApplication.class, args);

	}

}
