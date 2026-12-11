class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        for(int i = 0; i < words.length - 1;i++){
            if(!compare(words[i],words[i+1],order)){
                return false;
            }
        }
        return true;
    }

    public boolean compare(String w1,String w2,String order){
        if(w1.length() == w2.length() && w1.equals(w2)) return true;
        int wordLen = Math.min(w1.length(),w2.length());
        int i;
        for(i = 0; i < wordLen;i++){
            if(order.indexOf(w1.charAt(i)) == order.indexOf(w2.charAt(i))){
                continue;
            }
            else if((order.indexOf(w1.charAt(i)) < order.indexOf(w2.charAt(i)))){
                break;
            }
            else{
                return false;
            }
        }
        System.out.println(i);
        if(i == wordLen && w1.length() > w2.length()){
            return false;
        }
        return true;
    }
}