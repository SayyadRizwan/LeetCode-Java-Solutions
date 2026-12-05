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
    
    TreeNode delete(TreeNode root,int key){
        if(root==null)return null;
        

        if(root.val==key){
            if(root.left==null && root.right==null)return null;
            if(root.left ==null){root=root.right;return root;}
           else if(root.right==null){root=root.left;return root;}
           else{
                root.right =
                del(root.right);
                root.val = val;
                return root;
           }
            
            

        }
      if(key<root.val)  root.left =delete(root.left,key);
      if( key>root.val)  root.right = delete(root.right,key);
     
        return root;
    }
    int val = 0;
    TreeNode del(TreeNode root){
        if(root==null)return null;
        if(root.left==null){
             val = root.val;
            
            return root.right;
        }
        
        root.left =  del(root.left);
        return root;
    }
 

    public TreeNode deleteNode(TreeNode root, int key) {
        return delete(root,key);
    }
}