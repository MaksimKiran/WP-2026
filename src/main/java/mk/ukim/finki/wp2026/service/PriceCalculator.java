package mk.ukim.finki.wp2026.service;

import mk.ukim.finki.wp2026.model.Product;

import java.util.List;

public interface PriceCalculator {
    Double calculateTotal(List<Product> products);
}
