class Solution {

    List<List<String>> res;

    public boolean palindromeCheck(String s,int i,int j){

        char [] arr = s.toCharArray();

        while(i < j){
            if(arr[i] != arr[j]) return false;
            i++;
            j--;
        }
        return true;
    }
    public List<List<String>> partition(String s) {
        res = new ArrayList<>();
        dfs(0,s,new ArrayList<>());
        return res;
    }

    public void dfs(int i,String s,List<String> part){

        if(i >= s.length()){
            res.add(new ArrayList<>(part));
            return;
        }

        for(int j = i; j < s.length(); j++){
            if(palindromeCheck(s,i,j)){
                part.add(s.substring(i,j+1));
                dfs(j+1,s,part);
                part.remove(part.size() - 1);
            }
        }

    }
}
