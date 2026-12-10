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
    public int sumEvenGrandparent(TreeNode root) {
        return dfs(root,-1,-1);
    }
    private int dfs(TreeNode root,int parent,int grandpa){
        if(root==null) return 0;
        int sum =0;
        if(grandpa%2==0){
            sum = root.val;
        }
        int l = dfs(root.left,root.val,parent);
        int r = dfs(root.right,root.val,parent);
        return sum+l+r;
    }
}