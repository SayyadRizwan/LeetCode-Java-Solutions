class Solution {
    public String smallestSubsequence(String s) {
        int[] lastIndex = new int[26];
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
             lastIndex[c-'a']=i;
        }

        Stack<Character> st = new Stack<>();
        boolean[] taken = new boolean[26];
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);

            //If it is already present in stack let's remove it.
             if(taken[c-'a'])continue;
            while(!st.isEmpty() && st.peek()>c){
                //Checking if stack peek element occurs again 
                int Peekidx = lastIndex[st.peek()-'a'];
                if(Peekidx<=i)break;
                taken[st.pop()-'a']=false;
            }
           
                st.push(c);
                taken[c-'a']=true;
            
        }
        StringBuilder ans=new StringBuilder();
        for(char c : st){
            ans.append(c);
        }
        return ans.toString();
    }
}