class Solution {
    public int findMin(int[] nums) {
        int min = 100000;
       for(int num : nums)min = Math.min(num,min);
       return min;
    }
}