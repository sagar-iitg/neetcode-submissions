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
    int rootIndex=0;
    Map<Integer, Integer> inorderIndexMap = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++){
            inorderIndexMap.put(inorder[i],i);
        }
        int start=0;
        int end=inorder.length-1;

        return solve(preorder,inorder,start,end);

    }
    private TreeNode solve(int[] preorder, int[] inorder,int start,int end){

        if(start>end) return null;

        TreeNode root=new TreeNode(preorder[rootIndex++]);
        if(start==end) return root;
       int mid= inorderIndexMap.get(root.val);
        root.left=solve(preorder,inorder,start,mid-1);
        root.right=solve(preorder,inorder,mid+1,end);
        return root;
    }
    
}
