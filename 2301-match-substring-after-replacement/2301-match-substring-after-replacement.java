
class Solution {
    public boolean matchReplacement(
        String s,
        String sub,
        char[][] mappings
    ) {
        boolean[][] allowed = new boolean[128][128];

        // Preprocess replacement mappings
        for (char[] mapping : mappings) {
            char oldChar = mapping[0];
            char newChar = mapping[1];

            allowed[oldChar][newChar] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Try every possible starting position
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char target = sub.charAt(j);
                char current = s.charAt(i + j);

                // Direct match or allowed replacement
                if (target != current &&
                    !allowed[target][current]) {

                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
