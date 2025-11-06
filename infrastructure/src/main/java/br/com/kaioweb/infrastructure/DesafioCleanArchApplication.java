package br.com.kaioweb.infrastructure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class DesafioCleanArchApplication {
    public static void main(String[] args) {
        SpringApplication.run(DesafioCleanArchApplication.class, args);
    }
}