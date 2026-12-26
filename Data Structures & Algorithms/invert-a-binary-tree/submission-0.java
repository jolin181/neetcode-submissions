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
        find(root);
        return root;
    }
    private void find(TreeNode root){
        if(root==null ||(root.left==null&&root.right==null)){
            return ;
        }

        TreeNode tem=root.left;
        root.left=root.right;
        root.right=tem;

        find(root.left);
        find(root.right);
    }
}
