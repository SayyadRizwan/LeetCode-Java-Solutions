class Solution {
    public boolean isSubsequence(String s, String t) {
        int st1=0;
        int st2=0;
     //   if(s.equals(""))return true;
        while(st2<t.length() && st1<s.length()){
           if(st1==t.length())return true;
           if(s.charAt(st1)==t.charAt(st2)){
            st1++;

           } 
           st2++;
        }
        return st1==s.length();
    }
}