class Solution {
    static int MOD = 1_000_000_007;
    public int countValidStrings(int n, int k) {
        int f1 = Math.min(n,k);
        int f2 = Math.max(0,n-k);
        long ans = (slove(26,f1)*slove(25,f2))%MOD;
        return (int) ans;
    }
    public long slove(long base,long exp){
        long res= 1;
        base %=MOD;
        while(exp>0){
            if((exp&1)==1){
                res = (res*base)%MOD;
            }
            base = (base*base)%MOD;
            exp>>=1;
            
        }
        return res;
    }
}