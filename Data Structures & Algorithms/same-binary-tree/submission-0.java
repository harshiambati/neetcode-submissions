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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // brute force: would be to compare each single node via DFS/recursion
        // compare via level
        // Edge Cases:
            // if they don't have the same number of levels, they're not equivalent

        Queue<TreeNode> pQueue = new LinkedList<>();
        Queue<TreeNode> qQueue = new LinkedList<>();

        pQueue.add(p);
        qQueue.add(q);

        while(!pQueue.isEmpty() && !qQueue.isEmpty()){
            for(int i = pQueue.size(); i > 0; i--){
                TreeNode nodeP = pQueue.poll();
                TreeNode nodeQ = qQueue.poll();
                if(nodeP == null && nodeQ == null){
                    continue;
                }

                if(nodeP == null || nodeQ == null || nodeP.val != nodeQ.val){
                    return false;
                }
                pQueue.add(nodeP.left);
                pQueue.add(nodeP.right);
                qQueue.add(nodeQ.left);
                qQueue.add(nodeQ.right);
            }
        }

        return true;
    }
}
