class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        if(n == 1) return Collections.singletonList(0);

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int [] ele : edges){
            adj.get(ele[0]).add(ele[1]);
            adj.get(ele[1]).add(ele[0]);
        }

        int [] indegree = new int[n];
        Queue<Integer> leaves = new LinkedList<>();

        for(int i =0; i < n; i++){
            indegree[i] = adj.get(i).size();
            if(indegree[i] == 1){
                leaves.offer(i);
            }
        }


        while(!leaves.isEmpty()){
            if(n <= 2) return new ArrayList<>(leaves);
            int size = leaves.size();
            for(int i = 0; i < size; i++){    
                int temp = leaves.poll();
                n--;
                List<Integer> nei = adj.get(temp);
                for(int e : nei){
                    indegree[e]--;
                    if(indegree[e] == 1){
                        leaves.offer(e);
                    }
                }
            }
        }

        return new ArrayList<>();
    }
}