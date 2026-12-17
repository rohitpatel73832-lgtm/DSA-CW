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
    TreeNode xParent=null;
    TreeNode yParent=null;
    int xDepth=-1;
    int yDepth=-1;
    public boolean isCousins(TreeNode root, int x, int y) {
        dfs(root,null,0,x,y);
        return xDepth==yDepth && xParent!=yParent;
    }

    public void dfs(TreeNode root,TreeNode parent,int level, int x, int y){
        if(root==null) return;
        if(root.val==x){
            xParent=parent;
            xDepth=level;
        }
        if(root.val==y){
            yParent=parent;
            yDepth=level;
        }
        dfs(root.left,root,level+1,x,y);
        dfs(root.right,root,level+1,x,y);
    }
}