/*
 * Problem: Fruit Into Baskets
 * LeetCode: 904
 * URL: https://leetcode.com/problems/fruit-into-baskets/
 * Difficulty: Medium
 * Topic: Sliding-Window
 */

import java.util.HashMap;

class Solution {
    public int totalFruit(int[] fruits) {
        int l=0, r=0, maxLen=0;
        HashMap<Integer, Integer> map = new HashMap<>();
        while(r<fruits.length){
            map.put(fruits[r], map.getOrDefault(fruits[r], 0)+1);
            while(map.size()>2){
                map.put(fruits[l], map.get(fruits[l])-1);
                if(map.get(fruits[l])==0) map.remove(fruits[l]);
                l++;
            }
            int currLen=r-l+1;
            maxLen=Math.max(maxLen, currLen);
            r++;
        }
        return maxLen;
    }
}
