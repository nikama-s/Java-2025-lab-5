package model;

import exceptions.InvalidParameterException;

/**
 * Represents a chocolate candy with chocolate weight structure, etc.
 * Concrete subclass of Candy for demonstrating inheritance.
 */
public class ChocolateCandy extends Candy {
    private final String cocoaOrigin;

    /**
     * Constructor for chocolate candy.
     *
     * @param name candy name
     * @param weightGrams weight in grams (>0)
     * @param priceUAH price in UAH (>=0)
     * @param chocolatePercent percentage of chocolate in composition (0..100)
     * @param cocoaOrigin cocoa origin (null means "unknown")
     * @throws InvalidParameterException if parameters are invalid
     */
    public ChocolateCandy(String name, double weightGrams, double priceUAH, double chocolatePercent, String cocoaOrigin) {
        super(name, weightGrams, priceUAH, chocolatePercent);
        this.cocoaOrigin = cocoaOrigin == null ? "unknown" : cocoaOrigin;
    }

    /**
     * Get the cocoa origin.
     *
     * @return cocoa origin or "unknown" if not specified
     */
    public String getCocoaOrigin() {
        return cocoaOrigin;
    }

    /**
     * Returns a string representation of the chocolate candy.
     *
     * @return string with information about the chocolate candy
     */
    @Override
    public String toString() {
        return super.toString() + " {chocolate, origin=" + cocoaOrigin + "}";
    }
}

