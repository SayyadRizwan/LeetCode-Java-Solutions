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
    int idx;

    TreeNode bst(int[] preorder,int min ,int max){
       if(idx>=preorder.length)return null;
       int curr =preorder[idx];
       if(curr>max || curr<min){
        return null;
       }
       idx++;
       TreeNode root = new TreeNode(curr);
       root.left = bst(preorder,min,curr);
       root.right = bst(preorder,curr,max);
       
       return root;
       

    }
    public TreeNode bstFromPreorder(int[] preorder) {
        return bst(preorder,0,Integer.MAX_VALUE);
    }
}