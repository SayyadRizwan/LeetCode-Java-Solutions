/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

      String data(TreeNode root){
        if(root==null)return "null";
        String curr =""+root.val;
        String left = "" +data(root.left);
        String right ="" + data(root.right);
        return curr +"," + left  +"," +right ;
    }


    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        return data(root);
    }
    int idx;
    TreeNode des(String[] arr){
        if(idx>=arr.length){
            
            return null;
        }
        if(arr[idx].equals("null") || arr[idx].equals("")){
            idx++;
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(arr[idx]));
        idx++;
        root.left = des(arr);
        root.right = des(arr);
        return root;
    }




    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        idx=0;
       String[] arr = data.split(",", -1);
        return des(arr);
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));