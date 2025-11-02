package model;

import exceptions.InvalidParameterException;

/**
 * Jelly/jelly candy — usually without chocolate.
 * Concrete subclass of Candy for demonstrating inheritance.
 */
public class JellyCandy extends Candy {
    private final String flavor;

    /**
     * Constructor for jelly candy.
     *
     * @param name candy name
     * @param weightGrams weight in grams (>0)
     * @param priceUAH price in UAH (>=0)
     * @param chocolatePercent percentage of chocolate in composition (0..100)
     * @param flavor flavor of jelly candy (null means "unknown")
     * @throws InvalidParameterException if parameters are invalid
     */
    public JellyCandy(String name, double weightGrams, double priceUAH, double chocolatePercent, String flavor) {
        super(name, weightGrams, priceUAH, chocolatePercent);
        this.flavor = flavor == null ? "unknown" : flavor;
    }

    /**
     * Get the flavor of jelly candy.
     *
     * @return candy flavor or "unknown" if not specified
     */
    public String getFlavor() {
        return flavor;
    }

    /**
     * Returns a string representation of the jelly candy.
     *
     * @return string with information about the jelly candy
     */
    @Override
    public String toString() {
        return super.toString() + " {jelly, flavor=" + flavor + "}";
    }
}

