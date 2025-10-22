import models.Brand;
import models.Category;
import models.Product;
import services.filterService.*;
import services.filterService.factories.PriceComparisonStrategyFactory;
import utils.Operator;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Brand b1 = new Brand("Apple");
        Brand b2 = new Brand("Samsung");
        Brand b3 = new Brand("OnePlus");

        Category c1 = new Category("Electronics");

        Product p1 = new Product("iPhone 12", 799.99, b1, c1);
        Product p2 = new Product("Galaxy S21", 1000.00, b2, c1);
        Product p3 = new Product("OnePlus 9", 699.99, b3, c1);

        List<Product> products = List.of(p1, p2, p3);

        // (brand == apple or brand == samsung)

        Criteria cr1 = new BrandFilterCriteria("Apple");
        Criteria cr2 = new BrandFilterCriteria("Samsung");

        Criteria priceFilterCriteria = new PriceFilterCriteria(999, PriceComparisonStrategyFactory.create(Operator.LESS_THAN));

        Criteria orCriteria = new OrFilterCriteria(List.of(cr1, cr2));


        // (brand == apple or brand == samsung) and price > 999

        Criteria andCriteria = new AndFilterCriteria(List.of(orCriteria, priceFilterCriteria));

        List<Product> filteredProducts = andCriteria.satisfy(products);

        for (Product product : filteredProducts) {
            System.out.println(product.getName());
        }

    }
}