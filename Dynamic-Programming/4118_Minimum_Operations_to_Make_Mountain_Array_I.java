/*
 * Problem: Minimum Operations to Make Mountain Array I
 * LeetCode: 4118
 * URL: https://leetcode.com/problems/minimum-operations-to-make-mountain-array-i/
 * Difficulty: Medium
 * Topic: Dynamic-Programming
 */

import java.util.Arrays;

class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        if (n < 3) return -1;

        int maxVal = 1000 + n;
        int INF = 1000000000;

        int[][] left = new int[n][maxVal + 1];

        for (int[] row : left) {
            Arrays.fill(row, INF);
        }

        for (int v = 1; v <= maxVal; v++) {
            left[0][v] = Math.abs(nums[0] - v);
        }

        for (int i = 1; i < n; i++) {
            int prefix = INF;

            for (int v = 1; v <= maxVal; v++) {
                if (v > 1) {
                    prefix = Math.min(prefix, left[i - 1][v - 1]);
                }

                if (prefix != INF) {
                    left[i][v] = prefix + Math.abs(nums[i] - v);
                }
            }
        }

        int[] rightNext = new int[maxVal + 1];
        Arrays.fill(rightNext, INF);

        int ans = INF;

        for (int i = n - 1; i >= 0; i--) {
            int[] rightCur = new int[maxVal + 1];
            Arrays.fill(rightCur, INF);

            int prefix = INF;

            for (int v = 1; v <= maxVal; v++) {
                if (i == n - 1) {
                    rightCur[v] = Math.abs(nums[i] - v);
                } else {
                    if (v > 1) {
                        prefix = Math.min(prefix, rightNext[v - 1]);
                    }

                    if (prefix != INF) {
                        rightCur[v] = prefix + Math.abs(nums[i] - v);
                    }
                }

                if (i > 0 && i < n - 1) {
                    if (left[i][v] != INF &&
                        rightCur[v] != INF) {

                        int cost = left[i][v]
                                 + rightCur[v]
                                 - Math.abs(nums[i] - v);

                        ans = Math.min(ans, cost);
                    }
                }
            }

            rightNext = rightCur;
        }

        return ans == INF ? -1 : ans;
    }
}
