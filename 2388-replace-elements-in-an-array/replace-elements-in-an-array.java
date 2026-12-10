//HashMap
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }    
        for(int[] op:operations){
            int oldNum=op[0];
            int newNum=op[1];
            int index=map.get(oldNum);
            nums[index]=newNum;

            map.remove(oldNum);
            map.put(newNum,index);
        }
        return nums;
    }
}