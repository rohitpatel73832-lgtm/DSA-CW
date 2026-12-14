class Solution {
    public class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public int[][] floodFill(int[][] img, int sr, int sc, int color) {
        int m = img.length;
        int n = img[0].length;

        int[][] adj = new int[m][n];

        int oldColor = img[sr][sc];

        if (oldColor == color) {
            return img;
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                adj[i][j] = img[i][j];
            }
        }

        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(sr, sc));
        adj[sr][sc] = color;

        while (q.size() > 0) {
            Pair front = q.remove();

            int r = front.row;
            int cl = front.col;

            // Upper
            if (r > 0 && adj[r - 1][cl] == oldColor) {
                q.add(new Pair(r - 1, cl));
                adj[r - 1][cl] = color;
            }

            // Lower
            if (r < m - 1 && adj[r + 1][cl] == oldColor) {
                q.add(new Pair(r + 1, cl));
                adj[r + 1][cl] = color;
            }

            // Left
            if (cl > 0 && adj[r][cl - 1] == oldColor) {
                q.add(new Pair(r, cl - 1));
                adj[r][cl - 1] = color;
            }

            // Right
            if (cl < n - 1 && adj[r][cl + 1] == oldColor) {
                q.add(new Pair(r, cl + 1));
                adj[r][cl + 1] = color;
            }
        }

        return adj;
    }
}