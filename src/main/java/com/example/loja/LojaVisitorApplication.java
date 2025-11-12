package com.example.loja;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.loja.model.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class LojaVisitorApplication {

    // Bean com catálogo de produtos em memória (instanciados em tempo de execução)
    @Bean
    public List<Product> productCatalog() {
        List<Product> list = new ArrayList<>();

        // Vestuário
        list.add(new Clothing("V001", "Suéter", new BigDecimal("199.90"), "/images/sueter.jpg"));
        list.add(new Clothing("V002", "Camisa", new BigDecimal("89.50"), "/images/camisa.jpg"));

        // Calçados
        list.add(new Footwear("C001", "Tênis", new BigDecimal("299.90"), "/images/tenis.jpg"));
        list.add(new Footwear("C002", "Bota de Couro", new BigDecimal("450.00"), "/images/bota.jpg"));

        // Acessórios de luxo
        list.add(new LuxuryAccessory("A001", "Relógio de Luxo", new BigDecimal("1500.00"), "/images/relogio.jpg"));
        list.add(new LuxuryAccessory("A002", "Bolsa de Marca", new BigDecimal("850.00"), "/images/bolsa.jpg"));

        return list;
    }

    public static void main(String[] args) {
        SpringApplication.run(LojaVisitorApplication.class, args);
    }
}
