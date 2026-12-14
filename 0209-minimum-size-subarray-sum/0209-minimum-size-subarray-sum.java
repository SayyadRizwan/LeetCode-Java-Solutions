class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int max = Integer.MAX_VALUE;
        int min = max;
        int left =0;
        int right =0;
        int sum=0;
        while(right<nums.length){
            sum+=nums[right];
             while (sum >= target) {

                min = Math.min(min, right - left + 1);

                sum -= nums[left];
                left++;
            }
            
            right++;
        }
        while(left<nums.length && sum>=target){
            sum-=nums[left];
            min = Math.min(min,right-left+1);
            
            left++;

        }

        return (min==max)?0 : min;

    }
}