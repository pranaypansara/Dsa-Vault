/*
 * Problem: Assign Umbrella on Rainy Days
 * LeetCode: 4116
 * URL: https://leetcode.com/problems/assign-umbrella-on-rainy-days/
 * Difficulty: Easy
 * Topic: Greedy
 */

class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n=rain.length;
        String[] ans = new String[n];

        int alice=0;
        int bob=0;

        for(int i=0; i<n; i++){
            boolean aliceNeed = (i<n-1 && rain[i]==1 && rain[i+1]==1);
            boolean bobNeed = (rain[i]==1);

            if(aliceNeed && bobNeed){
                if(alice<=bob){
                    ans[i]="Alice";
                    alice++;
                }else{
                    ans[i]="Bob";
                    bob++;
                }
            }
            else if(aliceNeed){
                ans[i]="Alice";
                alice++;
            }
            else if(bobNeed){
                ans[i]="Bob";
                bob++;
            }
            else{
                ans[i]="None";
            }
        }
        return ans;
    }
}
