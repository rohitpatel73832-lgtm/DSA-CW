// class Solution {
//     public int tribonacci(int n) {
//         if(n<=0) return 0;
//         if(n<=2 && n>0) return 1;
//         int ans=(tribonacci(n-1)+tribonacci(n-2)+tribonacci(n-3));
//         return ans;
//     }
// }
//class Solution {
//     public int tri(int n,int[] dp){
//          if(n<=0) return 0;
//         if(n<=2 && n>0) return 1;
//         if(dp[n]!=0) return dp[n];
        
//         int dp[n]=(tribonacci(n-1,dp)+tribonacci(n-2,dp)+tribonacci(n-3,dp));
//     }
//     public int tribonacci(int n) {
//         int[] dp=new int[n];
       
//         return dp;
//     }
// }
class Solution {

    // public int tri(int n, int[] dp) {
    //     if (n == 0) return 0;
    //     if (n == 1 || n == 2) return 1;

    //     if (dp[n] != -1) return dp[n];

    //     dp[n] = tri(n-1, dp) + tri(n-2, dp) + tri(n-3, dp);

    //     return dp[n];
    // }

    public int tribonacci(int n) {
         int[] dp = new int[n+1];

        // for(int i=0;i<=n;i++){
        //     dp[i] = -1;
        // }

        // return tri(n, dp);

        // by bottom-up

        if(n==0) return 0;
        dp[1]=1;
        if(n>=2)dp[2]=1;
        for(int i=3; i<=n; i++){
            dp[i]=dp[i-1]+dp[i-2]+dp[i-3];
        }
        return dp[n];
    }
}