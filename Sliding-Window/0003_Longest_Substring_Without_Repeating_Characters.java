/*
 * Problem: Longest Substring Without Repeating Characters
 * LeetCode: 3
 * URL: https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * Difficulty: Medium
 * Topic: Sliding-Window
 */

import java.util.Arrays;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] hash = new int[256];
        Arrays.fill(hash, -1);
        int l=0, r=0, maxLen=0;

        while(r<s.length()){
            if(hash[s.charAt(r)]!=-1){
                if(hash[s.charAt(r)]>=l){
                    l=hash[s.charAt(r)]+1;
                }
            }
            int len=r-l+1;
            maxLen = Math.max(maxLen, len);
            hash[s.charAt(r)]=r;
            r++;
        }

        return maxLen;
    }
}
