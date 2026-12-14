class Solution {
    public int hIndex(int[] nums) {
        int rem=nums.length;
  
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
          
   
        }
        int max =0;
        for(int i=0;i<1000;i++){
            if(rem==0)break;
            if(i<=rem)max=i;
            rem-=hm.getOrDefault(i,0);

        }
        return max;
        
    }
}