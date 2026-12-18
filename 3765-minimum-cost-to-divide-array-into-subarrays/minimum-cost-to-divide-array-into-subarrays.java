//Dynamic Programming + Prefix Sum + Convex Hull Trick (CHT).
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;

        //build prefix sums
        long[] p=new long[n+1];
        long[] c=new long[n+1];

        for(int i=0;i<n;i++){
            p[i+1]=p[i]+nums[i];
            c[i+1]=c[i]+cost[i];
        }

        long INF=Long.MAX_VALUE/4;

        long[] prev=new long[n+1];
        Arrays.fill(prev,INF);
        prev[0]=0;

        long ans=INF;

        for(int parts=1;parts<=n;parts++){

            long[] curr=new long[n+1];
            Arrays.fill(curr,INF);

            //deque stores lines:slope and intercept
            long[] m=new long[n+1];
            long[] b=new long[n+1];

            int head=0;
            int tail=0;

            for(int j=parts;j<=n;j++){
                if(prev[j-1]!=INF){
                    long newM=-c[j-1];
                    long newB=prev[j-1];

                    while(tail-head>=2){
                        long m1=m[tail-2];
                        long b1=b[tail-2];

                        long m2=m[tail-1];
                        long b2=b[tail-1];

                        if((b2-b1)*(m2-newM)>=(newB-b2)*(m1-m2)){
                            tail--;
                        }else{
                            break;
                        }
                    }
                    m[tail]=newM;
                    b[tail]=newB;
                    tail++;
                }
                long x=p[j]+(long)k*parts;

                while(tail-head>=2){
                    long value1=m[head]*x+b[head];
                    long value2=m[head+1]*x+b[head+1];

                    if(value2<=value1){
                        head++;
                    }else{
                        break;
                    }
                }
                long best=m[head]*x+b[head];

                curr[j]=x*c[j]+best;
            }
            ans=Math.min(ans,curr[n]);
            prev=curr;
        }
        return ans;
    }
}