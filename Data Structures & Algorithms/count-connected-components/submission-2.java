class Solution {
    int count = 0;
    boolean [] visited;
    public int countComponents(int n, int[][] edges) {
        visited = new boolean[n];
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int [] e : edges){
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        for(int i = 0; i < n; i++){

            if(!visited[i]){
                dfs(i,adj);
                count++;
            }
        }

        return count;


    }

    public void dfs(int i,List<List<Integer>> adj){
        
        visited[i] = true;
        for(int a : adj.get(i)){
            if(!visited[a]){
                dfs(a,adj);
            }
        }
        
    }
}
