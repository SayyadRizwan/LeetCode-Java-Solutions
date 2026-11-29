/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    TreeNode lca(TreeNode root,TreeNode p,TreeNode q){
        if(root==null){
            return null;
        }
        int rootVal = root.val;
        int pVal = p.val;
        int qVal = q.val;
        if(rootVal==p.val || rootVal==q.val)return root;
        if(rootVal>pVal && rootVal>qVal){
            return lca(root.left , p,q);
        }
        if(rootVal<pVal && rootVal<qVal)return lca(root.right,p,q);
       return root;
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return lca(root,p,q);
    }
}