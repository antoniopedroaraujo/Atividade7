package com.example.loja.model;

import java.math.BigDecimal;
import com.example.loja.visitor.DiscountVisitor;

public class Footwear extends Product {
    public Footwear(String code, String name, BigDecimal price, String path) {
        super(code, name, price, path);
    }

    @Override
    public BigDecimal accept(DiscountVisitor visitor) {
        return visitor.visit(this);
    }
}
