package javaDsaProblems;

public class leetcode4126 {
    
}

class Solution {
    private static final int MOD = 1_000_000_007;

    public int countValidStrings(int n, int k) {
        if(n<=k){
            return (int) modPow(26,n);
        }
        long firstPart = modPow(26,k);
        long secondPart = modPow(25,n-k);
        return (int) ((firstPart*secondPart)%MOD);
    }
    
    private long modPow(long base,long exp){
        long result = 1;
        base %= MOD;
        while(exp>0){
            if((exp & 1)==1){
                result = (result * base)%MOD;
            }
            base = (base*base)%MOD;
            exp>>=1;
        }
        return result;
    }
}