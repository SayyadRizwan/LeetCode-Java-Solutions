class NumArray {
    int[] nums;
    int[] sum;
    public NumArray(int[] arr) {
        this.nums = arr;
        int idx=0;
        sum= new int[nums.length+1];
        for(int i=0;i<nums.length;i++ )sum[idx+1]=sum[idx]+nums[idx++];
    }
    
    public int sumRange(int left, int right) {
      
        return sum[right+1]-sum[left];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */