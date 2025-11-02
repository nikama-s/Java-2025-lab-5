import model.*;
import exceptions.*;
import utils.Sorter;
import utils.Finder;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Main class for demonstrating inheritance and polymorphism.
 * Creates a children's gift with various candies and performs operations on them.
 */
public class Main {
    // Student number: 14, C13 = 1
    /**
     * Main method demonstrating the candy gift functionality.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Gift gift = new Gift(10);

        try {
            gift.addCandy(new ChocolateCandy("ChocoDeluxe", 15.0, 12.5, 85.0, "Ghana"));
            gift.addCandy(new CaramelCandy("CaramelJoy", 10.0, 5.0, 5.0, true));
            gift.addCandy(new JellyCandy("BerryJelly", 8.0, 3.2, 0.0, "berry"));
            gift.addCandy(new ChocolateCandy("MilkBite", 12.0, 9.0, 45.0, "Ecuador"));
            gift.addCandy(new CaramelCandy("SoftToffee", 14.0, 6.0, 2.0, false));

            System.out.println("\n--- Initial list of candies in the gift ---");
            Arrays.stream(gift.getCandies()).forEach(System.out::println);

            System.out.printf("\nTotal weight = %.1f g\n", gift.totalWeightGrams());
            System.out.printf("Total price = %.2f UAH\n", gift.totalPriceUAH());

            System.out.println("\n--- Sorting candies by chocolate content (ascending) ---");
            gift.sort(Sorter.byChocolatePercentAsc());
            Arrays.stream(gift.getCandies()).forEach(System.out::println);

            double minChoc = 40.0;
            double maxChoc = 90.0;
            System.out.printf("\nSearching for candy with chocolatePercent in range [%.1f, %.1f]\n", minChoc, maxChoc);
            try {
                var found = Finder.findFirstByChocolatePercentRange(gift.getCandies(), minChoc, maxChoc);
                System.out.println("Found: " + found);
            } catch (NotFoundException nf) {
                System.out.println("No candy found in the specified range: " + nf.getMessage());
            }

            System.out.println("\n--- Demonstration of gift overflow ---");
            Gift small = new Gift(2);
            small.addCandy(new JellyCandy("TinyJelly", 5.0, 1.2, 0.0, "apple"));
            small.addCandy(new CaramelCandy("TinyCaramel", 6.0, 1.5, 0.0, false));
            try {
                small.addCandy(new ChocolateCandy("Overflow", 10.0, 2.0, 20.0, "unknown"));
            } catch (GiftOverflowException goe) {
                System.out.println("Expected exception: " + goe.getMessage());
            }

            interactiveSearch(gift);

        } catch (InvalidParameterException | GiftOverflowException ex) {
            System.out.println("Error creating gift: " + ex.getMessage());
        }
    }

    /**
     * Interactive search method that allows user to input chocolate percentage range.
     *
     * @param gift the gift object to search in
     */
    private static void interactiveSearch(Gift gift) {
        System.out.println("\n--- Interactive search for candy by chocolate content ---");
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter minimum chocolate percentage (0..100): ");
            double min = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Enter maximum chocolate percentage (0..100): ");
            double max = Double.parseDouble(sc.nextLine().trim());
            var found = Finder.findFirstByChocolatePercentRange(gift.getCandies(), min, max);
            System.out.println("Found: " + found);
        } catch (NotFoundException nf) {
            System.out.println("Not found: " + nf.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }
}
