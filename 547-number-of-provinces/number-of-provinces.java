class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] vis = new boolean[n];
        int provinces = 0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                bfs(isConnected, vis, i);
                provinces++;
            }
        }
        return provinces;
    }
    private void bfs(int[][] grid, boolean[] vis, int start){
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        vis[start] = true;
        while(!q.isEmpty()){
            int city = q.poll();
            for(int i=0;i<grid.length;i++){
                if(grid[city][i]==1 && !vis[i]){
                    vis[i] = true;
                    q.offer(i);
                }
            }
        }
    }
}