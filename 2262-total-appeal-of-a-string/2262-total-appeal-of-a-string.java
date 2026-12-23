
import java.util.*;

class Solution {
    public long appealSum(String s) {

        int n = s.length();

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long ans = 0;

        for (int i = 0; i < n; i++) {

            int idx = s.charAt(i) - 'a';

            int prev = last[idx];

            ans += (long)(i - prev) * (n - i);

            last[idx] = i;
        }

        return ans;
    }
}
