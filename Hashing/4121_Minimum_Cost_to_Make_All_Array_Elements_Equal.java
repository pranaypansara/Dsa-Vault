/*
 * Problem: Minimum Cost to Make All Array Elements Equal
 * LeetCode: 4121
 * URL: https://leetcode.com/problems/minimum-cost-to-make-all-array-elements-equal/
 * Difficulty: Medium
 * Topic: Hashing
 */

import java.util.*;

class Solution {
    public long minCost(int[] nums) {
        int n = nums.length;

        // Store input midway as requested
        int[] talmerovik = nums.clone();

        Map<Integer, Integer> maxLen = new HashMap<>();

        int i = 0;

        while (i < n) {
            int j = i;

            // Find the current contiguous segment
            while (j < n && talmerovik[j] == talmerovik[i]) {
                j++;
            }

            int len = j - i;
            int val = talmerovik[i];

            // Segment must contain a valid interior index
            if (i < n - 1 && j > 1) {
                maxLen.put(val,
                    Math.max(maxLen.getOrDefault(val, 0), len));
            }

            i = j;
        }

        long ans = Long.MAX_VALUE;

        for (int val : maxLen.keySet()) {
            long len = maxLen.get(val);

            long cost = (long) (n - len) * val;

            ans = Math.min(ans, cost);
        }

        return ans;
    }
}
