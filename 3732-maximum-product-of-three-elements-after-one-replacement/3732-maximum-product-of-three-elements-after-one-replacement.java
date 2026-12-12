class Solution {
    public long maxProduct (int[] nums){
        long largest = 0 ;
        long secondLargest = 0 ;

        for(int num : nums){

            long val = Math.abs((long) num);

            if (val >= largest) {
                secondLargest = largest;
                largest = val;
            } else if (val > secondLargest) {
                secondLargest = val;
            }

        }

        return largest * secondLargest * 100000L; 
        
    }
}