/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int prev = 0;
    int min = Integer.MAX_VALUE;
    void preOrder(TreeNode root){
        if(root==null)return ;
    //    min =Math.min(min,(Math.min(root.val- left , Math.abs(right - root.val))));
       
        preOrder(root.left);
        int diff = (prev==root.val)?Integer.MAX_VALUE:Math.abs(prev-root.val);
         min = Math.min(min,diff);
         prev = root.val;
       

        preOrder(root.right);
        
    }
    public int getMinimumDifference(TreeNode root) {
    
    prev = root.val;
    preOrder(root);
    return min;
    }
}