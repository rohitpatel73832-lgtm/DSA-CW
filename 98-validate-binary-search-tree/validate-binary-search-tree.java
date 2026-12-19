class Solution {
    // boolean ans = true;

    // public void validate(TreeNode root, long min, long max) {
    //     if(root == null) return;

    //     if(root.val <= min || root.val >= max) {
    //         ans = false;
    //         return;
    //     }

    //     if(root.left != null && root.left.val >= root.val) {
    //         ans = false;
    //         return;
    //     }

    //     if(root.right != null && root.right.val <= root.val) {
    //         ans = false;
    //         return;
    //     }

    //     validate(root.left, min, root.val);
    //     validate(root.right, root.val, max);
    // }

    // public boolean isValidBST(TreeNode root) {
    //     ans = true;
    //     validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    //     return ans;
    // }

    public void inorder(TreeNode root, List<Integer> list){
        if(root==null) return;
        inorder(root.left,list);
        list.add(root.val);
        inorder(root.right,list);
    }
    public boolean isValidBST(TreeNode root){
        List<Integer> list= new ArrayList<>();
        inorder(root,list);
        int i=0;
        int j=1;
        boolean ans=true;
        while(j<list.size()){
            if(list.get(i)>=list.get(j)){
                ans=false;
                break;
            }
            i++;
            j++;
        }
        return ans;
    }
}