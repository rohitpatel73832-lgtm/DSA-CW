class Solution {
    public class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        Queue<Pair> q = new LinkedList<>();

        int[][] adj = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                adj[i][j] = -1;
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    q.add(new Pair(i, j));
                    adj[i][j] = 0;
                }
            }
        }

        while (q.size() > 0) {
            Pair front = q.remove();

            int r = front.row;
            int c = front.col;

            // Upper
            if (r > 0 && adj[r - 1][c] == -1) {
                adj[r - 1][c] = adj[r][c] + 1;
                q.add(new Pair(r - 1, c));
            }

            // Bottom
            if (r < m - 1 && adj[r + 1][c] == -1) {
                adj[r + 1][c] = adj[r][c] + 1;
                q.add(new Pair(r + 1, c));
            }

            // Left
            if (c > 0 && adj[r][c - 1] == -1) {
                adj[r][c - 1] = adj[r][c] + 1;
                q.add(new Pair(r, c - 1));
            }

            // Right
            if (c < n - 1 && adj[r][c + 1] == -1) {
                adj[r][c + 1] = adj[r][c] + 1;
                q.add(new Pair(r, c + 1));
            }
        }

        return adj;
    }
}