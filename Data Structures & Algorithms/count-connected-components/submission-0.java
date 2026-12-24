class Solution {
    int count = 1;
    public int countComponents(int n, int[][] edges) {

        dfs(edges[0][1],1,n,edges);
        return count;
    }

    public void dfs(int node,int i,int n,int [][] edges){
        if(i == edges.length) return;

        int [] temp = edges[i]; 
        if(node != temp[0]){
            count++;
        }

        dfs(temp[1],i+1,n,edges);

    }
}
