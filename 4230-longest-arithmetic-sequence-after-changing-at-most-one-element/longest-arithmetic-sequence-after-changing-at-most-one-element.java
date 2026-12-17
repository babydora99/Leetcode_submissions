//Array + Dynamic Programming
class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;

        int[] left=new int[n];
        int[] right=new int[n];

        //build left DP
        left[0]=1;

        for(int i=1;i<n;i++){
            if(i>=2 && nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
                left[i]=left[i-1]+1;
            }else{
                left[i]=2;
            }
        }
        //build right DP
        right[n-1]=1;

        for(int i=n-2;i>=0;i--){
            if(i+2<n && nums[i+1]-nums[i]==nums[i+2]-nums[i+1]){
                right[i]=right[i+1]+1;
            }else{
                right[i]=2;
            }
        }
        //find ans
        int ans=1;

        //no replacement needed
        for(int i=0;i<n;i++){
            ans=Math.max(ans,left[i]);
            ans=Math.max(ans,right[i]);
        }
        //try replacing every index
        for(int i=0;i<n;i++){
            int l=(i>0)?left[i-1]:0;
            int r=(i<n-1)?right[i+1]:0;

            //replacement at an endpoint
            ans=Math.max(ans,l+1);
            ans=Math.max(ans,r+1);

            //try joining both side
            if(i>0 && i<n-1){
                int diff=nums[i+1]-nums[i-1];
                if(diff%2==0){
                    int d=diff/2;

                    int joinL=1;
                    if(i>=2 && nums[i-1]-nums[i-2]==d){
                        joinL=l;
                    }
                    int joinR=1;
                    if(i+2<n && nums[i+2]-nums[i+1]==d){
                        joinR=r;
                    }

                    ans=Math.max(ans,joinL+1+joinR);
                }
            }
        }
        return ans;
    }
}