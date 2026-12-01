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
    int idx;
    TreeNode TreeBuild(int[] in , int[] post ,int start ,int end){
        if(start>end || (start<0 || end>=in.length))return null;
        if(idx<0)return null;
        int mid = hm.get(post[idx--]);
        TreeNode root = new TreeNode(in[mid]);
        root.right = TreeBuild(in,post,mid+1,end);

        root.left = TreeBuild(in,post,start,mid-1);
        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
    for(int i=0;i<inorder.length;i++)hm.put(inorder[i],i);
    idx=inorder.length-1;
    return TreeBuild(inorder,postorder,0,idx);
    }
}