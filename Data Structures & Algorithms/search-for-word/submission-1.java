class Solution {
    int ROWS,COLS;
    HashSet<Pair<Integer,Integer>> validCoord;
    public boolean exist(char[][] board, String word) {
        ROWS = board.length;
        COLS = board[0].length;
        validCoord = new HashSet();
        char [] arr = word.toCharArray(); 
        for(int i = 0; i < ROWS; i++){
            for(int j = 0; j < COLS; j++){
                if(search(0,i,j,board,arr)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean search(int w,int r,int c,char[][]board,char [] arr){

        if(w == arr.length) return true;
        
        if(r < 0 || c < 0 || r >= ROWS || c >= COLS|| validCoord.contains(new Pair<>(r,c))|| board[r][c] != arr[w]) return false;

        validCoord.add(new Pair<>(r,c));
        boolean res = search(w+1,r+1,c,board,arr) || search(w+1,r-1,c,board,arr)||                      search(w+1,r,c+1,board,arr) || search(w+1,r,c-1,board,arr);

        validCoord.remove(new Pair<>(r,c));
        return res;

    }
}
