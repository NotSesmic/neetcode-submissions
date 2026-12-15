class Solution {
    int ROWS,COLS;
    public void solve(char[][] board) {

        ROWS = board.length;
        COLS = board[0].length;

        for(int r = 0; r < ROWS; r++){
            for(int c = 0; c < COLS; c++){
                if(board[r][c] == 'O' && r >  0 && r < ROWS - 1 && c > 0 && c < COLS - 1){
                    board[r][c] = 'X';
                }
            }
        }
        
    }
}
