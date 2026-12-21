
class Solution {

    private String s1, s2;
    private int m, n;

    // diff ranges from -999 to 999
    // Use 1000 as offset for array indexing
    private byte[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {

        this.s1 = s1;
        this.s2 = s2;

        m = s1.length();
        n = s2.length();

        memo = new byte[m + 1][n + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private boolean dfs(int i, int j, int diff) {

        // Both strings finished
        if (i == m && j == n) {
            return diff == 0;
        }

        int d = diff + 1000;

        // 0 = unknown, 1 = true, -1 = false
        if (memo[i][j][d] != 0) {
            return memo[i][j][d] == 1;
        }

        boolean ans = false;

        // CASE 1: s1 is ahead
        // Advance s2 to catch up
        if (diff > 0) {

            if (j < n) {

                if (isDigit(s2.charAt(j))) {

                    int num = 0;

                    for (int k = j; k < n &&
                         isDigit(s2.charAt(k)); k++) {

                        num = num * 10 + (s2.charAt(k) - '0');

                        if (dfs(i, k + 1, diff - num)) {
                            ans = true;
                            break;
                        }
                    }

                } else {

                    ans = dfs(i, j + 1, diff - 1);
                }
            }
        }

        // CASE 2: s2 is ahead
        // Advance s1 to catch up
        else if (diff < 0) {

            if (i < m) {

                if (isDigit(s1.charAt(i))) {

                    int num = 0;

                    for (int k = i; k < m &&
                         isDigit(s1.charAt(k)); k++) {

                        num = num * 10 + (s1.charAt(k) - '0');

                        if (dfs(k + 1, j, diff + num)) {
                            ans = true;
                            break;
                        }
                    }

                } else {

                    ans = dfs(i + 1, j, diff + 1);
                }
            }
        }

        // CASE 3: Both sides are aligned
        else {

            // Parse digits from s1
            if (i < m && isDigit(s1.charAt(i))) {

                int num = 0;

                for (int k = i; k < m &&
                     isDigit(s1.charAt(k)); k++) {

                    num = num * 10 + (s1.charAt(k) - '0');

                    if (dfs(k + 1, j, diff + num)) {
                        ans = true;
                        break;
                    }
                }
            }

            // Parse digits from s2
            if (!ans && j < n && isDigit(s2.charAt(j))) {

                int num = 0;

                for (int k = j; k < n &&
                     isDigit(s2.charAt(k)); k++) {

                    num = num * 10 + (s2.charAt(k) - '0');

                    if (dfs(i, k + 1, diff - num)) {
                        ans = true;
                        break;
                    }
                }
            }

            // Compare two literal characters
            if (!ans && i < m && j < n &&
                !isDigit(s1.charAt(i)) &&
                !isDigit(s2.charAt(j)) &&
                s1.charAt(i) == s2.charAt(j)) {

                ans = dfs(i + 1, j + 1, 0);
            }
        }

        memo[i][j][d] = (byte) (ans ? 1 : -1);

        return ans;
    }
}
