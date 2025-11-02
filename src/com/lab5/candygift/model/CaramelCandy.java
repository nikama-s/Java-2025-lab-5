package model;

import exceptions.InvalidParameterException;

/**
 * Caramel/toffee — usually not chocolate or contains little chocolate.
 * Concrete subclass of Candy for demonstrating inheritance.
 */
public class CaramelCandy extends Candy {
    private final boolean hasFilling;

    /**
     * Constructor for caramel candy.
     *
     * @param name candy name
     * @param weightGrams weight in grams (>0)
     * @param priceUAH price in UAH (>=0)
     * @param chocolatePercent percentage of chocolate in composition (0..100)
     * @param hasFilling whether the candy has filling
     * @throws InvalidParameterException if parameters are invalid
     */
    public CaramelCandy(String name, double weightGrams, double priceUAH, double chocolatePercent, boolean hasFilling) {
        super(name, weightGrams, priceUAH, chocolatePercent);
        this.hasFilling = hasFilling;
    }

    /**
     * Check if caramel has filling.
     *
     * @return true if caramel has filling, false otherwise
     */
    public boolean hasFilling() {
        return hasFilling;
    }

    /**
     * Returns a string representation of the caramel candy.
     *
     * @return string with information about the caramel candy
     */
    @Override
    public String toString() {
        return super.toString() + " {caramel, filling=" + (hasFilling ? "yes" : "no") + "}";
    }
}

