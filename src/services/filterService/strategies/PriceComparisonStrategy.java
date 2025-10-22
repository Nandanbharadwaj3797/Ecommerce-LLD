package services.filterService.strategies;

public interface PriceComparisonStrategy {

   public boolean compare(double productPrice,double filterPrice);
}
