/*
 * Problem: Longest Subarray of 1's After Deleting One Element
 * LeetCode: 1493
 * URL: https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/
 * Difficulty: Medium
 * Topic: Sliding-Window
 */

class Solution {
    public int longestSubarray(int[] nums) {
        int l=0, r=0, maxLen=0, zeros=0;

        while(r<nums.length){
            if(nums[r]==0) zeros++;
            while(zeros>1){
                if(nums[l]==0) zeros--;
                l++;
            }

            //window size is (r-l+1) minus one deleted element = r-l
            int currentLen = r-l;
            maxLen = Math.max(maxLen, currentLen);
            r++;
        }
        return maxLen;
    }
}
