class Solution {

    public class Pair {
        int row;
        int col;
        int steps;

        Pair(int row, int col, int steps) {
            this.row = row;
            this.col = col;
            this.steps = steps;
        }
    }

    public int shortestPathBinaryMatrix(int[][] grid) {

        int n = grid.length;

        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) {
            return -1;
        }

        boolean[][] vis = new boolean[n][n];

        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(0, 0, 1));
        vis[0][0] = true;

        while (!q.isEmpty()) {

            Pair curr = q.remove();

            int r = curr.row;
            int c = curr.col;
            int steps = curr.steps;

            if (r == n - 1 && c == n - 1) {
                return steps;
            }

            // Up
            if (r - 1 >= 0 && !vis[r - 1][c] && grid[r - 1][c] == 0) {
                vis[r - 1][c] = true;
                q.add(new Pair(r - 1, c, steps + 1));
            }

            // Down
            if (r + 1 < n && !vis[r + 1][c] && grid[r + 1][c] == 0) {
                vis[r + 1][c] = true;
                q.add(new Pair(r + 1, c, steps + 1));
            }

            // Left
            if (c - 1 >= 0 && !vis[r][c - 1] && grid[r][c - 1] == 0) {
                vis[r][c - 1] = true;
                q.add(new Pair(r, c - 1, steps + 1));
            }

            // Right
            if (c + 1 < n && !vis[r][c + 1] && grid[r][c + 1] == 0) {
                vis[r][c + 1] = true;
                q.add(new Pair(r, c + 1, steps + 1));
            }

            // Top Left
            if (r - 1 >= 0 && c - 1 >= 0 &&
                !vis[r - 1][c - 1] && grid[r - 1][c - 1] == 0) {
                vis[r - 1][c - 1] = true;
                q.add(new Pair(r - 1, c - 1, steps + 1));
            }

            // Top Right
            if (r - 1 >= 0 && c + 1 < n &&
                !vis[r - 1][c + 1] && grid[r - 1][c + 1] == 0) {
                vis[r - 1][c + 1] = true;
                q.add(new Pair(r - 1, c + 1, steps + 1));
            }

            // Bottom Left
            if (r + 1 < n && c - 1 >= 0 &&
                !vis[r + 1][c - 1] && grid[r + 1][c - 1] == 0) {
                vis[r + 1][c - 1] = true;
                q.add(new Pair(r + 1, c - 1, steps + 1));
            }

            // Bottom Right
            if (r + 1 < n && c + 1 < n &&
                !vis[r + 1][c + 1] && grid[r + 1][c + 1] == 0) {
                vis[r + 1][c + 1] = true;
                q.add(new Pair(r + 1, c + 1, steps + 1));
            }
        }

        return -1;
    }
}