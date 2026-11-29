/*
 * Problem: Divide Intervals Into Minimum Number of Groups
 * LeetCode: 2406
 * URL: https://leetcode.com/problems/divide-intervals-into-minimum-number-of-groups/
 * Difficulty: Medium
 * Topic: Sorting
 */

import java.util.Arrays;

class Solution {
    public int minGroups(int[][] intervals) {
        int n=intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];

        //extract start and ends
        for(int i=0; i<n; i++){
            starts[i]=intervals[i][0];
            ends[i]=intervals[i][1];
        }

        //sort starts and ends
        Arrays.sort(starts);
        Arrays.sort(ends);

        int grp_cnt=0;
        int end_ptr=0;

        //Traverse through the starts
        for(int start : starts){
            if(start>ends[end_ptr]){
                end_ptr++;
            }else{
                grp_cnt++;
            }
        }

        return grp_cnt;
    }
}
