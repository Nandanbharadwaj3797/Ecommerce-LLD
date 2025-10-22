package services.filterService;

import models.Product;

import java.util.List;
import java.util.stream.Collectors;

public class OrFilterCriteria implements Criteria {
    private final List<Criteria> criteriaList;

    public OrFilterCriteria(List<Criteria> criteriaList) { // [new BrandFilterCriteria("Apple"), new BrandFilterCriteria("Samsung")]
        this.criteriaList = criteriaList;
    }

    @Override
    public List<Product> satisfy(List<Product> products) {
        // products -> [{id: 1, brand: "Apple"}, {id: 2, brand: "Samsung"}, {id: 3, brand: "OnePlus"}]
        // go to every single product

        // make that product pass through any single criteria

        // and if the product fails all the criteria then dont add in the final answer

        return products.stream().filter(product -> criteriaList.stream().anyMatch(
                criteria -> !criteria.satisfy(List.of(product)).isEmpty()
        )).collect(Collectors.toList());

    }
}

// brand == apple or brand == samsung

// li [new BrandFilterCriteria("Apple"), new BrandFilterCriteria("Samsung")]

// satisfy(li)