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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode head=list1, s=list1;
        for(int i=1;i<a;i++) head=head.next;
        for(int i=0;i<b;i++) s=s.next;
        head.next=list2;
        while(head.next!=null) head=head.next;
        head.next=s.next;
        return list1;
    }
}