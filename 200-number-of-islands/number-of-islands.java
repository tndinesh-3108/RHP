class Solution {
    public int numIslands(char[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        int islands = 0;
        for(int row=0;row<r;row++){
            for(int col=0;col<c;col++){
                if(grid[row][col]=='1'){
                    islands++;
                    dfs(row, col, grid);
                }
            }
        }
        return islands;
    }
    
    private void dfs(int r, int c, char[][] grid){
        int nr = grid.length;
        int nc = grid[0].length;
        int[][] dirs = new int[][]{{0,1},{1,0},{0,-1},{-1,0}};
        if(r<0||c<0||r>=nr||c>=nc||grid[r][c]=='0'){
            return;
        }
        grid[r][c] = '0';
        for(int[] dir : dirs){
            dfs(r + dir[0], c + dir[1], grid);
        }
    }
}