class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int[][] ans = new int[n][m];
        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 0) {
                    q.offer(new int[]{i, j});
                } else {
                    ans[i][j] = -1;
                }
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            if (r - 1 >= 0 && ans[r - 1][c] == -1) {
                ans[r - 1][c] = ans[r][c] + 1;
                q.offer(new int[]{r - 1, c});
            }
            if (r + 1 < n && ans[r + 1][c] == -1) {
                ans[r + 1][c] = ans[r][c] + 1;
                q.offer(new int[]{r + 1, c});
            }
            if (c - 1 >= 0 && ans[r][c - 1] == -1) {
                ans[r][c - 1] = ans[r][c] + 1;
                q.offer(new int[]{r, c - 1});
            }
            if (c + 1 < m && ans[r][c + 1] == -1) {
                ans[r][c + 1] = ans[r][c] + 1;
                q.offer(new int[]{r, c + 1});
            }
        }
        return ans;
    }
}