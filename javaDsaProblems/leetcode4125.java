package javaDsaProblems;

import java.util.HashSet;
import java.util.Set;

public class leetcode4125 {
    
}

class Solution {
    public int findMirrorException(int[] nums) {

        Set<Integer> numSet = new HashSet<>();

        for(int num:nums){
            numSet.add(num);
        }
        for(int num:nums){
            int reversed = reverseDigits(num);
            if(!numSet.contains(reversed)){
                return num;
            }
        }
        return -1;
    }

    private int reverseDigits(int n){
        int rev=0;
        while(n>0){
            rev=rev*10+(n%10);
            n/=10;
        }
        return rev;
    }
}