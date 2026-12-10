package mk.ukim.finki.wp2026.service.impl;

import mk.ukim.finki.wp2026.model.Product;
import mk.ukim.finki.wp2026.service.PriceCalculator;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LevelDiscountPriceCalculator implements PriceCalculator {
    @Override
    public Double calculateTotal(List<Product> products) {
        return products.stream()
                .mapToDouble(product -> switch (product.getLevel()) {
                    case DISCOUNT -> product.getPrice() * 0.8;
                    default -> product.getPrice();
                })
                .sum();
    }
}
