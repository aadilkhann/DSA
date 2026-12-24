package org.dsa.Dynamic_Programming.Fib_BasicDP.House_Robber;

import java.util.Arrays;

public class Solution {
    /**
     * Find the maximum amount of money you can rob without alerting the police.
     * @param nums Array representing the amount of money in each house
     * @return Maximum money that can be robbed
     */

    int dp[];
    public int rob(int[] nums) {
        // TODO: Implement your solution here (Recursion + Memoization, Tabulation, or Space-Optimized DP)
        int n=nums.length;
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        return solve(nums,n-1);
    }

    private int solve(int[] nums, int n) {
        //base case
        if (n<0) return 0;
        if (dp[n]!=-1) return dp[n];

        //body
        int take= nums[n] + solve(nums, n-2);
        int notTake= solve(nums,n-1);

        return dp[n]=Math.max(take,notTake);
    }
}
