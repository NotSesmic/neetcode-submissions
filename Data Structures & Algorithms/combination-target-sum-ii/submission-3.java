class Solution {
    List<List<Integer>> res;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        res = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(0,0,target,candidates,new ArrayList<Integer>());
        return res;
    }

    public void dfs(int i,int sum,int target,int [] candidates, ArrayList<Integer> subset){

        if(sum == target){
            res.add(new ArrayList<>(subset));
            return;
        }

        if(i == candidates.length || sum + candidates[i] > target) return;

        subset.add(candidates[i]);
        dfs(i + 1,sum + candidates[i],target,candidates,subset);
        subset.remove(subset.size() - 1);
        int k = i;
        while(k < candidates.length){
            if(candidates[k] != candidates[i]){
                break;
            }
            k++;
        }
        dfs(k,sum,target,candidates,subset);
    }
}
