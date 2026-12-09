class Solution {
      void swap(int nums[],int a, int b){
       int temp= nums[a];
       nums[a]=nums[b];
       nums[b]=temp;
    }
    public int removeElement(int[] nums, int val) {
       int end = nums.length-1;
       int st =0; 
       int[] ans = {};
    //    if(nums.length==1){
    //     if(val==nums[0]){
    //         nums = ans;
    //         return 0;
    //     } 
    //     else return 1;
    //    }
    int count=0;
    for(int i=0;i<nums.length;i++){
        if(nums[i]!=val)count++;
    }
       while(st<end){
        if(nums[st]==val){
        while(nums[end]==val ){
            if(end==0)return count;
            if(st==end)return count;
            end--;
            if(st==end)return count;
        }
        

            swap(nums,st,end);
        end--;}
        st++;
       } 
       return count;
    }
}