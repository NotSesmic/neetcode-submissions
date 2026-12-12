class Solution {
    int count = 0;
    int ROWS, COLS;
    boolean [][] visited;
    public int numIslands(char[][] grid) {

        ROWS = grid.length;
        COLS = grid[0].length;
        visited = new boolean[ROWS][COLS];
        
        for(int i = 0; i < ROWS; i++){
            for(int j = 0; j < COLS; j++){
                if(!visited[i][j] && grid[i][j] == '1'){
                    count++;
                    dfs(i,j,grid);
                }
            }
        }
        return count;
    }

    public void dfs(int r,int c,char[][] grid){


        if(r < 0 || c < 0 || r >= ROWS || c >= COLS || grid[r][c] == '0' || visited[r][c]){
            return;
        };
        visited[r][c] = true;

        dfs(r + 1,c,grid);
        dfs(r - 1,c,grid);
        dfs(r,c + 1,grid);
        dfs(r,c - 1,grid);

    }
}
