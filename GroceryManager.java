/**
 * GroceryManager program.
 * Manages grocery inventory using parallel arrays.
 */
public class GroceryManager {

    public static void main(String[] args) {

        // Parallel arrays maintained in main (as required)
        String[] itemNames = new String[10];
        double[] itemPrices = new double[10];
        int[] itemStocks = new int[10];

        // No extra logic needed for Task 1
    }

    /**
     * Prints all non-empty grocery items with price and stock.
     *
     * @param names array of item names
     * @param prices array of item prices
     * @param stocks array of item stock counts
     */
    public static void printInventory(String[] names, double[] prices, int[] stocks) {

        for (int i = 0; i < names.length; i++) {

            if (names[i] != null) {

                System.out.println("Item: " + names[i]
                        + " | Price: $" + prices[i]
                        + " | Stock: " + stocks[i]);

            } else {
                // Do nothing for empty slots
            }
        }
    }
}