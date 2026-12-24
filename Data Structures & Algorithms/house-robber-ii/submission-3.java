class Solution {

    public int helper(int curr, int tookFirst, int[] nums, int[][] dp) {
        if (curr >= nums.length) return 0;

        // If we are at the last house and we took the first house, we can't rob it
        if (curr == nums.length - 1 && tookFirst == 1) return 0;

        if (dp[curr][tookFirst] != -1) return dp[curr][tookFirst];

        int skip = helper(curr + 1, tookFirst, nums, dp);

        // Only update tookFirst to 1 if we are robbing index 0
        int rob = nums[curr] + helper(curr + 2, (curr == 0) ? 1 : tookFirst, nums, dp);

        dp[curr][tookFirst] = Math.max(skip, rob);
        return dp[curr][tookFirst];
    }

    public int rob(int[] nums) {
        int[][] dp = new int[nums.length][2];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        // Starts at index 0 with tookFirst = 0
        return helper(0, 0, nums, dp);
    }
}