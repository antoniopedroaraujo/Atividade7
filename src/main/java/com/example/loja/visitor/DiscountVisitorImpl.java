package com.example.loja.visitor;

import com.example.loja.model.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class DiscountVisitorImpl implements DiscountVisitor {

    // Regras:
    // - Acessórios de luxo: desconto fixo de 200,00 (R$200)
    // - Calçados: desconto de 15% do preço
    // - Vestuário: desconto total = 20% do preço + R$30,00

    @Override
    public BigDecimal visit(Clothing clothing) {
        BigDecimal price = clothing.getPrice();
        BigDecimal twentyPercent = price.multiply(new BigDecimal("0.20"));
        BigDecimal discount = twentyPercent.add(new BigDecimal("30.00"));
        if (discount.compareTo(price) > 0) {
            return price.setScale(2, RoundingMode.HALF_UP); // não exceder o preço
        }
        return discount.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal visit(Footwear footwear) {
        BigDecimal price = footwear.getPrice();
        BigDecimal discount = price.multiply(new BigDecimal("0.15"));
        if (discount.compareTo(price) > 0) {
            return price.setScale(2, RoundingMode.HALF_UP);
        }
        return discount.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal visit(LuxuryAccessory accessory) {
        BigDecimal price = accessory.getPrice();
        BigDecimal discount = new BigDecimal("200.00");
        if (discount.compareTo(price) > 0) {
            return price.setScale(2, RoundingMode.HALF_UP);
        }
        return discount.setScale(2, RoundingMode.HALF_UP);
    }
}
