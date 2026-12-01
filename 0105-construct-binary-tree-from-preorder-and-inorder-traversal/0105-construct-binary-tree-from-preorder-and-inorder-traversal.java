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
    HashSet<Integer> visited = new HashSet<>();
    int idx=0;
    HashMap<Integer,Integer> hm = new HashMap<>();
    TreeNode treeBuild(int[] preorder, int[] inorder,int start,int end){
        if(start<0 || (end>=preorder.length || (start>end)))return null;
        int mid = hm.get(preorder[idx++]);
        TreeNode root = new TreeNode(inorder[mid]);
        root.left = treeBuild(preorder,inorder,start,mid-1);
        root.right = treeBuild(preorder,inorder,mid+1,end);
        return root;

    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++)hm.put(inorder[i],i);
        return treeBuild(preorder,inorder,0,preorder.length-1);
    }
}