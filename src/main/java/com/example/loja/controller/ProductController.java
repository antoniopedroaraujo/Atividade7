package com.example.loja.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.loja.model.Product;
import com.example.loja.visitor.DiscountVisitor;
import com.example.loja.visitor.DiscountVisitorImpl;
import com.example.loja.dto.ProductResponse;

import java.util.List;
import java.util.stream.Collectors;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private List<Product> productCatalog; // injetado via @Bean em LojaVisitorApplication

    private final DiscountVisitor visitor = new DiscountVisitorImpl();

    @CrossOrigin(origins = "*")
    @GetMapping("/products")
    public List<ProductResponse> getProducts(@RequestParam(required = false, defaultValue = "all") String category) {
        List<Product> filtered;
        String cat = category == null ? "all" : category.toLowerCase().trim();

        switch (cat) {
            case "vestuario":
                filtered = productCatalog.stream().filter(p -> p instanceof com.example.loja.model.Clothing).collect(Collectors.toList());
                break;
            case "calcados":
                filtered = productCatalog.stream().filter(p -> p instanceof com.example.loja.model.Footwear).collect(Collectors.toList());
                break;
            case "acessorios":
                filtered = productCatalog.stream().filter(p -> p instanceof com.example.loja.model.LuxuryAccessory).collect(Collectors.toList());
                break;
            default:
                filtered = productCatalog;
                break;
        }

        return filtered.stream().map(p -> {
            BigDecimal discount = p.accept(visitor);
            BigDecimal finalPrice = p.getPrice().subtract(discount);
            if (finalPrice.compareTo(BigDecimal.ZERO) < 0) finalPrice = BigDecimal.ZERO;
            // padroniza scale
            discount = discount.setScale(2, java.math.RoundingMode.HALF_UP);
            finalPrice = finalPrice.setScale(2, java.math.RoundingMode.HALF_UP);
            return new ProductResponse(p.getCode(), p.getName(), p.getPrice().setScale(2, java.math.RoundingMode.HALF_UP), discount, finalPrice, p.getPath());
        }).collect(Collectors.toList());
    }
}
