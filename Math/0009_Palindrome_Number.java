/*
 * Problem: Palindrome Number
 * LeetCode: 9
 * URL: https://leetcode.com/problems/palindrome-number/
 * Difficulty: Easy
 * Topic: Math
 */

class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int x2=x;
        int rev=0;
        while(x2!=0){
            int temp = x2%10;
            rev*=10;
            rev+=temp;
            x2/=10;
        }
        if(rev==x) return true;
        return false;
    }
}
