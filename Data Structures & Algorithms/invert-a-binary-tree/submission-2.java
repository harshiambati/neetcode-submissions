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
    public TreeNode invertTree(TreeNode root) {
        // check if root is null
        if(root == null){
            return null;
        }

        // need something to store one of the nodes so temp
        TreeNode temp = root.left;
        // switch
        // root.left = root.right;
        // root.right = temp;

        // recursive calls
        root.left = invertTree(root.right); // make root.left the root
        root.right = invertTree(temp); // make root.right the root

        return root;
    }
}
