class Solution {

    public int helper(int curr, int end, int[] nums, int[] dp) {
        if (curr >= end) return 0;
        
        if (dp[curr] != -1) return dp[curr];

        dp[curr] = Math.max(helper(curr + 1, end, nums, dp)
        ,nums[curr] + helper(curr+2, end, nums, dp));

        return dp[curr];
    }

    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];

        int dp1[] = new int[nums.length];
        int dp2[] = new int[nums.length];
        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        return Math.max(helper(1, nums.length, nums, dp1), helper(0, nums.length-1, nums, dp2));
    }
}