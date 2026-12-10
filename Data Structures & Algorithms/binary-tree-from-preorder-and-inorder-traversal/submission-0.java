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
    int preIndex=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        preIndex=0;
        return build(preorder,inorder,0,inorder.length-1);
        
        
        
    }
    public TreeNode build(int[]preorder,int[]inorder,int inStart,int inEnd)
    {
        if(inStart>inEnd)
        {
            return null;
        }
        int element=preorder[preIndex];
        preIndex++;
        TreeNode node=new TreeNode(element);
        int rootIndex=inStart;
        while(inorder[rootIndex]!=element)
        {
            rootIndex++;
        }
        node.left=build(preorder,inorder,inStart,rootIndex-1);
         node.right=build(preorder,inorder,rootIndex+1,inEnd);
         return node;

    }
}
