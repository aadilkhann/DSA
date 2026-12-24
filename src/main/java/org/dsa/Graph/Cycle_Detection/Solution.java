package org.dsa.Graph.Cycle_Detection;

import java.util.*;

public class Solution {
    /**
     * Detect cycle in an undirected graph using DFS.
     * @param V   Number of vertices (0 to V-1)
     * @param adj Adjacency list representation of the graph
     * @return true if a cycle exists, false otherwise
     */
    public boolean isCycle(int V, List<List<Integer>> adj) {
        boolean[] vis= new boolean[V];
        Arrays.fill(vis,false);

        for(int i=0;i<V;i++){
            if(!vis[i]){
                if(dfs(adj,vis,i,-1)) return true;
            }
        }
        return false;
    }

    private boolean dfs(List<List<Integer>> adj, boolean[] vis, int n,int p) {
        vis[n]=true;

        for (Integer i : adj.get(n)) {
            if(!vis[i]){
                if(dfs(adj,vis,i,n)) return true;
            } else if (i!=p) {
                return true;
            }
//            if(vis[i] && i!=p){
//                return true;
//            }
//            else {
//                return dfs(adj,vis,i,n);
//            }
        }
        return false;
    }
}


/**
 * Notion Notes
 */
//class Solution {
//    public boolean dfs(int node, int parent, List<List<Integer>> adj, boolean[] visited) {
//        visited[node] = true;
//
//        for (int neighbor : adj.get(node)) {
//            if (!visited[neighbor]) {
//                if (dfs(neighbor, node, adj, visited)) return true;
//            }
//            // If already visited and not the parent → cycle detected
//            else if (neighbor != parent) {
//                return true;
//            }
//        }
//
//        return false;
//    }
//
//    public boolean isCycle(int V, List<List<Integer>> adj) {
//        boolean[] visited = new boolean[V];
//
//        for (int i = 0; i < V; i++) {
//            if (!visited[i]) {
//                if (dfs(i, -1, adj, visited)) return true;
//            }
//        }
//
//        return false;
//    }
//}
