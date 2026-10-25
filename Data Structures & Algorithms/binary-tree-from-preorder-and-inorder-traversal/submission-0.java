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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        
        int start=0;
        int end=inorder.length-1;

        return solve(preorder,inorder,start,end);

    }
    private TreeNode solve(int[] preorder, int[] inorder,int start,int end){

        if(start>end) return null;

        TreeNode root=new TreeNode(preorder[rootIndex++]);
        if(start==end) return root;
       int mid= search(inorder,root.val);
        root.left=solve(preorder,inorder,start,mid-1);
        root.right=solve(preorder,inorder,mid+1,end);
        return root;
    }
    private int search(int[] arr,int target){

            for(int i=0;i<arr.length;i++)
            {
                if(arr[i]==target) return i;
            }
            return -1;
    }
}
