class NumArray {
    int[] arr;
    int[] seg;

//constructor
    public NumArray(int[] nums) {
        seg = new int[4 * nums.length];
        arr = nums;
        build(0,0,nums.length-1);

    }

    int build(int idx, int start, int end) {
        if(start<0 || end>arr.length-1)return 0;
        if (start == end) {
            seg[idx] = arr[start];
            return seg[idx];
        }
        int mid = start + (end - start) / 2;
        int half1 = build((2 * idx) + 1, start, mid);
        int half2 = build((2 * idx) + 2, mid + 1, end);
        return seg[idx] = half1 + half2;
    }

    public void update(int index, int val) {
         updateVal(index,val,0,arr.length-1,0);
    }

    int updateVal(int targetIndex,int val,int start,int end,int idx){
    //    if(index>=nums.length || index<0)return -1;
        if(start==end){
            seg[idx]=val;
            arr[targetIndex]=val;
            return seg[idx];
            }
        int mid = start +(end-start)/2;
        int left = 0;
        int right =0;
        if(mid>=targetIndex)seg[(2 * idx) + 1]= updateVal(targetIndex,val,start,mid,(2*idx)+1);
        else seg[(2 * idx) + 2] = updateVal(targetIndex,val,mid+1,end,(2*idx)+2);
        return seg[idx]=seg[(2 * idx) + 1] + seg[(2 * idx) + 2];
            }

    public int sumRange(int left, int right) {
        return rangeSum(0, arr.length - 1, left, right, 0);
    }

    int rangeSum(int start, int end, int left, int right, int index) {
        // if (start == end)
        //     return seg[index];
        int mid = start + (end-start) / 2;
        //no overlap
        if (end < left || start > right)
            return 0;
        if (start >= left && end <= right) {
            return seg[index];
        }
        //partial overlap
        return (rangeSum(start, mid, left, right, (2 * index) + 1)
                + rangeSum(mid + 1, end, left, right, (2 * index) + 2));
    }

}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */