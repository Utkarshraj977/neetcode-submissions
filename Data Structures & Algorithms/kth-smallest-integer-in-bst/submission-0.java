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
    public int kthSmallest(TreeNode root, int k) {
        int[] cnt={0};
        int[] ans={0};
        helper(root,k,cnt,ans);
        return ans[0];
    }
    private void helper(TreeNode root,int k,int[] cnt,int[] ans){
        if(root==null) return;
        helper(root.left,k,cnt,ans);
        cnt[0]++;
        if(cnt[0]==k) ans[0]=root.val;
        helper(root.right,k,cnt,ans);
    }
}

