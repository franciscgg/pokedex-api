package com.franciscgg.pokedex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class PokedexApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(PokedexApiApplication.class, args);
    }
}
