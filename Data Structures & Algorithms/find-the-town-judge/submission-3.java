class Solution {
    public int findJudge(int n, int[][] trust) {
        int [] temp = new int [n + 1];

        for(int i = 0; i < trust.length; i++){
            temp[trust[i][1]]++;
            temp[trust[i][0]]--;
        }

        for(int i =0; i <= n; i++){
            if(temp[i] == n - 1) return i;
        }
        return -1;
    }
}