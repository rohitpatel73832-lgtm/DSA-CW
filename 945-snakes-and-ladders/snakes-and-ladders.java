
class Solution {
    public int snakesAndLadders(int[][] board) {

        int n = board.length;

        boolean[] vis = new boolean[n * n + 1];

        Queue<Integer> q = new LinkedList<>();

        q.add(1);
        vis[1] = true;

        int steps = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                int curr = q.poll();

                if (curr == n * n) {
                    return steps;
                }

                for (int dice = 1; dice <= 6; dice++) {

                    int next = curr + dice;

                    if (next > n * n) {
                        break;
                    }

                    int row = (next - 1) / n;
                    int col = (next - 1) % n;

                    if (row % 2 == 1) {
                        col = n - 1 - col;
                    }

                    row = n - 1 - row;

                    if (board[row][col] != -1) {
                        next = board[row][col];
                    }

                    if (!vis[next]) {
                        vis[next] = true;
                        q.add(next);
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}
