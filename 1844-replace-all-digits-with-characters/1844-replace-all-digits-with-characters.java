class Solution {
    public String replaceDigits(String s) {
    
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {

            // Convert digit into integer
            char digit = arr[i];
            int num = digit - '0';

            // Shift the previous character
            char newChar = (char)(arr[i - 1] + num);

            // Store the result
            arr[i] = newChar;
        }   

        return new String(arr);
    }
}