package services.filterService;

import models.Product;
import services.filterService.strategies.PriceComparisonStrategy;

import java.util.List;
import java.util.stream.Collectors;

public class PriceFilterCriteria implements Criteria {

    private final double price;
    private final PriceComparisonStrategy comparisonStrategy;

    public PriceFilterCriteria(double price, PriceComparisonStrategy comparisonStrategy) {
        this.price = price;
        this.comparisonStrategy = comparisonStrategy;
    }

    @Override
    public List<Product> satisfy(List<Product> products) {
        return products.stream()
                .filter(product -> comparisonStrategy.compare(product.getPrice(),this.price))
                .collect(Collectors.toList());
    }
}