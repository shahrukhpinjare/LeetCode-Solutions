
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        // Count factor frequencies
        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // Precompute free item count for each factor
        long[] free = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            long count = 0;

            for (int j = i; j <= n; j += i) {
                count += freq[j];
            }

            free[i] = count - 1;
        }

        // Sort item indices by price
        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) ->
            Integer.compare(items[a][1], items[b][1])
        );

        long remaining = budget;
        long answer = 0;

        // Buy bonus copies in increasing price order
        for (int index : indices) {
            long price = items[index][1];

            if (price > 2L * minPrice) {
                break;
            }

            int factor = items[index][0];

            long canBuy = Math.min(
                free[factor],
                remaining / price
            );

            answer += 2L * canBuy;
            remaining -= canBuy * price;
        }

        // Buy normal copies using remaining budget
        answer += remaining / minPrice;

        return (int) answer;
    }
}
