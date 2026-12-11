class Solution {
    public int findJudge(int n, int[][] trust) {
        int [] incoming = new int[n + 1];
        int [] outgoing = new int[n + 1];

        for(int i = 0; i < trust.length; i++){
            incoming[trust[i][1]]++;
            outgoing[trust[i][0]]++;
        }

        for(int i = 0; i <= n; i++){
            if(outgoing[i] == 0 && incoming[i] == n - 1){
                return i;
            }
        }
        return -1;
    }
}