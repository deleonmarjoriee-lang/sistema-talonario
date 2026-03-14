package com.talonario.sistema;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class SistemaTalonarioApplication {

    public static void main(String[] args) {
        SpringApplication.run(SistemaTalonarioApplication.class, args);
    }

}