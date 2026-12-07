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
    public List<Integer> rightSideView(TreeNode root) {
        if(root==null)
        {
            return new ArrayList<>();
        }
            Deque<TreeNode>queue=new ArrayDeque<>();
            queue.offer(root);
            List<Integer>list=new LinkedList<>();
            while(!queue.isEmpty())
            {
                int size=queue.size();
                TreeNode last=queue.peekLast();
                list.add(last.val);
              
                while(size>0)
                {
                      TreeNode node=queue.poll();
                    
                    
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
                
            }
            return list;
        
    }
}
