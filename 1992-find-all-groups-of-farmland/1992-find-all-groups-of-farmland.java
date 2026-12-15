import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Check whether this is a top-left corner
                if (land[i][j] == 1 &&
                    (i == 0 || land[i - 1][j] == 0) &&
                    (j == 0 || land[i][j - 1] == 0)) {

                    // Find bottom-right row
                    int bottom = i;

                    while (bottom + 1 < m &&
                           land[bottom + 1][j] == 1) {
                        bottom++;
                    }

                    // Find bottom-right column
                    int right = j;

                    while (right + 1 < n &&
                           land[bottom][right + 1] == 1) {
                        right++;
                    }

                    result.add(new int[]{i, j, bottom, right});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}