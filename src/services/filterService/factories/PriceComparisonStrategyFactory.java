package services.filterService.factories;

import services.filterService.strategies.GreaterThanStrategy;
import services.filterService.strategies.LessThanStrategy;
import services.filterService.strategies.PriceComparisonStrategy;
import utils.Operator;

public class PriceComparisonStrategyFactory {

    public static PriceComparisonStrategy create(Operator comparisonType) {
        if (comparisonType.equals(Operator.GREATER_THAN)) {
            return new GreaterThanStrategy();
        } else if (comparisonType.equals(Operator.LESS_THAN)) {
            return new LessThanStrategy();
        }
        return null;
    }
}