class Solution {
    void swap(int[] nums1,int[] nums2,int i,int j){
        int temp = nums1[i];
        nums1[i]=nums2[j];
        nums2[j]=temp;

    }
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int ptr1 = m-1;
        int ptr2=n-1;
        int updatePtr = m+n-1;
        while(ptr1>=0 && ptr2>=0){
            if(nums1[ptr1]>nums2[ptr2]){
                swap(nums1,nums1,ptr1--,updatePtr--);
            }
            else  swap(nums2,nums1,ptr2--,updatePtr--);
        }
        while(ptr1>=0)swap(nums1,nums1,ptr1--,updatePtr--);
        while(ptr2>=0)swap(nums1,nums2,ptr2--,updatePtr--);
        

        
      
    }
}