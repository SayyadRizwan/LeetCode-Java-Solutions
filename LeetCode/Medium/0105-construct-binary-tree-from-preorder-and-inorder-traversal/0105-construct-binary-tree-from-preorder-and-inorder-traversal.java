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
    HashMap<Integer,Integer> hm = new HashMap<>();
    int idx =0;
    TreeNode build(int[] preorder,int[] inorder,int start,int end){
        if(start>end)return null;
        if(idx>=inorder.length)return null;
        // if(start<0 || end>=preorder.length)return null;
     //   if(start==end)return new TreeNode(inorder[start]);
        TreeNode root = new TreeNode(preorder[idx++]);
        int val = hm.get(root.val);
        root.left = build(preorder,inorder,start,val-1);
        root.right = build(preorder,inorder,val+1,end);
        return root;
        
        


    
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++)hm.put(inorder[i],i);
        return build(preorder,inorder,0,preorder.length-1);
    }
}