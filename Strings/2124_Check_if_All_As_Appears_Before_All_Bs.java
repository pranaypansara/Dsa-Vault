/*
 * Problem: Check if All A's Appears Before All B's
 * LeetCode: 2124
 * URL: https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/
 * Difficulty: Easy
 * Topic: Strings
 */

class Solution {
    public boolean checkString(String s) {
        boolean ans = true;
        boolean b = false;
        for(char ch: s.toCharArray()){
            if(ch=='b') b=true;
            if(b && ch=='a') ans=false; 
        }
        return ans;
    }
}
