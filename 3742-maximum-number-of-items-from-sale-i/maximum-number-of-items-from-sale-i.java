class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        // freeCount[i] = number of items j != i such that factor_i divides factor_j
        int[] freeCount = new int[n];
        for (int i = 0; i < n; i++) {
            int f = items[i][0];
            int cnt = 0;
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % f == 0) {
                    cnt++;
                }
            }
            freeCount[i] = cnt;
        }

        // 0/1 Knapsack over activating (buying the 1st copy of) each item type i.
        // Activating item i costs price_i and yields (1 + freeCount[i]) total item copies.
        int NEG_INF = -1_000_000_000;
        int[] dp = new int[budget + 1];
        java.util.Arrays.fill(dp, NEG_INF);
        dp[0] = 0;

        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        for (int i = 0; i < n; i++) {
            int price = items[i][1];
            int gain = 1 + freeCount[i];
            for (int b = budget; b >= price; b--) {
                if (dp[b - price] != NEG_INF) {
                    dp[b] = Math.max(dp[b], dp[b - price] + gain);
                }
            }
        }

        // Any leftover budget after activating items is best spent on additional copies
        // of the cheapest item (since extra copies give 1 copy each and no new freebies).
        int ans = 0;
        for (int spent = 0; spent <= budget; spent++) {
            if (dp[spent] != NEG_INF) {
                int extraCopies = (budget - spent) / minPrice;
                ans = Math.max(ans, dp[spent] + extraCopies);
            }
        }

        return ans;
    }
}