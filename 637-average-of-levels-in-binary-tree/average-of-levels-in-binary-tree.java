
class Solution {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();

        if(root == null){
            return ans;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(q.size() > 0){
            int n = q.size();
            int size = n;

            double val = 0.0;

            while(n-- > 0){
                TreeNode front = q.remove();

                val += front.val;

                if(front.left != null){
                    q.add(front.left);
                }

                if(front.right != null){
                    q.add(front.right);
                }
            }

            double avg = val / size;
            ans.add(avg);
        }

        return ans;
    }
}
