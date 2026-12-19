class Solution {
    HashSet<Integer> visited;
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        if(prerequisites.length == 0) return true;

        visited = new HashSet<>();

        for(int req[] : prerequisites){
            visited.add(req[1]);
        }
        return dfs(0,prerequisites);
    }

    public boolean dfs(int i,int [][]req){
        if(visited.contains(req[i][0])) return false;
        
        if(i == req.length - 1) return true;

        return dfs(i  + 1,req);


    }
}
