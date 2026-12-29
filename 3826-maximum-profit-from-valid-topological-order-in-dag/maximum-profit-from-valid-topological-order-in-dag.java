//DAG + Topological Sorting + Bitmask Dynamic Programming.
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        //store prerequisites for every node
        int[] preReq=new int[n];

        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];

            preReq[v]|=(1<<u);
        }
        //initialize DP
        int totalMasks=1<<n;
        long[] dp=new long[totalMasks];
        Arrays.fill(dp,Long.MIN_VALUE);

        dp[0]=0;

        //process every possible mask
        for(int mask=0;mask<totalMasks;mask++){
            if(dp[mask]==Long.MIN_VALUE){
                continue;
            }

            //position of the next node
            int pos=Integer.bitCount(mask)+1;

            //try selecting each unprocessed node
            for(int i=0;i<n;i++){
                //skip if already processed
                if((mask & (1<<i))!=0){
                    continue;
                }
                //check whether all prerequsities are processed
                if((preReq[i]& mask)==preReq[i]){
                    int newMask=mask|(1<<i);

                    long newProfit=dp[mask]+(long)score[i]*pos;

                    dp[newMask]=Math.max(dp[newMask],newProfit);
                }
            }
        }
        return (int)dp[totalMasks-1];
    }
}