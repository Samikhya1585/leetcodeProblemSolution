import java.util.Map;
import java.util.TreeMap;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] factorCount = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            factorCount[item[0]]++;
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
        }

        int[] multiplesCount = new int[n + 1];
        TreeMap<Long, Long> bonusByPrice = new TreeMap<>();

        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];

            if (price >= 2 * minPrice) {
                continue;
            }

            if (multiplesCount[factor] == 0) {
                int sum = 0;
                for (int mult = factor; mult <= n; mult += factor) {
                    sum += factorCount[mult];
                }
                multiplesCount[factor] = sum;
            }

            long freeTargets = multiplesCount[factor] - 1L;
            if (freeTargets > 0) {
                bonusByPrice.merge(price, freeTargets, Long::sum);
            }
        }

        long totalItems = 0;
        long remainingBudget = budget;

        for (Map.Entry<Long, Long> entry : bonusByPrice.entrySet()) {
            long price = entry.getKey();
            if (remainingBudget < price) {
                break;
            }
            long maxByCapacity = entry.getValue();
            long maxByBudget = remainingBudget / price;
            long buyCount = Math.min(maxByCapacity, maxByBudget);

            remainingBudget -= buyCount * price;
            totalItems += buyCount * 2L;
        }

        totalItems += remainingBudget / minPrice;
        return (int) totalItems;
    }
}
