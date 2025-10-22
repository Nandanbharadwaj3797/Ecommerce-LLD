package services.filterService;

import models.Product;

import java.util.List;
import java.util.stream.Collectors;

public class AndFilterCriteria implements Criteria{

    private final List<Criteria> criteriaList;

    public AndFilterCriteria(List<Criteria> criteriaList) {
        this.criteriaList = criteriaList;
    }

    @Override
    public List<Product> satisfy(List<Product> products) {
        // go to every single product

        // make that product pass through every single criteria

        // and if the product fails even one of them then dont add them in the answer

        return products.stream()
                .filter(product -> criteriaList.stream().noneMatch(
                        criteria -> criteria.satisfy(List.of(product)).isEmpty()
                ))
                .collect(Collectors.toList());

    }
}