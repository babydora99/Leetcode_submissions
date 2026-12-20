//Monotonic Stack)
class Solution {
    public long subArrayRanges(int[] nums) {
        long maxsum=sumOfsubarrayExtreme(nums,true);
        long minsum=sumOfsubarrayExtreme(nums,false);

        return maxsum-minsum;        
    }
    private long sumOfsubarrayExtreme(int[] nums,boolean findMax){
        int n=nums.length;
        int[] left=new int[n];
        int[] right=new int[n];

        int[] stack=new int[n];
        int top=-1;

        for(int i=0;i<n;i++){
            while(top>=0 && (findMax ? nums[stack[top]]<=nums[i]:nums[stack[top]]>=nums[i])){
                top--;
            }
            left[i]=(top==-1)?-1:stack[top];

            stack[++top]=i;
        }
        top=-1;
        for(int i=n-1;i>=0;i--){
            while(top>=0 && (findMax?nums[stack[top]]<nums[i]:nums[stack[top]]>nums[i])){
                top--;
            }
            right[i]=(top==-1)?n:stack[top];

            stack[++top]=i;
        }
        long sum=0;

        for(int i=0;i<n;i++){
            long count=(long)(i-left[i])*(right[i]-i);
            sum+=(long)nums[i]*count;
        }
        return sum;
    }
}