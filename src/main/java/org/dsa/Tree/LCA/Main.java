package org.dsa.Tree.LCA;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // Standard LeetCode Tree: [3, 5, 1, 6, 2, 0, 8, null, null, 7, 4]
        Integer[] tree1 = {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4};

        // Test 1: Nodes on opposite sides of root (LCA = 3)
        runTest(sol, 1, "Nodes in Different Subtrees (5 & 1)", tree1, 5, 1, 3);

        // Test 2: One node is an ancestor of the other (LCA = 5)
        runTest(sol, 2, "One Node is Ancestor of Other (5 & 4)", tree1, 5, 4, 5);

        // Test 3: Nodes deep in the same subtree (LCA = 2)
        runTest(sol, 3, "Deep Siblings/Subtree (7 & 4)", tree1, 7, 4, 2);

        // Test 4: Root itself is one of the target nodes (LCA = 3)
        runTest(sol, 4, "Root is Target Node (3 & 8)", tree1, 3, 8, 3);

        // Test 5: Minimal 2-node tree (LCA = 1)
        Integer[] tree2 = {1, 2};
        runTest(sol, 5, "Two-Node Tree (1 & 2)", tree2, 1, 2, 1);

        // Test 6: Skewed tree (LCA = 2)
        Integer[] tree3 = {1, 2, null, 3, null, 4};
        runTest(sol, 6, "Left-Skewed Tree (2 & 4)", tree3, 2, 4, 2);
    }

    private static void runTest(Solution sol, int testNum, String name, Integer[] levelOrder, int pVal, int qVal, int expectedVal) {
        Map<Integer, TreeNode> nodeMap = new HashMap<>();
        TreeNode root = buildTree(levelOrder, nodeMap);
        TreeNode p = nodeMap.get(pVal);
        TreeNode q = nodeMap.get(qVal);

        TreeNode actualNode = sol.lowestCommonAncestor(root, p, q);
        Integer actualVal = (actualNode != null) ? actualNode.val : null;
        String status = Objects.equals(actualVal, expectedVal) ? "PASS ✅" : "FAIL ❌";

        System.out.printf("Test %d (%s): Expected = %-4d | Actual = %-4s | %s%n",
                testNum, name, expectedVal, actualVal, status);
    }

    private static TreeNode buildTree(Integer[] arr, Map<Integer, TreeNode> nodeMap) {
        if (arr == null || arr.length == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        nodeMap.put(root.val, root);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (!queue.isEmpty() && i < arr.length) {
            TreeNode curr = queue.poll();

            if (i < arr.length && arr[i] != null) {
                curr.left = new TreeNode(arr[i]);
                nodeMap.put(curr.left.val, curr.left);
                queue.offer(curr.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                curr.right = new TreeNode(arr[i]);
                nodeMap.put(curr.right.val, curr.right);
                queue.offer(curr.right);
            }
            i++;
        }
        return root;
    }
}

