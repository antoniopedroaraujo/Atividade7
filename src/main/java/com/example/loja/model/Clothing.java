package com.example.loja.model;

import java.math.BigDecimal;
import com.example.loja.visitor.DiscountVisitor;

public class Clothing extends Product {
    public Clothing(String code, String name, BigDecimal price, String path) {
        super(code, name, price, path);
    }

    @Override
    public BigDecimal accept(DiscountVisitor visitor) {
        return visitor.visit(this);
    }
}
