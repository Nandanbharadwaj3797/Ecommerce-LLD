package services.filterService;

import models.Product;

import java.util.List;
import java.util.stream.Collectors;

public class BrandFilterCriteria implements Criteria {
    private final String brand;

    public BrandFilterCriteria(String brand) {
        this.brand = brand;
    }

    @Override
    public List<Product> satisfy(List<Product> products) {
        return products.stream()
                .filter(product -> product.getBrand().getName().equalsIgnoreCase(this.brand))
                .collect(Collectors.toList());
    }
}