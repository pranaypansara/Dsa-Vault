/*
 * Problem: Maximum Points You Can Obtain from Cards
 * LeetCode: 1423
 * URL: https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
 * Difficulty: Medium
 * Topic: Sliding-Window
 */

class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int lsum=0, rsum=0, maxsum=0;
        for(int i=0; i<=k-1; i++){
            lsum+=cardPoints[i];
        }
        maxsum=lsum;

        int r_index=cardPoints.length-1;
        for(int i=k-1; i>=0; i--){
            lsum-=cardPoints[i];
            rsum+=cardPoints[r_index];
            r_index--;
            maxsum=Math.max(maxsum, lsum+rsum);
        }
        return maxsum;
    }
}
