package utils;

import model.Candy;
import java.util.Comparator;

/**
 * Set of standard comparators for sorting candies.
 */
public final class Sorter {
    private Sorter() {}

    /**
     * Create a comparator for sorting candies by weight (ascending).
     *
     * @return comparator for sorting by weight (from smaller to larger)
     */
    public static Comparator<Candy> byWeightAsc() {
        return Comparator.comparingDouble(Candy::getWeightGrams);
    }

    /**
     * Create a comparator for sorting candies by price (ascending).
     *
     * @return comparator for sorting by price (from smaller to larger)
     */
    public static Comparator<Candy> byPriceAsc() {
        return Comparator.comparingDouble(Candy::getPriceUAH);
    }

    /**
     * Create a comparator for sorting candies by chocolate content (ascending).
     *
     * @return comparator for sorting by chocolate percentage (from smaller to larger)
     */
    public static Comparator<Candy> byChocolatePercentAsc() {
        return Comparator.comparingDouble(Candy::getChocolatePercent);
    }
}

