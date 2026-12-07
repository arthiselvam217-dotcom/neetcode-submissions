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
    public List<List<Integer>> levelOrder(TreeNode root) {
            Queue<TreeNode>queue=new LinkedList<>();
            if(root==null)
            {
                return new ArrayList<>();
            }
            queue.offer(root);
            List<List<Integer>>list=new ArrayList<>();
            while(!queue.isEmpty())
            {
                int size=queue.size();
                List<Integer>listt=new LinkedList<>();
                while(size>0)
                {
                    TreeNode node=queue.poll();
                    listt.add(node.val);
                    if(node.left!=null)
                    {
                        queue.offer(node.left);
                    }
                    if(node.right!=null)
                    {
                        queue.offer(node.right);
                    }
                    size--;
                }
                list.add(listt);

            }
            return list;
        
    }
}
