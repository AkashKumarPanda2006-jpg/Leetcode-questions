
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark illumination ranges
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int coverage = 0;
        int count = 0;
        int ans = 0;

        // Step 2: Calculate prefix sum
        for (int i = 0; i < n; i++) {

            coverage += diff[i];

            if (coverage == 0) {
                count++;
            } else {
                ans += (count + 2) / 3;
                count = 0;
            }
        }

        // Handle the last dark segment
        ans += (count + 2) / 3;

        return ans;
    }
}
