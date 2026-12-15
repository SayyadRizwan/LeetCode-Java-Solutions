class Solution {
    boolean isNum(char c){
        return c>='0' && c<='9';
    }



    public int calculate(String s) {
        int ans=0;
        Stack<Integer> st = new Stack<>();
        Stack<Character> sym = new Stack<>();
      int idx =0;
      st.push(0);
      sym.push('+');
      while(idx<s.length()){
        int num=0;
        if(s.charAt(idx)==' '){
            idx++;
            continue;
        }
        if(isNum(s.charAt(idx))){
            num+=(int)s.charAt(idx)-'0';
            while(idx<s.length()-1 && isNum(s.charAt(idx+1))){
                idx++;
                num*=10;
                num+=(int)s.charAt(idx)-'0';
            }
            if(sym.peek()=='+'){
                st.push(num);
                sym.pop();
            }
            else  if(sym.peek()=='-'){
                st.push(num * -1);
                sym.pop();
            }
            else   if(sym.peek()=='*'){
                int temp = st.pop()*num;
                st.push(temp);
                sym.pop();
            }
             else if (sym.peek()=='/'){
                int temp = st.pop()/num;
                st.push(temp);
                sym.pop();
            }
            
        }
        else{
            sym.push(s.charAt(idx));
        }

        idx++;
      }
      while(!st.isEmpty()){
        ans+=st.pop();
      }
      return ans;
    }
}