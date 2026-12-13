class Solution {
    public String replaceDigits(String s) {
    
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {

            // digit -> integer
            char digit = arr[i];
            int num = digit - '0';

            // Shift
            char newChar = (char)(arr[i - 1] + num);

            // Store 
            arr[i] = newChar;
        }   

        return new String(arr);
    }
}