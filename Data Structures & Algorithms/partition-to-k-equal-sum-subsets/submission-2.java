class Solution {
    List<List<Integer>> res;
    int target;
    public boolean canPartitionKSubsets(int[] nums, int k) {
        res = new ArrayList<>();

        Arrays.sort(nums);
        int sum = Arrays.stream(nums).sum();
        if(sum % k != 0) return false;
        target = sum / k;
        dfs(0,0,k,nums,new ArrayList<Integer>());

        // System.out.println(target);
        // System.out.println(res.size());
        if(res.size() == k) return true;
        return false;
    }

    public void dfs(int i,int sum,int k,int [] nums,List<Integer> subset){

        if(sum == target){
            System.out.println(subset.toString());
            res.add(subset);
            return;
        }

        for(int j = i; j < nums.length; j++){
            subset.add(nums[j]);
            dfs(j + 1,sum + nums[j],k,nums,subset);
            subset.remove(subset.size() - 1);            
        }

    }
}