import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        // Count occurrences of each factor.
        int[] freq = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // Calculate maximum free copies each item type can unlock.
        int[] freeCount = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            int count = 0;

            for (int multiple = f; multiple <= n; multiple += f) {
                count += freq[multiple];
            }

            freeCount[f] = count - 1; // exclude itself
        }

        // Group bonus copies by price.
        TreeMap<Integer, Long> bonus = new TreeMap<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            // A bonus copy costing more than 2 * minPrice
            // is never better than buying 2 regular copies.
            if (price <= 2L * minPrice && freeCount[factor] > 0) {
                bonus.put(
                    price,
                    bonus.getOrDefault(price, 0L) + freeCount[factor]
                );
            }
        }

        long remaining = budget;
        long bonusCopies = 0;

        // Buy the cheapest bonus copies first.
        for (Map.Entry<Integer, Long> entry : bonus.entrySet()) {
            int price = entry.getKey();
            long available = entry.getValue();

            long canBuy = remaining / price;
            long take = Math.min(available, canBuy);

            bonusCopies += take;
            remaining -= take * price;

            if (take < available) {
                break;
            }
        }

        // Spend remaining budget on regular copies
        // at the cheapest item price.
        long regularCopies = remaining / minPrice;

        return (int) (2 * bonusCopies + regularCopies);
    }
}