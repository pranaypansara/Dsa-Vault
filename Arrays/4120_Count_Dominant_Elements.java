/*
 * Problem: Count Dominant Elements
 * LeetCode: 4120
 * URL: https://leetcode.com/problems/count-dominant-elements/
 * Difficulty: Easy
 * Topic: Arrays
 */

class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            long sum = 0;
            int neighbors = 0;

            if (i > 0) {
                sum += nums[i - 1];
                neighbors++;
            }

            if (i < n - 1) {
                sum += nums[i + 1];
                neighbors++;
            }

            if (neighbors == 0 || (long) nums[i] * neighbors >= sum) {
                count++;
            }
        }
        return count;
    }
}
