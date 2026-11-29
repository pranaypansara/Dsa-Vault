/*
 * Problem: Minimum Range After Sum Operations
 * LeetCode: 4117
 * URL: https://leetcode.com/problems/minimum-range-after-sum-operations/
 * Difficulty: Medium
 * Topic: Math
 */

import java.util.Arrays;

class Solution {
    public int minRange(int a, int b, int c) {
        int[] arr = {a,b,c};
        Arrays.sort(arr);
        int range = arr[2]-arr[0];
        return Math.min(range, arr[1]);
    }
}
