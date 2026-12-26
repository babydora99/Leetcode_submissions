//Boolean array
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn=new boolean[101];
        //toggle each bulb
        for(int bulb:bulbs){
            isOn[bulb]=!isOn[bulb];
        }

        List<Integer> res=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(isOn[i]){
                res.add(i);
            }
        }
        return res;
    }
}