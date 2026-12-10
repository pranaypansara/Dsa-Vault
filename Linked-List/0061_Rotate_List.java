/*
 * Problem: Rotate List
 * LeetCode: 61
 * URL: https://leetcode.com/problems/rotate-list/
 * Difficulty: Medium
 * Topic: Linked-List
 */

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null) return head;

        //if k is very big
        int len=1;
        ListNode curr=head;
        while(curr.next!=null){
            curr=curr.next;
            len++;
        }
        k=k%len;

        //rotate
        for(int i=0; i<=k-1; i++){
            ListNode temp = head;
            while(temp.next.next!=null) temp=temp.next;

            //update head
            ListNode newHead = temp.next;
            newHead.next = head;
            head = newHead;

            //update tail
            temp.next=null;
        }
        return head;
    }
}

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}