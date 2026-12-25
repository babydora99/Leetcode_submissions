//BFS
class Solution {
    public int flipLights(int n, int presses) {
        n=Math.min(n,6);
        Set<Integer> curr=new HashSet<>();
        curr.add((1<<n)-1);

        for(int p=0;p<presses;p++){
            Set<Integer> next=new HashSet<>();

            for(int state:curr){
                //button 1:flip all bulbs
                next.add(state^((1<<n)-1));
                //button 2:flip even pos
                int even=0;
                for(int i=1;i<n;i+=2){
                    even|=(1<<i);
                }
                next.add(state^even);

                //button 3:flip odd pos
                int odd=0;
                for(int i=0;i<n;i+=2){
                    odd|=(1<<i);
                }
                next.add(state^odd);

                //flip positions 1,4,7,....
                int special=0;
                for(int i=0;i<n;i+=3){
                    special|=(1<<i);
                }
                next.add(state^special);
            }
            curr=next;
        }
        return curr.size();
    }
}