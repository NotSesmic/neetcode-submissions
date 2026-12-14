class Solution {
    int ROWS,COLS;
    int [][] dirs = {{1,0},{-1,0},{0,1},{0,-1}}; 
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        ROWS = heights.length;
        COLS = heights[0].length;
        boolean [][] atlantic = new boolean[ROWS][COLS];
        boolean [][] pacific = new boolean[ROWS][COLS];

        List<List<Integer>> res = new ArrayList<>();

        for(int r = 0; r < ROWS; r++){
            dfs(r,0,heights,pacific);
            dfs(r,COLS - 1,heights,atlantic);
        }

        for(int c = 0; c < COLS; c++){
            dfs(0,c,heights,pacific);
            dfs(ROWS - 1,c,heights,atlantic);
        }

        for(int r = 0; r < ROWS; r++){
            for(int c = 0; c < COLS; c++){
                if(pacific[r][c] && atlantic[r][c]){
                    res.add(Arrays.asList(r,c));
                }
            }
        }
        return res;
    }


    public void dfs(int r,int c,int[][] height,boolean[][] ocean){

        ocean[r][c] = true;

        for(int [] d : dirs){
            int row = r + d[0];
            int col = c + d[1];

            if(row >=  0 && col >= 0 && row < ROWS && col <  COLS && !ocean[row][col] && height[row][col] >= height[r][c]){
                dfs(row,col,height,ocean);
            }
        }
    }
}
