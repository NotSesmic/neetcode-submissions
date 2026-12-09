class Solution {
    int target;
    boolean [] used;
    public void reverse(int [] arr){
        int i = 0;
        int j = arr.length - 1;

        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j--; i++;
        }
    }
    public boolean canPartitionKSubsets(int[] nums, int k) {
        used = new boolean[nums.length];

        Arrays.sort(nums);
        reverse(nums);

        int sum = Arrays.stream(nums).sum();
        if(sum % k != 0) return false;
        target = sum / k;

        return dfs(0,0,k,nums);
    }

    public boolean dfs(int i,int sum,int k,int [] nums){
        if(k == 1) return true;
        if(sum == target) return dfs(0,0,k - 1,nums);

        for(int j = i; j < nums.length; j++){
            if(used[j] || sum + nums[j] > target) continue;
            if(j > i && nums[j] == nums[j - 1] && !used[j - 1]) continue;
            used[j] = true;
            if(dfs(j + 1,sum + nums[j],k,nums)) return true;
            used[j] = false;    
            if(sum == 0) return false; 
        }
        return false;
    }
}