
class Solution {

    public long subArrayRanges(int[] nums) {

        return sumMax(nums) - sumMin(nums);
    }

    private long sumMax(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> st = new Stack<>();

        // Previous strictly greater
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   nums[st.peek()] <= nums[i]) {
                st.pop();
            }

            left[i] = st.isEmpty()
                    ? i + 1
                    : i - st.peek();

            st.push(i);
        }

        st.clear();

        // Next greater or equal
        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                   nums[st.peek()] < nums[i]) {
                st.pop();
            }

            right[i] = st.isEmpty()
                     ? n - i
                     : st.peek() - i;

            st.push(i);
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += (long) nums[i] * left[i] * right[i];
        }

        return sum;
    }

    private long sumMin(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> st = new Stack<>();

        // Previous strictly smaller
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            left[i] = st.isEmpty()
                    ? i + 1
                    : i - st.peek();

            st.push(i);
        }

        st.clear();

        // Next smaller or equal
        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                   nums[st.peek()] > nums[i]) {
                st.pop();
            }

            right[i] = st.isEmpty()
                     ? n - i
                     : st.peek() - i;

            st.push(i);
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += (long) nums[i] * left[i] * right[i];
        }

        return sum;
    }
}
