class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> elem = new Stack<>();
        Stack<Integer> idx = new Stack<>();
        int[] ans = new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            int curr =temperatures[i];
            if(elem.isEmpty()){
                elem.push(temperatures[i]);
                idx.push(i);
                continue;
            }
            while(!elem.isEmpty() && curr>elem.peek()){
                
                    elem.pop();
                    ans[idx.peek()] = i - idx.pop();
                
                
            }
            {
                    elem.push(temperatures[i]);
                    idx.push(i);
                }
        }
        return ans;
    }
}