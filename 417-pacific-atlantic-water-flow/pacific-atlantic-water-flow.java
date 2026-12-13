class Solution {
    public class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public void bfs(int row, int col, int[][] heights, boolean[][] vis) {
        int m = heights.length;
        int n = heights[0].length;

        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(row, col));
        vis[row][col] = true;

        while (!q.isEmpty()) {
            Pair curr = q.remove();

            int r = curr.row;
            int c = curr.col;

            // Up
            if (r - 1 >= 0 && !vis[r - 1][c] &&
                heights[r - 1][c] >= heights[r][c]) {
                vis[r - 1][c] = true;
                q.add(new Pair(r - 1, c));
            }

            // Down
            if (r + 1 < m && !vis[r + 1][c] &&
                heights[r + 1][c] >= heights[r][c]) {
                vis[r + 1][c] = true;
                q.add(new Pair(r + 1, c));
            }

            // Left
            if (c - 1 >= 0 && !vis[r][c - 1] &&
                heights[r][c - 1] >= heights[r][c]) {
                vis[r][c - 1] = true;
                q.add(new Pair(r, c - 1));
            }

            // Right
            if (c + 1 < n && !vis[r][c + 1] &&
                heights[r][c + 1] >= heights[r][c]) {
                vis[r][c + 1] = true;
                q.add(new Pair(r, c + 1));
            }
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        boolean[][] p = new boolean[m][n];
        boolean[][] a = new boolean[m][n];

        // Pacific - first row
        for (int j = 0; j < n; j++) {
            bfs(0, j, heights, p);
        }

        // Pacific - first column
        for (int i = 0; i < m; i++) {
            bfs(i, 0, heights, p);
        }

        // Atlantic - last column
        for (int i = 0; i < m; i++) {
            bfs(i, n - 1, heights, a);
        }

        // Atlantic - last row
        for (int j = 0; j < n; j++) {
            bfs(m - 1, j, heights, a);
        }

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (p[i][j] && a[i][j]) {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(i);
                    temp.add(j);
                    ans.add(temp);
                }
            }
        }

        return ans;
    }
}