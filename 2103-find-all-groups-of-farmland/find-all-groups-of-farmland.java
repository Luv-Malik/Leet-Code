import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // Skip forested land or cells that are not a top-left corner
                if (land[r][c] == 0) continue;
                if (r > 0 && land[r - 1][c] == 1) continue;
                if (c > 0 && land[r][c - 1] == 1) continue;

                // Expand down to find the bottom row of this rectangle
                int bottom = r;
                while (bottom + 1 < m && land[bottom + 1][c] == 1) {
                    bottom++;
                }

                // Expand right to find the rightmost column of this rectangle
                int right = c;
                while (right + 1 < n && land[bottom][right + 1] == 1) {
                    right++;
                }

                result.add(new int[]{r, c, bottom, right});
            }
        }

        return result.toArray(new int[0][]);
    }
}