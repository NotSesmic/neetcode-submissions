class Solution {

    List<String> res;

    public List<String> letterCombinations(String digits) {

        res = new ArrayList<>();

        HashMap<Character,String> chars = new HashMap<>();
        chars.put('2',"abc");
        chars.put('3',"def");
        chars.put('4',"ghi");
        chars.put('5',"jkl");
        chars.put('6',"mno");
        chars.put('7',"pqrs");
        chars.put('8',"tuv");
        chars.put('9',"wxyz");

        dfs(0,digits,new StringBuilder(),chars);
        return res;
        
    }

    public void dfs(int i,String digits,StringBuilder part,HashMap<Character,String> chars){

        if(digits.equals("")) return;
        if(part.length() == digits.length()){
            res.add(part.toString());
            return;
        }

        for(int j = i; j < digits.length(); j++){
            String temp = chars.get(digits.charAt(j));
            for(int k = 0; k < temp.length();k++){
                part.append(temp.charAt(k));
                dfs(j + 1,digits,part,chars);
                part.deleteCharAt(part.length() - 1);
            }
        }

    }
}
