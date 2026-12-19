//String:Array
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String res="";
        for(int i=0;i<words.length;i++){
            res+=words[i];
            if(res.equals(s)){
                return true;
            }
            if(s.length()<res.length()){
                return false;
            }
        }
        return false;
    }
}