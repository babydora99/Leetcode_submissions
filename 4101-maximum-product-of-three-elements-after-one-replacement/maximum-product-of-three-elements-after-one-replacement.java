//Greedy · Sorting
class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        long limit=100000L;

        long maxPair=Math.max((long) nums[0]*nums[1],(long)nums[n-2]*nums[n-1]);

        long ans1=maxPair*limit;

        long minPair=Math.min((long) nums[0]*nums[n-1],(long) nums[1]*nums[0]);

        long ans2=minPair*-limit;

        return Math.max(ans1,ans2);
    }
}