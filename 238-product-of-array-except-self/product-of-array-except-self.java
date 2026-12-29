class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;

        int[] ans = new int[n];
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        int p = 1;
        int s = 1;

        // Prefix product
        for(int i = 0; i < n; i++) {
            p = p * nums[i];
            prefix[i] = p;
        }

        // Suffix product
        for(int i = n-1; i >= 0; i--) {
            s = s * nums[i];
            suffix[i] = s;
        }

        // Calculate answer
        for(int i = 0; i < n; i++) {

            if(i == 0) {
                ans[i] = suffix[i+1];
            }
            else if(i == n-1) {
                ans[i] = prefix[i-1];
            }
            else {
                ans[i] = prefix[i-1] * suffix[i+1];
            }
        }

        return ans;
    }
}