class Solution {
    int ROWS,COLS;
    boolean [][] used;
    int count = 0;
    public int maxAreaOfIsland(int[][] grid) {
        ROWS = grid.length;
        COLS = grid[0].length;
        used = new boolean[ROWS][COLS];

        for(int i =0; i < ROWS; i++){
            for(int j = 0; j < COLS; j++){
                if(grid[r][c] == 1){
                    int temp = 0;
                    dfs(i,j,grid,temp);
                }
            }
        }
        return count;
    }

    public void dfs(int r, int c, int[][]grid,int temp){

        if(r < 0 || c < 0 || r >= ROWS || c >= COLS || grid[r][c] == 0 || used[r][c]){
            return;
        }

        temp++;
        used[r][c] = true;
        dfs(r+1,c,grid,temp);
        dfs(r-1,c,grid, temp);
        dfs(r,c + 1,grid,temp);
        dfs(r,c-1,grid,temp);
        count = Math.max(count,temp);  
        
    }
}
