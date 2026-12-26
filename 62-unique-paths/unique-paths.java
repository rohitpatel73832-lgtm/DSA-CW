class Solution {
    // public int helper(int r,int c,int m, int n,int[][] dp){

    //     if(r>=m || c>=n) return 0;

    //     if(r==m-1 && c==n-1) return 1;

    //     if(dp[r][c]!=-1) return dp[r][c];

    //     int right = helper(r,c+1,m,n,dp);
    //     int down  = helper(r+1,c,m,n,dp);

    //     return dp[r][c] = right + down;
    // }

    public int uniquePaths(int m, int n) {

        int[][] dp = new int[m][n];

        //    for(int i=0;i<m;i++){
        //       for(int j=0;j<n;j++){
        //         dp[i][j] = -1;
        //       }
        //    }

        //    return helper(0,0,m,n,dp);

        //top-down(tabulation)

        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }

        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }

        return dp[m-1][n-1];

    }
}