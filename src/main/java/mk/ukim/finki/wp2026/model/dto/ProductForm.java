package mk.ukim.finki.wp2026.model.dto;

import mk.ukim.finki.wp2026.model.enums.ProductLevel;

public record ProductForm (String name, double price, Integer quantity, ProductLevel level, Long categoryId, Long manufacturerId) {

}
