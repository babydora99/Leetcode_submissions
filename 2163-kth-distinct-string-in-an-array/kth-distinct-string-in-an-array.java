//HashMap / Frequency Counting
class Solution {
    public String kthDistinct(String[] arr, int k) {
        //count freq of each string 
        Map<String,Integer> freq=new HashMap<>();

        for(String str:arr){
            freq.put(str,freq.getOrDefault(str,0)+1);
        }
        //find the kth distinct string
        for(String str:arr){
            if(freq.get(str)==1){
                k--;
                if(k==0){
                    return str;
                }
            }
        }
        return "";
    }
}