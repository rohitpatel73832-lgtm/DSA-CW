
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();

        if(root == null){
            return ans;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(q.size() > 0){
            int n = q.size();
            List<Integer> l = new ArrayList<>();

            while(n-- > 0){
                TreeNode front = q.remove();

                l.add(front.val);

                if(front.left != null){
                    q.add(front.left);
                }

                if(front.right != null){
                    q.add(front.right);
                }
            }

            ans.add(l);
        }

        return ans;
    }
}
