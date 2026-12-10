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
    public ListNode partition(ListNode head, int x) {
        ListNode prevroot = new ListNode(0);
        ListNode prev = prevroot;
        ListNode currnext = new ListNode(0);
        ListNode current = currnext;
        ListNode nextroot= new ListNode(0);
        ListNode next= nextroot;
        ListNode curr = head;
        while(curr!=null){
            if(curr.val<x){
                prev.next = curr;
                prev= prev.next;
            }
            // else if(curr.val==x){
            //     current.next = curr;
            //     current = current.next;
            // }
            else{
                next.next = curr;
                next = next.next;
            }
            curr=curr.next;
        }

        next.next=null;
        prev.next = nextroot.next;
   //   current.next = nextroot.next;
        return prevroot.next;
        
        
    }
};