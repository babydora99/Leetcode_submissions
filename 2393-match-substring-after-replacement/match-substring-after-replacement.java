//haracter Mapping + Sliding Window
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int[][] canReplace=new int[128][128];

        for(int i=0;i<128;i++){
            canReplace[i][i]=1;
        }
        for(char[] mapping:mappings){
            char oldChar=mapping[0];
            char newChar=mapping[1];

            canReplace[oldChar][newChar]=1;
        }
        int n=s.length();
        int m=sub.length();
        for(int i=0;i<=n-m;i++){
            boolean matched=true;

            for(int j=0;j<m;j++){
                char sChar=s.charAt(i+j);
                char subChar=sub.charAt(j);

                if(canReplace[subChar][sChar]==0){
                    matched=false;
                    break;
                }
            }
            if(matched){
                return true;
            }
        }
        return false;
    }
}