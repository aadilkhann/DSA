package org.dsa.Dynamic_Programming.Unbounded_knapsack.Coin_Change;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // Test 1: Standard greedy-trap case (11 = 5 + 5 + 1 -> 3 coins)
        runTest(sol, 1, "LeetCode Example 1",
                new int[]{1, 2, 5}, 11, 3);

        // Test 2: Impossible target
        runTest(sol, 2, "Impossible Amount",
                new int[]{2}, 3, -1);

        // Test 3: Zero target edge case
        runTest(sol, 3, "Zero Amount",
                new int[]{1}, 0, 0);

        // Test 4: Greedy fails here (Greedy picks 4+1+1 = 3 coins; Optimal is 3+3 = 2 coins)
        runTest(sol, 4, "Greedy Trap (6 with [1, 3, 4])",
                new int[]{1, 3, 4}, 6, 2);

        // Test 5: Large coins with smaller target
        runTest(sol, 5, "Coins Larger Than Amount",
                new int[]{5, 10}, 3, -1);

        // Test 6: Classic US denominations (63 = 25 + 25 + 10 + 1 + 1 + 1 -> 6 coins)
        runTest(sol, 6, "US Coins for 63",
                new int[]{1, 5, 10, 25}, 63, 6);
    }

    private static void runTest(Solution sol, int testNum, String name, int[] coins, int amount, int expected) {
        int[] copy = Arrays.copyOf(coins, coins.length);
        int actual = sol.coinChange(copy, amount);
        String status = (actual == expected) ? "PASS ✅" : "FAIL ❌";

        System.out.printf("Test %d (%s): Expected = %-3d | Actual = %-3d | %s%n",
                testNum, name, expected, actual, status);
    }
}
