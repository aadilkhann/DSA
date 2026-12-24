package org.dsa.Graph.Cycle_Detection;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // Test 1: Simple cycle (0 - 1 - 2 - 0)
        runTest(sol, 1, "Triangle Cycle", 3,
                new int[][]{{0, 1}, {1, 2}, {2, 0}}, true);

        // Test 2: Simple tree / acyclic graph (0 - 1 - 2 - 3)
        runTest(sol, 2, "Linear Chain (No Cycle)", 4,
                new int[][]{{0, 1}, {1, 2}, {2, 3}}, false);

        // Test 3: Disconnected graph where second component has a cycle
        runTest(sol, 3, "Disconnected Component with Cycle", 5,
                new int[][]{{0, 1}, {2, 3}, {3, 4}, {4, 2}}, true);

        // Test 4: Disconnected forest with no cycles
        runTest(sol, 4, "Disconnected Forest (No Cycle)", 5,
                new int[][]{{0, 1}, {2, 3}}, false);

        // Test 5: Single node with no edges
        runTest(sol, 5, "Single Node", 1,
                new int[][]{}, false);

        // Test 6: Self-loop on a vertex
        runTest(sol, 6, "Self-Loop", 2,
                new int[][]{{0, 0}, {0, 1}}, true);
    }

    private static void runTest(Solution sol, int testNum, String name, int V, int[][] edges, boolean expected) {
        List<List<Integer>> adj = buildGraph(V, edges);
        boolean actual = sol.isCycle(V, adj);
        String status = (actual == expected) ? "PASS ✅" : "FAIL ❌";

        System.out.printf("Test %d (%s): Expected = %-5b | Actual = %-5b | %s%n",
                testNum, name, expected, actual, status);
    }

    private static List<List<Integer>> buildGraph(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            if (u != v) {
                adj.get(v).add(u);
            }
        }
        return adj;
    }
}
