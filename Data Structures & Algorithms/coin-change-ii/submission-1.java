class Solution {

    public int help(int curr, int amount, int[] coins, int[][] dp) {
        if (amount == 0) return 1;
        if (amount < 0 || curr == coins.length) return 0;

        if (dp[curr][amount] != -1) return dp[curr][amount];

        // 1. Take coins[index] (stay at same index)
        int take = help(curr, amount - coins[curr], coins, dp);

        // 2. Skip coins[index] (move to next coin)
        int skip = help(curr + 1, amount, coins, dp);
        
        dp[curr][amount] = take + skip;
        return dp[curr][amount];
    }

    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return help(0, amount, coins, dp);
    }
}
