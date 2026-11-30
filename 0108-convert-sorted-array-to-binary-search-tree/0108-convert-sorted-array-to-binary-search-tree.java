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

TreeNode helper(int nums[],int start,int end){
    if(start<0 || end>=nums.length)return null;
    if(start>end)return null;
    int mid = (start +(end - start)/2);
    TreeNode temp = new TreeNode(nums[mid]);
 
    temp.left = helper(nums,start,mid-1);
    temp.right = helper(nums,mid+1,end);
    return temp;
}

    public TreeNode sortedArrayToBST(int[] nums) {
        return helper(nums,0,nums.length-1);
    }
}