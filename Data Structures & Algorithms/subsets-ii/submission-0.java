class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        res = new ArrayList<>();
        Arrays.sort(nums);

        dfs(0,nums,new ArrayList<Integer>());
        return res;        
    }

    public void dfs(int i,int [] nums, List<Integer> subset){
        res.add(new ArrayList<>(subset));
        for(int j = i; j < nums.length; j++){
            if(j > i && nums[j] == nums[j - 1]) continue;
            subset.add(nums[j]);
            dfs(j + 1,nums,subset);
            subset.remove(subset.size() - 1);
        }
    }
}
