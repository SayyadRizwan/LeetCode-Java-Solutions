class Solution {
    int max =1000000;
    int minFind(int[] nums, int start,int end){
        if(start<0 || end>=nums.length)return max;
        int mid = start + (end-start)/2;
        if(start==end)return nums[start];
        int half1 = max;
        int half2 = max;
        if(nums[start]<nums[mid]){
            half1 = nums[start];
        }
        else{
            half1 = minFind(nums,start,mid);
        }
         if(nums[end]>nums[mid]){
            half2 = nums[end];
        }
        else{
            half2 = minFind(nums,mid+1,end);
        }
        return Math.min(half1,half2);

    }

    public int findMin(int[] nums) {
        int start =0;
        int end = nums.length-1;
        int min = 100000;
        return minFind(nums,0,nums.length-1);
    }
}