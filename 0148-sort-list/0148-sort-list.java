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
    ListNode merge(ListNode l1,ListNode l2){
        ListNode rootHead = new ListNode(-2);
        ListNode root = rootHead;
        ListNode ptr1 = l1;
        ListNode ptr2 = l2;
        while(ptr1!=null && ptr2!=null){
            if(ptr1.val<=ptr2.val){
                root.next=ptr1;
                root=root.next;
                ptr1 = ptr1.next;
            }
            else{
             root.next=ptr2;
                root=root.next;
                ptr2 = ptr2.next;
            }
        }
        while(ptr1!=null){
             root.next=ptr1;
                root=root.next;
                ptr1 = ptr1.next;
        }
        while(ptr2!=null){
        root.next=ptr2;
                root=root.next;
                ptr2 = ptr2.next;
        }
        return rootHead.next;
    }
   ListNode findMiddle(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;
    ListNode prev = null;

    while (fast != null && fast.next != null) {
        prev = slow;
        slow = slow.next;
        fast = fast.next.next;
    }

    prev.next = null;
    return slow;
}
    ListNode divide(ListNode head){
      
        if(head==null||head.next==null)return head;
        ListNode middle = findMiddle(head);
        ListNode left = divide(head);
        ListNode right = divide(middle);
        return merge(left,right);

    }

    public ListNode sortList(ListNode head) {
        return divide(head);
    }
}