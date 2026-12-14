class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Count upright pyramids (apex at top, expanding downward)
        int[][] up = new int[m][n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (i + 1 < m && j > 0 && j + 1 < n) {
                        int minSub = Math.min(up[i + 1][j - 1],
                                     Math.min(up[i + 1][j], up[i + 1][j + 1]));
                        up[i][j] = 1 + minSub;
                    } else {
                        up[i][j] = 1;
                    }
                    total += up[i][j] - 1;
                }
            }
        }

        // 2. Count inverse pyramids (apex at bottom, expanding upward)
        int[][] down = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (i - 1 >= 0 && j > 0 && j + 1 < n) {
                        int minSub = Math.min(down[i - 1][j - 1],
                                     Math.min(down[i - 1][j], down[i - 1][j + 1]));
                        down[i][j] = 1 + minSub;
                    } else {
                        down[i][j] = 1;
                    }
                    total += down[i][j] - 1;
                }
            }
        }

        return total;
    }
}