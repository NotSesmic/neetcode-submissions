class Solution {
    HashSet<Integer> visited;
    public boolean validTree(int n, int[][] edges) {

        if(edges.length > n - 1) return false;

        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int [] e : edges){
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        visited = new HashSet<>();

        if(!dfs(0,-1,adj,edges)){
            return false;
        }

        return visited.size() == n ? true : false;
    }

    public boolean dfs(int node,int parent,List<List<Integer>> adj,int[][] edges){

        if(visited.contains(node)) return false;

        List<Integer> children = adj.get(node);
        visited.add(node);
        for(int ele : children){
            if(ele == parent) continue;

            if(!dfs(ele,node,adj,edges)){
                return false;
            }
        }

        return true;

    }
}
