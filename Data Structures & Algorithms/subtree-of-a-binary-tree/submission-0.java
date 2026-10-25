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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

           return solve(root,subRoot);

    }

    private boolean solve(TreeNode p,TreeNode q){

       if (p == null) return false;
       
        return isSameTree(p,q)|| solve(p.left,q)|| solve(p.right,q);
        
        
    }
   private boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true; // Both are null, so they're identical
        if (p == null || q == null) return false; // One is null, and the other isn't
        
        // Compare current nodes and recursively compare left and right subtrees
        return (p.val == q.val) && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
