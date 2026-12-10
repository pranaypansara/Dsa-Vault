/*
 * Problem: Binary Subarrays With Sum
 * LeetCode: 930
 * URL: https://leetcode.com/problems/binary-subarrays-with-sum/
 * Difficulty: Medium
 * Topic: Hashing
 */

import java.util.HashMap;

class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        //localsum - frequency
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0;
        int cnt = 0;
        for(int i=0; i<nums.length; i++){
            sum += nums[i];
            cnt += map.getOrDefault(sum-goal, 0);
            map.put(sum, map.getOrDefault(sum, 0)+1);
        }
        return cnt;
    }
}
