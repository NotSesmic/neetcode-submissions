class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        boolean [][] adj = new boolean[numCourses][numCourses];

        for(int [] p : prerequisites){
            adj[p[0]][p[1]] = true;
        }


        for(int k = 0; k < numCourses; k++){
            for(int i = 0; i < numCourses; i++){
                for(int j = 0; j < numCourses; j++){

                    adj[i][j] = adj[i][j] || adj[i][k] && adj[k][j];
                }
            }
        }


        List<Boolean> res = new ArrayList<>();

        for(int [] q : queries){
            if(adj[q[0]][q[1]]){

                res.add(true);
                continue;
            }
            res.add(false);
        }

        return res;
    }
}