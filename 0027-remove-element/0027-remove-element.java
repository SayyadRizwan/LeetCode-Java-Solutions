class Solution {
    
    void swap(int nums[],int a, int b){
       int temp= nums[a];
       nums[a]=nums[b];
       nums[b]=temp;
    }
    
    public int removeElement(int[] nums, int val) {
      int  j=0;
        for(int i=0;i<nums.length;i++){
         if(nums[i]!=val){
            swap(nums,i,j);
            j++;
        }
        }
    
    return j;
    }
}