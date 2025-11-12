package com.example.loja.model;

import java.math.BigDecimal;
import com.example.loja.visitor.DiscountVisitor;

public abstract class Product {
    protected String code;
    protected String name;
    protected BigDecimal price;
    protected String path; // caminho relativo em /static/images

    public Product(String code, String name, BigDecimal price, String path) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.path = path;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public String getPath() { return path; }

    // aceita visitor e retorna valor absoluto do desconto (em reais)
    public abstract BigDecimal accept(DiscountVisitor visitor);
}
