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
    public ListNode removeElements(ListNode head, int val) {
        ListNode root = new ListNode(val+1);
        
        root.next = head;
        ListNode rootHead = root;
        while(root!=null){
            while(root.next!=null &&  root.next.val==val){
                root.next=root.next.next;
            }
            root=root.next;
        }
            return rootHead.next;
    }

}