
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        // Count frequency of each factor
        int[] freq = new int[n + 1];

        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count how many item types have factors
        // divisible by each factor
        int[] multiples = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                multiples[i] += freq[j];
            }
        }

        // Store profitable bonus opportunities:
        // [price, number of available bonus copies]
        List<int[]> candidates = new ArrayList<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            int gain = multiples[factor] - 1;

            if (gain > 0 && 2L * minPrice > price) {
                candidates.add(new int[]{price, gain});
            }
        }

        // Buy cheaper bonus opportunities first
        candidates.sort((a, b) ->
            Integer.compare(a[0], b[0])
        );

        long ans = 0;
        long remaining = budget;

        for (int[] candidate : candidates) {
            int price = candidate[0];
            int gain = candidate[1];

            long buy = Math.min(gain, remaining / price);

            // Each purchase gives 2 total items
            ans += buy * 2;
            remaining -= buy * price;
        }

        // Spend remaining budget on cheapest item
        ans += remaining / minPrice;

        return (int) ans;
    }
}
