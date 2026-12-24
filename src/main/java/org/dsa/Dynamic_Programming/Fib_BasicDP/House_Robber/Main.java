package org.dsa.Dynamic_Programming.Fib_BasicDP.House_Robber;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // Test 1: LeetCode Example 1 (1 + 3 = 4)
        runTest(sol, 1, "LeetCode Example 1",
                new int[]{1, 2, 3, 1}, 4);

        // Test 2: LeetCode Example 2 (2 + 9 + 1 = 12)
        runTest(sol, 2, "LeetCode Example 2",
                new int[]{2, 7, 9, 3, 1}, 12);

        // Test 3: Skipping two houses in a row (2 + 2 = 4)
        runTest(sol, 3, "Skip Two Houses",
                new int[]{2, 1, 1, 2}, 4);

        // Test 4: Single house edge case
        runTest(sol, 4, "Single House",
                new int[]{5}, 5);

        // Test 5: Two houses edge case
        runTest(sol, 5, "Two Houses",
                new int[]{2, 7}, 7);

        // Test 6: All zeros
        runTest(sol, 6, "All Zeros",
                new int[]{0, 0, 0, 0}, 0);
    }

    private static void runTest(Solution sol, int testNum, String name, int[] nums, int expected) {
        int[] copy = Arrays.copyOf(nums, nums.length);
        int actual = sol.rob(copy);
        String status = (actual == expected) ? "PASS ✅" : "FAIL ❌";

        System.out.printf("Test %d (%s): Expected = %-4d | Actual = %-4d | %s%n",
                testNum, name, expected, actual, status);
    }
}
