class Solution {
    int ROWS,COLS;
    Queue<int[]> q = new LinkedList<>();
    public void islandsAndTreasure(int[][] grid) {

        ROWS = grid.length;
        COLS = grid[0].length;

        for(int r = 0; r < ROWS; r++){
            for(int c = 0; c < COLS; c++){
                if(grid[r][c] == 0){
                    q.add(new int[] {r,c});
                }
            }
        }
        if(q.size() == 0) return;
        int [][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty()){
            int [] temp = q.poll();
            int row = temp[0];
            int col = temp[1];

            for(int [] ele : dirs){
                int r = row + ele[0];
                int c = col + ele[1];

                if(r >= ROWS || c >= COLS || c < 0 || r < 0 || grid[r][c] != Integer.MAX_VALUE){
                    continue;
                }
                q.add(new int[] {r,c});
                grid[r][c] = grid[row][col] + 1;
            }
        }
    }
}
