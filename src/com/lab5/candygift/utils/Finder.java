package utils;

import model.Candy;
import exceptions.NotFoundException;

/**
 * Utilities for searching candies in a gift.
 */
public final class Finder {
    private Finder() {}

    /**
     * Find the first candy in the array with chocolate content in the specified range.
     *
     * @param candies array of candies to search (cannot be null)
     * @param minPercent minimum chocolate percentage (0..100)
     * @param maxPercent maximum chocolate percentage (0..100)
     * @return first found candy matching the range
     * @throws IllegalArgumentException if candies == null or range is invalid
     * @throws NotFoundException if no candy found in the specified range
     */
    public static Candy findFirstByChocolatePercentRange(Candy[] candies, double minPercent, double maxPercent) throws NotFoundException {
        if (candies == null) throw new IllegalArgumentException("candies must not be null");
        if (minPercent < 0 || maxPercent > 100 || minPercent > maxPercent) {
            throw new IllegalArgumentException("Invalid percentage range");
        }
        for (Candy c : candies) {
            if (c == null) continue;
            double p = c.getChocolatePercent();
            if (p >= minPercent && p <= maxPercent) return c;
        }
        throw new NotFoundException(String.format("No candy found with chocolate percent in [%.1f, %.1f]", minPercent, maxPercent));
    }
}
