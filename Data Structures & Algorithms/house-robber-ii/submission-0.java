class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if(n == 1) return nums[0];
        
        int [] memo = new int[n + 1];
        Arrays.fill(memo,-1);
        int res1 = dfs(n,2,memo,nums);
        Arrays.fill(memo,-1);
        int res2 = dfs(n - 1,1,memo,nums);
        return Math.max(res1,res2);
    }

    public int dfs(int n,int end,int [] memo,int [] nums){
        if(n < end) return 0;
        if(memo[n] != -1) return memo[n];
        return memo[n] = Math.max(dfs(n - 1,end,memo,nums),nums[n - 1] + dfs(n - 2,end,memo,nums));
    }
}