class Solution {

    List<List<Integer>> res;

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>();
        Arrays.sort(nums);
        dfs(0,nums,target,new ArrayList<Integer>(), 0);
        return res;
        
    }

    public void dfs(int i,int [] nums,int target,ArrayList<Integer> subset,int sum){

        if(sum == target){
            res.add(new ArrayList<>(subset));
            return;
        }
        for(int j = i; j < nums.length; j++){
            if(sum + nums[j] > target) return;
            subset.add(nums[j]);
            dfs(j,nums,target,subset,sum + nums[j]);
            subset.remove(subset.size() - 1);
        }

    }
}

