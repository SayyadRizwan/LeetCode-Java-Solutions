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
   ListNode Merge(ListNode l1,ListNode l2){
        if(l1==null)return l2;
        if(l2==null)return l1;
        if(l1.val<=l2.val){
            l1.next = Merge(l1.next,l2);
            return l1;
        }
        else{
            l2.next =Merge(l1,l2.next);
            return l2;
        }
        
    }

    ListNode PartitionAndMerge(int start,int end,ListNode[] lists){
        if(start<0 || end<0)return null;
        if(start==end)return lists[start];
        int mid = start +(end-start)/2;
       return Merge(PartitionAndMerge(start,mid,lists),PartitionAndMerge(mid+1,end,lists));
    }

    public ListNode mergeKLists(ListNode[] lists) {
        return PartitionAndMerge(0,lists.length-1,lists);
    }
}