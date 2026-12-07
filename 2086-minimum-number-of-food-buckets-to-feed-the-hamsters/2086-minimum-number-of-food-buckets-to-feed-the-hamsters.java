
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {

            if (hamsters.charAt(i) != 'H') {
                continue;
            }

            // Prefer placing a bucket on the right
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                buckets++;

                // Skip the bucket position and the next
                // hamster, which is also fed by this bucket.
                i += 2;
            }

            // Otherwise, use the empty position on the left
            else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                buckets++;
            }

            // No available adjacent empty position
            else {
                return -1;
            }
        }

        return buckets;
    }
}
