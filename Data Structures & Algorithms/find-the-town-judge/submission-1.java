class Solution {
    public int findJudge(int n, int[][] trust) {
        HashSet<Integer> trusted = new HashSet<>();
        HashSet<Integer> trusts = new HashSet<>();


        for(int i = 0; i < trust.length; i++){
            trusted.add(trust[i][1]);
            trusts.add(trust[i][0]);

        }

        for(int ele : trusts){
            if(trusted.contains(ele)){
                trusted.remove(ele);
            }
        }

        if(trusted.size() == 1){
            for(int ele : trusted){
                return ele;
            }
        } 
        return -1;
    }
}