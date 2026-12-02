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
    TreeNode prev =new TreeNode(Integer.MIN_VALUE);
    TreeNode first = null;
    TreeNode middle=null;
    TreeNode last=null;

    void bst(TreeNode root){
        if(root==null)return;
        bst(root.left);
        if(prev!=null){
            if(prev.val>root.val){
                if(first==null){
                first = prev;
                middle = root;
                }
                else last =root;
            }
        }
        prev = root;
        bst(root.right);
        }


    
    public void recoverTree(TreeNode root) {
        bst(root);


 if(last!=null){
       int temp = first.val;
        first.val = last.val;
        last.val = temp;
       }

       else{
        int temp = middle.val;
        middle.val = first.val;
        first.val = temp;
       }
      
    }
}