package org.dsa;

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
                return dfs(adj,vis,i);
            }
        }
        return false;
    }

    private boolean dfs(List<List<Integer>> adj, boolean[] vis, int n) {
        vis[n]=true;

        for (Integer i : adj.get(n)) {
            if(vis[i]){
                return true;
            }
            else {
                return dfs(adj,vis,i);
            }
        }
        return false;
    }
}
