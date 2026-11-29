/*
 * Problem: Minimum Cost to Delete Array
 * LeetCode: 4123
 * URL: https://leetcode.com/problems/minimum-cost-to-delete-array/
 * Difficulty: Hard
 * Topic: Dynamic-Programming
 */

class Solution {
    public long minCost(int[] nums) {
        int n=nums.length;
        int[] dravo=nums.clone();

        long even=0;
        long odd=Long.MAX_VALUE/2;

        for(int i=1; i<n-1; i++){
            long x = dravo[i];
            long newEven = Math.min(even, odd+x);
            long newOdd = Math.min(odd, even+x);
            even = newEven;
            odd = newOdd;
        }

        return (long) dravo[0]+dravo[n-1]+even;
    }
}
