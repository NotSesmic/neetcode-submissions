class Solution {
    boolean [] visited;
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        visited = new boolean[numCourses + 1];

        if(dfs(0,prerequisites)){
            return true;
        }
        return false;       
    }

    public boolean dfs(int i,int [][]req){
        if(req.length == 0) return true;
        if(visited[req[i][1]] || visited[req[i][0]]){
            return false;
        }
        if(i == req.length - 1) return true;

        visited[req[i][1]] = true;
        visited[req[i][0]] = true;
        return dfs(i + 1,req);

    }
}
