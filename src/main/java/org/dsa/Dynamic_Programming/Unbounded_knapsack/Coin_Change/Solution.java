package org.dsa.Dynamic_Programming.Unbounded_knapsack.Coin_Change;

public class Solution {
    /**
     * Find the minimum number of coins required to make up the given amount.
     * @param coins  Available coin denominations
     * @param amount Target total amount
     * @return Minimum coins needed, or -1 if impossible
     */
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int ans=solve(coins,amount,n-1);
        return (ans!=(int)1e9)? ans : -1;
    }

    private int solve(int[] coins, int amount, int n) {
        //base case
        if(n==0){
            if(amount % coins[0] == 0) return amount / coins[0];
            else return (int)1e9;
        }

        //body
        int take=(int)1e9;
        if (amount >= coins[n]) take = 1 + solve(coins,amount-coins[n] ,n);
        int notTake=solve(coins,amount,n-1);

        return Math.min(take,notTake);
    }
}
