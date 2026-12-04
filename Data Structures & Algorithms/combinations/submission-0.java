class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combine(int n, int k) {
        res = new ArrayList<>();
        int [] nums = new int[n];

        for(int i = 1; i <= n;i++){
            nums[i - 1] = i;
        }
        dfs(0,k,nums,new ArrayList<>());
        return res;
    }

    public void dfs(int i,int k,int [] nums,List<Integer> subset){

        if(subset.size() == k){
            res.add(new ArrayList<Integer>(subset));
            return;
        }

        if(i == nums.length) return;
        subset.add(nums[i]);
        dfs(i + 1,k,nums,subset);
        subset.remove(subset.size() - 1);
        dfs(i + 1,k,nums,subset);
    }
}