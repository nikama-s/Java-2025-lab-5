import model.Candy;
import exceptions.GiftOverflowException;
import java.util.Arrays;
import java.util.Comparator;

/**
 * Children's gift class — contains an internal Candy[] array.
 * Provides operations: add candy, total weight, sorting, search.
 */
public class Gift {
    private Candy[] candies;
    private int size; // current count

    /**
     * Create a gift with maximum capacity.
     *
     * @param capacity maximum number of candies (array size)
     * @throws IllegalArgumentException if capacity <= 0
     */
    public Gift(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be > 0");
        this.candies = new Candy[capacity];
        this.size = 0;
    }

    /**
     * Add a candy to the gift.
     *
     * @param candy candy to add (cannot be null)
     * @throws IllegalArgumentException if candy == null
     * @throws GiftOverflowException if the gift is full
     */
    public void addCandy(Candy candy) {
        if (candy == null) throw new IllegalArgumentException("Candy must not be null");
        if (size >= candies.length) {
            throw new GiftOverflowException("Gift is full (capacity=" + candies.length + ")");
        }
        candies[size++] = candy;
    }

    /**
     * Return a copy of the occupied positions array.
     *
     * @return array of candies (copy, cannot be null)
     */
    public Candy[] getCandies() {
        return Arrays.copyOf(candies, size);
    }

    /**
     * Calculate total weight of the gift in grams.
     *
     * @return total weight of all candies in grams
     */
    public double totalWeightGrams() {
        double sum = 0;
        for (int i = 0; i < size; i++) sum += candies[i].getWeightGrams();
        return sum;
    }

    /**
     * Calculate total price of the gift in UAH.
     *
     * @return total price of all candies in UAH
     */
    public double totalPriceUAH() {
        double sum = 0;
        for (int i = 0; i < size; i++) sum += candies[i].getPriceUAH();
        return sum;
    }

    /**
     * Sort candies by the given comparator (mutates internal array).
     * Uses only occupied elements.
     *
     * @param comparator comparator for sorting (cannot be null)
     * @throws IllegalArgumentException if comparator == null
     */
    public void sort(Comparator<Candy> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator must not be null");
        }
        Candy[] active = getCandies();
        Arrays.sort(active, comparator);
        // replace internal array (clear remaining fields)
        Arrays.fill(candies, null);
        System.arraycopy(active, 0, candies, 0, active.length);
        size = active.length;
    }
}

