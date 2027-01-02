class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int secLargest=-1;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int digit=ch-'0';

                if(digit>largest){
                    secLargest=largest;
                    largest=digit;
                }else if(digit<largest && digit>secLargest){
                    secLargest=digit;
                }
            }
        }
        return secLargest;
    }
}