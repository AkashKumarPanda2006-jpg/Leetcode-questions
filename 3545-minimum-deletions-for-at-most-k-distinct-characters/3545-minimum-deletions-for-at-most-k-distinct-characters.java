
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Step 1: Count frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Step 2: Collect non-zero frequencies
        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        int distinct = list.size();

        // Already satisfies the condition
        if (distinct <= k) {
            return 0;
        }

        // Step 3: Sort frequencies
        Collections.sort(list);

        int deletions = 0;
        int remove = distinct - k;

        // Remove the least frequent characters
        for (int i = 0; i < remove; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}
