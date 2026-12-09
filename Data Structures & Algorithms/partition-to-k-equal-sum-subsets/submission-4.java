class Solution {
    List<List<Integer>> res;
    int target;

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
        res = new ArrayList<>();

        Arrays.sort(nums);
        reverse(nums);

        int sum = Arrays.stream(nums).sum();
        if(sum % k != 0) return false;
        target = sum / k;

        dfs(0,0,k,new boolean [nums.length],nums,new ArrayList<Integer>());

        // System.out.println(target);
        // System.out.println(res.size());
        if(res.size() == k) return true;
        return false;
    }

    public void dfs(int i,int sum,int k,boolean [] taken,int [] nums,List<Integer> subset){

        if(sum == target){
            System.out.println(subset.toString());
            res.add(subset);
            return;
        }

        for(int j = i; j < nums.length; j++){
            if(!taken[j]){
                subset.add(nums[j]);
                taken[j] = true;
                dfs(j + 1,sum + nums[j],k,taken,nums,subset);
                taken[j] = false;
                subset.remove(subset.size() - 1);    
            }        
        }

    }
}