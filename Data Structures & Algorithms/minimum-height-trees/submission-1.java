class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        if(n == 1){
            return new ArrayList<Integer>(){
                {
                    add(0);
                }
            };
        }

        List<List<Integer>> adj = new ArrayList<>();
        HashMap<Integer,Integer> rootHeight = new HashMap<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < edges.length; i++){
            int [] temp = edges[i];
            adj.get(temp[0]).add(temp[1]);
            adj.get(temp[1]).add(temp[0]);
        }

        for(int i = 0; i < edges.length; i++){
            rootHeight.put(i,dfs(i,0,new boolean[n],adj));
        }

        int minHeight = Integer.MAX_VALUE;

        for(Map.Entry<Integer,Integer> m : rootHeight.entrySet()){
            minHeight = Math.min(minHeight,m.getValue());
        }
        List<Integer> res = new ArrayList<>();
        for(Map.Entry<Integer,Integer> m : rootHeight.entrySet()){
            if(m.getValue() == minHeight){
                res.add(m.getKey());
            }
        }
        return res;
    }

    public int dfs(int node,int height,boolean [] visited,List<List<Integer>> adj){

        if(visited[node]) return height;

        height++;
        visited[node] = true;
        int best = height;
        for(int child : adj.get(node)){
            best = Math.max(best,dfs(child,height,visited,adj));
        }
        return best;
    }
}