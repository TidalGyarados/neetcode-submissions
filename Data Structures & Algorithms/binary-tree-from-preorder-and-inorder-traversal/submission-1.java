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
     int preorderIndex = 0;
    HashMap <Integer, Integer> inOrderIndexMap = new HashMap<>();
    
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i =0; i < inorder.length; i++) {
            inOrderIndexMap.put(inorder[i], i);
        }
        return dfs(preorder, 0, inorder.length-1);
    }

    private TreeNode dfs(int[] preOrder, int left, int right) {
        if (left > right) {
            return null;
        }
        int value = preOrder[preorderIndex++];
        TreeNode root = new TreeNode(value);
        int mid = inOrderIndexMap.get(value);
        root.left = dfs(preOrder, left, mid -1);
        root.right = dfs(preOrder, mid+1, right);
        return root;
    }
}
