class Solution {
    public int findJudge(int n, int[][] trust) {
        HashSet<Integer> count = new HashSet<>();

        for(int i = 0; i < trust.length; i++){
            count.add(trust[i][1]);
        }

        if(count.size() == 1){
            for(int ele : count){
                return ele;
            }
        } 
        return -1;
    }
}