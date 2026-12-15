package com.marczc.dam2springbootpractica9;

import com.marczc.dam2springbootpractica9.test.TestPractica9;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Dam2SpringbootPractica9Application {

    public static void main(String[] args) {
        SpringApplication.run(Dam2SpringbootPractica9Application.class, args);
    }

    @Bean
    public CommandLineRunner run (TestPractica9 tfRunner){
        return args -> {
            tfRunner.ejecutar();
        };
    }

}
