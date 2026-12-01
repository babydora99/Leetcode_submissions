//Binary Search + Math + LCM
class Solution {
    //gcd
    private long gcd(long a,long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    //lcm
    private long lcm(long a,long b){
        return (a/gcd(a,b))*b;
    }

    //count number<=x divisible by a,b, or c
    private long count(long x,long a,long b,long c,long ab,long ac,long bc,long abc){
        return x/a+x/b+x/c-x/ab-x/ac-x/bc+x/abc;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A=a;
        long B=b;
        long C=c;

        //calculate LCMs
        long ab=lcm(A,B);
        long ac=lcm(A,C);
        long bc=lcm(B,C);

        long abc=lcm(ab,C);

        //bonary search boundaries
        long low=1;
        long high=2_000_000_000L;
        while(low<high){
            long mid=low+(high-low)/2;

            long total=count(mid,A,B,C,ab,ac,bc,abc);

            if(total>=n){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return (int)low;
    }
}