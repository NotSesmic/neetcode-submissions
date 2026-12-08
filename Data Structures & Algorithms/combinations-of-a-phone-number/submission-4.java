class Solution {
    List<String> res = new ArrayList<>();
        String [] digitToChar = {
            "","","abc","def","ghi","jkl","mno","qprs","tuv","wxyz"
        };
    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0) return res;
        backtrack(0,"",digits);
        return res;
    }

    public void backtrack(int i,String part,String digits){
        if(part.length() == digits.length()){
            res.add(part);
            return;
        }
        String chars = digitToChar[digits.charAt(i) - '0'];
        for(char c : chars.toCharArray()){
            backtrack(i + 1,part + c,digits);
        }
    }
}
