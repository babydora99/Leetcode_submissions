//Prefix Sum + Suffix Sum
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;

        //calculate total sum
        long totalSum=0;
        for(int num:nums){
            totalSum+=num;
        }
        long prefixSum=0;
        long minDiff=Long.MAX_VALUE;

        int ans=0;

        for(int i=0;i<n;i++){
            prefixSum+=nums[i];

            //left average
            long leftAvg=prefixSum/(i+1);

            //right average
            long rightAvg=0;

            if(i!=n-1){
                rightAvg=(totalSum-prefixSum)/(n-i-1);
            }
            //calculate abs diff
            long diff=Math.abs(leftAvg-rightAvg);

            //update minimum diff
            if(diff<minDiff){
                minDiff=diff;
                ans=i;
            }
        }
        return ans;
    }
}