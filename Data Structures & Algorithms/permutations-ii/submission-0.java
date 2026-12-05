class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> permuteUnique(int[] nums) {
        res = new ArrayList<>();
        Arrays.sort(nums);
        dfs(new boolean[nums.length],nums,new ArrayList<Integer>());
        return res;        
    }

    public void dfs(boolean [] taken, int [] nums, List<Integer> subset){

        if(subset.size() == nums.length){
            ArrayList<Integer> temp = new ArrayList<>(subset);
            if(!res.contains(temp)){
                res.add(temp);
                return;
            }
        }

        for(int j = 0; j < nums.length;j++){
            // if(j > 0 && nums[j] == nums[j - 1]) continue;
            if(!taken[j]){
            subset.add(nums[j]);
            taken[j] = true;
            dfs(taken,nums,subset);
            subset.remove(subset.size() - 1);
            taken[j] = false;
            }
        }
    }
}