package com.gabryel.security.playground;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringSecurityPlaygroundApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityPlaygroundApplication.class, args);
	}

    @Bean
    CommandLineRunner init(){
        return args -> {
            System.out.println("Aplicação inicializad");
        };
    }

}
