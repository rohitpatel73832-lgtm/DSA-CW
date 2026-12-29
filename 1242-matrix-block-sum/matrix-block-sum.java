class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {

        int n = mat.length;
        int m = mat[0].length;

        int[][] ans = new int[n][m];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                int sum = 0;

                int r1 = Math.max(0, i-k);
                int r2 = Math.min(n-1, i+k);

                int c1 = Math.max(0, j-k);
                int c2 = Math.min(m-1, j+k);

                for(int x = r1; x <= r2; x++) {
                    for(int y = c1; y <= c2; y++) {

                        sum += mat[x][y];

                    }
                }

                ans[i][j] = sum;
            }
        }

        return ans;
    }
}