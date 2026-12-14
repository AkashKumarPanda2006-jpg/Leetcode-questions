class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int ans = countDown(grid);

        // Reverse the rows
        int[][] reversed = new int[m][n];

        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i].clone();
        }

        ans += countDown(reversed);

        return ans;
    }

    private int countDown(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        // Copy the original grid
        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }

        int count = 0;

        // Bottom to top
        for (int i = m - 2; i >= 0; i--) {

            for (int j = 1; j < n - 1; j++) {

                if (dp[i][j] == 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j - 1],
                        Math.min(
                            dp[i + 1][j],
                            dp[i + 1][j + 1]
                        )
                    );

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}