class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] vis = new boolean[n];
        return dfs(vis, adj, source, destination);
    }

    private boolean dfs(boolean[] vis, ArrayList<ArrayList<Integer>> adj, int src, int dest){
        if(src == dest){
            return true;
        }
        vis[src] = true;
        for(int neighbour : adj.get(src)){
            if(!vis[neighbour]){
                if(dfs(vis, adj, neighbour, dest)){
                    return true;
                }
            }
        }
        return false;
    }
}