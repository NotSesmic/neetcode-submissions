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
                bfs(i,adj);
                count++;
            }
        }

        return count;


    }

    public void bfs(int i,List<List<Integer>> adj){

        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        visited[i] = true;

        
        while(!q.isEmpty()){
            int temp = q.poll();

            for(int ele : adj.get(temp)){
                if(!visited[ele]){
                    q.add(ele);
                    visited[ele] = true;
                }
            }
        }
        
    }
}
