class Solution {
    public int countPyramids(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;

        int[][] dp=new int[m][n];
        int ans=0;

        //count normal pyramids(bottom to top)
        for(int i=m-1;i>=0;i--){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    dp[i][j]=0;
                }else{
                    dp[i][j]=1;

                    if(i+1<m && j>0 && j+1<n){
                        dp[i][j]+=Math.min(dp[i+1][j],Math.min(dp[i+1][j-1],dp[i+1][j+1]));
                    }
                    ans+=dp[i][j]-1;
                }
            }
        }
        //count inverse pyramids(top to bottom)
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    dp[i][j]=0;
                }else{
                    dp[i][j]=1;

                    if(i>0 && j>0 && j+1<n){
                        dp[i][j]+=Math.min(dp[i-1][j],Math.min(dp[i-1][j-1],dp[i-1][j+1]));
                    }
                    ans+=dp[i][j]-1;
                }
            }
        }
        return ans;
    }
}