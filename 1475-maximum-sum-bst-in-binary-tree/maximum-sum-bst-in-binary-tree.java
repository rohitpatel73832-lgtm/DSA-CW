class Solution {
    //     boolean ans = true;
    //     int max = 0;

    //     public void validate(TreeNode root, long min, long max) {
    //         if(root == null) return;

    //         if(root.val <= min || root.val >= max) {
    //             ans = false;
    //             return;
    //         }

    //         if(root.left != null && root.left.val >= root.val) {
    //             ans = false;
    //             return;
    //         }

    //         if(root.right != null && root.right.val <= root.val) {
    //             ans = false;
    //             return;
    //         }

    //         validate(root.left, min, root.val);
    //         validate(root.right, root.val, max);
    //     }

    //     public boolean isValidBST(TreeNode root) {
    //         ans = true;
    //         validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    //         return ans;
    //     }

    //     public int sum(TreeNode root) {
    //         if(root == null) return 0;

    //         int left=sum(root.left) ;
    //         int right=sum(root.right);
    //         return root.val+left+right;
    //     }

    //     public void solve(TreeNode root) {
    //         if(root == null) return;

    //         if(isValidBST(root)) {
    //             max = Math.max(max, sum(root));
    //         }

    //         solve(root.left);
    //         solve(root.right);
    //     }

    //     public int maxSumBST(TreeNode root) {
    //         max = 0;
    //         solve(root);
    //         return max;
    //     }

    int maxSum=Integer.MIN_VALUE;

    public int[] solve(TreeNode root){
        if(root==null){
            return new int[]{1,Integer.MAX_VALUE,Integer.MIN_VALUE,0};
        }
        int[] left=solve(root.left);
        int[] right=solve(root.right);

        if(left[0]==1 && right[0]==1 && root.val>left[2] && root.val<right[1]){
            int sum=left[3]+right[3]+root.val;
            maxSum=Math.max(maxSum,sum);
            int min=Math.min(left[1],root.val);
            int max=Math.max(right[2],root.val);

            return new int[]{1,min,max,sum};
        }
        return new int[]{0,0,0,0};
    }
    public int maxSumBST(TreeNode root){
        maxSum=0;
        solve(root);
        return maxSum;
    }

}