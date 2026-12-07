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
    public int maxLevelSum(TreeNode root) {
        int level = 0;
        int maxsum = Integer.MIN_VALUE;
        int avani= 0;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size = q.size();
            int sum = 0;
            level++;
            for(int i =0;i<size;i++){
                TreeNode ex = q.poll();
                sum+=ex.val;
                if(ex.left!=null) q.add(ex.left);
                if(ex.right!=null) q.add(ex.right);
            }
            if(sum>maxsum){
                maxsum = sum;
                avani = level;
            }
        }
        return avani;
    }
}