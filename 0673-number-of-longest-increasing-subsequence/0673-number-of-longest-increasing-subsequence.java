class Solution {
    int[] dp;
    int[] count;
    int max=0;
    void LIS(int[] nums,int idx){
       if(idx>=nums.length)return;
        int val = nums[idx];
   
        for(int i=0;i<idx;i++){
            int curr = nums[i];
           if(curr<val && 1+dp[i]>dp[idx]){
            dp[idx]=dp[i]+1;
            count[idx]=count[i];
           }
           else if(curr<val && 1+dp[i]==dp[idx]){
            count[idx]+=count[i];
           }
           
        }
        max=Math.max(max,dp[idx]);
        LIS(nums,idx+1);
    }
    public int findNumberOfLIS(int[] nums) {
        dp = new int[nums.length];
        count = new int[nums.length];
        Arrays.fill(dp,1);
        Arrays.fill(count,1);
        LIS(nums,0);
        int sum =0;
        for(int i=0;i<nums.length;i++){
            if(dp[i]==max){
                sum+=count[i];
            }
        }
        return sum;

    }
}