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
    public int goodNodes(TreeNode root) {
        if (root == null)
            return 0;
        int arr[] = {0};
        helper(root, root.val, arr);
        return arr[0];
    }
    private void helper(TreeNode r, int max, int[] ans) {
        if (r == null)
            return;
        if (r.val >= max) {
            ans[0]++;
            max = r.val;
        }
        helper(r.left,max,ans);
        helper(r.right,max,ans);
    }
}
