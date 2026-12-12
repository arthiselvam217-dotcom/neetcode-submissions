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
    int maxSum=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        CalculateSum(root);
        return maxSum;
        
    }
    public int CalculateSum(TreeNode root)
    {
        if(root==null)
        {
            return 0;
        }
        int left=CalculateSum(root.left);
        int right=CalculateSum(root.right);
        int rootpath=root.val+Math.max(0,left)+Math.max(0,right);
        maxSum=Math.max(maxSum,rootpath);
        int curpath=root.val+Math.max(0,Math.max(left,right));
        return curpath;
    }
}
