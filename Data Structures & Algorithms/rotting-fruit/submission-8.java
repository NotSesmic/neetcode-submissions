class Solution {
    int ROWS,COLS;
    public int orangesRotting(int[][] grid) {
        
        int time = 0;
        int fresh = 0;
        ROWS = grid.length;
        COLS = grid[0].length;
        Queue<int[]> q = new LinkedList<>();

        for(int r = 0; r < ROWS; r++){
            for(int c = 0; c < COLS; c++){
                if(grid[r][c] == 2){
                  q.add(new int[] {r,c});
                }
                if(grid[r][c] == 1) fresh++;
            }
        }

        int [][] dir = {{1,0},{-1,0},{0,1},{0,-1}};

        while(fresh > 0 && !q.isEmpty()){
            int length = q.size();
            for(int i = 0; i < length; i++){
                int [] temp = q.poll();
                int row = temp[0];
                int col = temp[1];
            
                for(int[] d : dir){

                    int r = row + d[0];
                    int c = col + d[1];

                    if(r < 0 || c < 0 || r >= ROWS || c >= COLS || grid[r][c] != 1) continue;
                    fresh--;
                    grid[r][c] = 2;
                    q.offer(new int[]{r,c});
                    
                }
            }
            time++;
        }

        return fresh == 0 ? time : -1;
    }

}
