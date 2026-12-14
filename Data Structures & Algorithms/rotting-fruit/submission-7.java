class Solution {
    int ROWS,COLS;
    int time = 0;
    int fresh = 0;
    public int orangesRotting(int[][] grid) {
        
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

        if(q.size() > 1){
            time = -1*(q.size() - 1); 
        }

        int [][] dir = {{0,1},{0,-1},{1,0},{-1,0}};

        while(!q.isEmpty() && fresh != 0){
            boolean freshPresent = false;
            int [] temp = q.poll();
            int row = temp[0];
            int col = temp[1];
                System.out.println("Parent: (" + row + "," + col + ")");
            for(int i = 0; i < dir.length; i++){

                int r = row + dir[i][0];
                int c = col + dir[i][1];

                if(r < 0 || c < 0 || r >= ROWS || c >= COLS || grid[r][c] != 1) continue;
                if(grid[r][c] == 1){
                    fresh--;
                    grid[r][c] = 2;
                    q.add(new int[]{r,c});
                    freshPresent = true;
                }
                System.out.println("(" + r + "," + c + ") =" + freshPresent);
            }
            System.out.println("Time before: " + time);
            if(freshPresent) time++;
            System.out.println("Time after: " + time);
            System.out.println("-----------------------------------");
        }

        if(fresh != 0) return -1;
        return time;
    }

}
