//Frequency Counting + Greedy
class Solution {
    public int minDeletion(String s, int k) {
        //count char freq
        int[] freq=new int[26];

        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }

        //collect freq of present char
        List<Integer> frequencies =new ArrayList<>();

        for(int count:freq){
            if(count>0){
                frequencies.add(count);
            }
        }
        //number of distinct char
        int dis=frequencies.size();

        //no deletion needed
        if(dis<=k){
            return 0;
        }

        //sort the freq in ascending order
        Collections.sort(frequencies);

        //delete least freq char
        int deletions=0;
        int removeCount=dis-k;

        for(int i=0;i<removeCount;i++){
            deletions+=frequencies .get(i);
        }
        return deletions;
    }
}