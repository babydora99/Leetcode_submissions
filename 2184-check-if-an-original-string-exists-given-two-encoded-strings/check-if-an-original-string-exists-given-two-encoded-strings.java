//DFS + Memoization
class Solution {
    private Map<String,Boolean> memo;
    public boolean possiblyEquals(String s1, String s2) {
        memo=new HashMap<>();

        return dfs(s1,s2,0,0,0);
    }
    private boolean dfs(String s1,String s2,int i,int j,int diff){
        //Both strings completely processed
        if(i==s1.length() && j==s2.length()){
            return diff==0;
        }
        //memorization key
        String key=i+","+j+","+diff;

        if(memo.containsKey(key)){
            return memo.get(key);
        }
        boolean res=false;
        //parse a number from s1
        int num=0;

        for(int p=i;p<s1.length() && Character.isDigit(s1.charAt(p)) && p-i<3;p++){
            num=num*10+(s1.charAt(p)-'0');
            if(dfs(s1,s2,p+1,j,diff+num)){
                res=true;
                break;
            }
        }
        //parse a number from s2
        num=0;

        for(int p=j;!res && p<s2.length() && Character.isDigit(s2.charAt(p)) && p-j<3;p++){
            num=num*10+(s2.charAt(p)-'0');
            if(dfs(s1,s2,i,p+1,diff-num)){
                res=true;
                break;
            }
        }

        //s1 has extra unmatched characters
        if(!res && diff>0 && j<s2.length() && Character.isLetter(s2.charAt(j))){
            res=dfs(s1,s2,i,j+1,diff-1);
        }
        //s2 has extra unmatched characters
        if(!res && diff<0 && i<s1.length() && Character.isLetter(s1.charAt(i))){
            res=dfs(s1,s2,i+1,j,diff+1);
        }
        //both sides aligned , compare letterss
        if(!res && diff==0 && i<s1.length() && j<s2.length() && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j)) && s1.charAt(i)==s2.charAt(j)){
            res=dfs(s1,s2,i+1,j+1,0);
        }
        memo.put(key,res);
        return res;
    }
}