
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        // Count factor frequencies and find minimum price
        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // Calculate free items for each item type
        long[] free = new long[n];

        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            long count = 0;

            for (int j = factor; j <= n; j += factor) {
                count += freq[j];
            }

            free[i] = count - 1;
        }

        // Sort items by price
        long[] order = new long[n];

        for (int i = 0; i < n; i++) {
            order[i] = (long) items[i][1] * (n + 1L) + i;
        }

        Arrays.sort(order);

        long remaining = budget;
        long answer = 0;

        // Greedily buy bonus items
        for (long key : order) {
            int index = (int) (key % (n + 1L));
            long price = items[index][1];

            if (price > 2 * minPrice) {
                break;
            }

            long canBuy = Math.min(
                free[index],
                remaining / price
            );

            answer += 2 * canBuy;
            remaining -= canBuy * price;
        }

        // Buy normal items with remaining budget
        answer += remaining / minPrice;

        return (int) answer;
    }
}
