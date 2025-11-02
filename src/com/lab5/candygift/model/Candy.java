package model;

import exceptions.InvalidParameterException;

/**
 * Abstract base class for candy/sweets.
 * Contains common properties: name, weight (g), price (UAH), chocolate content (%).
 */
public abstract class Candy {
    private final String name;
    private final double weightGrams;
    private final double priceUAH;
    private final double chocolatePercent; // from 0 to 100

    /**
     * Constructor for the base candy class.
     *
     * @param name candy name
     * @param weightGrams weight in grams (>0)
     * @param priceUAH price in UAH (>=0)
     * @param chocolatePercent percentage of chocolate in composition (0..100)
     * @throws InvalidParameterException if parameters are invalid
     */
    public Candy(String name, double weightGrams, double priceUAH, double chocolatePercent) {
        if (name == null || name.isBlank()) {
            throw new InvalidParameterException("Name must be non-empty");
        }
        if (weightGrams <= 0) {
            throw new InvalidParameterException("Weight must be positive");
        }
        if (priceUAH < 0) {
            throw new InvalidParameterException("Price must be non-negative");
        }
        if (chocolatePercent < 0 || chocolatePercent > 100) {
            throw new InvalidParameterException("Chocolate percent must be in [0,100]");
        }

        this.name = name;
        this.weightGrams = weightGrams;
        this.priceUAH = priceUAH;
        this.chocolatePercent = chocolatePercent;
    }

    /**
     * Get the candy name.
     *
     * @return candy name
     */
    public String getName() {
        return name;
    }

    /**
     * Get the candy weight in grams.
     *
     * @return weight in grams
     */
    public double getWeightGrams() {
        return weightGrams;
    }

    /**
     * Get the candy price in UAH.
     *
     * @return price in UAH
     */
    public double getPriceUAH() {
        return priceUAH;
    }

    /**
     * Get the chocolate content percentage in the candy.
     *
     * @return chocolate percentage (0..100)
     */
    public double getChocolatePercent() {
        return chocolatePercent;
    }

    /**
     * Returns a string representation of the candy for display.
     *
     * @return string with information about the candy
     */
    @Override
    public String toString() {
        return String.format("%s [wt=%.1fg, price=%.2fUAH, choc=%.1f%%]", name, weightGrams, priceUAH, chocolatePercent);
    }
}
