class Solution {
    //public int helper(int n,int[] dp){
    //     if (n == 0 || n == 1) {
    //         return 1;
    //     }
    //     if(dp[n]!=0) return dp[n];
    //     return dp[n]=helper(n-1,dp) + helper(n-2,dp);
    // }
     public int climbStairs(int n) {
    //     int[] dp=new int[n+1];
    //     return helper(n,dp);

        int[] ans= new int[n+1];
        ans[1]=1;
        if(n>=2)ans[2]=2;
        for(int i=3;i<=n; i++){
            ans[i]=ans[i-1]+ans[i-2];
        }
        return ans[n];
    }
}