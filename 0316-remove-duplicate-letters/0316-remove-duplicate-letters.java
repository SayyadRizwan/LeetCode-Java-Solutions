class Solution {
    public String removeDuplicateLetters(String s) {
        Stack<Character> st = new Stack<>();
        int[] arr = new int[26];
        int[] arr2 = new int[26];
        int unique=0;
        for(int i=0;i<s.length();i++){
            int curr = (int)s.charAt(i)-'a';
            arr[curr]++;
            if(arr[curr]==1)unique++;
        }
        for(int i=0;i<s.length();i++){
            int curr = (int)s.charAt(i)-(int)'a';
            arr[curr]--;
            char c = s.charAt(i);
            
            
             //remove till current letter is lexicographically smaller than top
                    while(!st.isEmpty() && (st.peek()>c)){
                        int idx= (int)st.peek()-(int)'a';
                        if(arr2[curr]==1)break;
                        if(arr[idx]==0){
                               
                               break;
                        }
                        arr2[(int)st.pop()-(int)'a']--;
                        
                        
                    }
            //         if(st.isEmpty()){
            //     st.push(c);
            //      arr2[curr]++;
            //     continue;
            // }
                   if(arr2[curr]==0) {
                    st.push(c);
                
                      
                    arr2[(int)s.charAt(i)-(int)'a']++;
                   }
                    
                
            
        }
        StringBuilder sb = new StringBuilder();
for (char c : st) {
    sb.append(c);
}
String result = sb.toString();
return result;
        
    }
}