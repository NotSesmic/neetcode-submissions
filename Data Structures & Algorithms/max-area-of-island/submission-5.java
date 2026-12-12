class Solution {
    int ROWS,COLS;
    boolean [][] used;
    public int maxAreaOfIsland(int[][] grid) {
        ROWS = grid.length;
        COLS = grid[0].length;
        used = new boolean[ROWS][COLS];
        int area = 0;

        for(int i =0; i < ROWS; i++){
            for(int j = 0; j < COLS; j++){
                if(grid[i][j] == 1 && !used[i][j]){
                    int temp = 0;
                    area = Math.max(dfs(i,j,grid,temp),area);
                }
            }
        }
        return area;
    }

    public int dfs(int r, int c, int[][]grid,int temp){

        if(r < 0 || c < 0 || r >= ROWS || c >= COLS || grid[r][c] == 0 || used[r][c]){
            return 0;
        }
        used[r][c] = true;
        int res = 1;
        res += dfs(r+1,c,grid,temp) + dfs(r-1,c,grid, temp) + dfs(r,c + 1,grid,temp)
        + dfs(r,c-1,grid,temp);
        return res;
        
    }
}
