class Solution {
    int length;
    public boolean makesquare(int[] matchsticks) {
        int sum = Arrays.stream(matchsticks).sum();
        length = sum / 4;
        int [] sides = new int[4];

        if(sum % 4 != 0) return false;

        Arrays.sort(matchsticks);
        reverse(matchsticks);


        return dfs(0,matchsticks,sides);
    }

    public boolean dfs(int i,int [] matchsticks,int [] sides){

        if(i == matchsticks.length){
            return true;
        }

        for(int j = 0; j < 4; j++){
                if(sides[j] + matchsticks[i] <= length){
                    sides[j] += matchsticks[i];
                    if(dfs(i + 1,matchsticks,sides)) return true;
                    sides[j] -= matchsticks[i];
                }
                if(sides[j] == 0) break;
        }
        return false;
    }

    public void reverse(int [] arr){
        int i = 0;
        int j = arr.length - 1;

        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j--;
            i++;
        }
    }
}
