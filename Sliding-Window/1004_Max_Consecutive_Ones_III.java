/*
 * Problem: Max Consecutive Ones III
 * LeetCode: 1004
 * URL: https://leetcode.com/problems/max-consecutive-ones-iii/
 * Difficulty: Medium
 * Topic: Sliding-Window
 */

class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0, r=0, maxLen=0, zeroes=0;;
        while(r<nums.length){
            if(nums[r]==0) zeroes++;
            if(zeroes>k){
                while(nums[l]!=0){
                    l++;
                }
                l++;
                zeroes--;
            }
            int len = r-l+1;
            maxLen = Math.max(maxLen, len);
            r++;
        }
        return maxLen;
    }
}
