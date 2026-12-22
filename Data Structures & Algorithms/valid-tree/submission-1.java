class Solution {
    boolean [] visited;
    public boolean validTree(int n, int[][] edges) {
        visited = new boolean[n];

        return dfs(0,n,edges);
    }

    public boolean dfs(int i,int n,int[][] edges){

        if(i == n - 1) return true;

        if(visited[edges[i][1]]) return false;

        visited[edges[i][1]] = true;
        visited[edges[i][0]] = true;

        return dfs(i + 1,n,edges);
    }
}
