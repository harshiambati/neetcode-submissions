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
    public int maxDepth(TreeNode root) {
        // return depth
        // depth = num of nodes along longest path from root down (BFS?)
            // count levels until queue empty

        Queue<TreeNode> nodes = new LinkedList<>();

        if(root != null){
            nodes.add(root);
        }
        int level = 0;
        while(!nodes.isEmpty()){
            int size = nodes.size(); // size of the queue
            for(int i = 0; i < size; i++){
                TreeNode node = nodes.poll();
                if(node.left != null){
                    nodes.add(node.left);
                }

                if(node.right != null){
                    nodes.add(node.right);
                }
            }

            level++;
        }

        return level;
    }
}
