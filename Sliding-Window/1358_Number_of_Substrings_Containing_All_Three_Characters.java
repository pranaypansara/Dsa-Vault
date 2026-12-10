/*
 * Problem: Number of Substrings Containing All Three Characters
 * LeetCode: 1358
 * URL: https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/
 * Difficulty: Medium
 * Topic: Sliding-Window
 */

class Solution {
    public int numberOfSubstrings(String s) {
        int[] hash = {-1, -1, -1};
        int cnt = 0;
        
        for(int i=0; i<s.length(); i++){
            hash[s.charAt(i)-'a']=i;
            int min = min(hash);
            if(min!=-1){
                cnt+=min+1;
            }
        }
        return cnt;
    }

    private int min(int[] arr){
        int min=arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
}
