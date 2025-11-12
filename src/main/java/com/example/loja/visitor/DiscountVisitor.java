package com.example.loja.visitor;

import com.example.loja.model.*;

import java.math.BigDecimal;

public interface DiscountVisitor {
    BigDecimal visit(Clothing clothing);
    BigDecimal visit(Footwear footwear);
    BigDecimal visit(LuxuryAccessory accessory);
}
