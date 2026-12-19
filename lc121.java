class Solution {
    public int maxProfit(int[] prices) {
        int i, j;
        int max = 0;

        for (i = 0; i < prices.length; i++) {
            for (j = prices.length - 1; j > i; j--) {

                int diff = prices[j] - prices[i];

                if (diff > max) {
                    max = diff;
                }
            }
        }

        return max;
    }
}
