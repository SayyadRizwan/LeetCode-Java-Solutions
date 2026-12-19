class Solution {
    public int compareVersion(String version1, String version2) {
        int ptr1 =0;
        int ptr2 =0;
        int num1=0;
        int num2 =0;
        boolean flag1=false;
        boolean flag2=false;
        while(ptr1<version1.length() || ptr2<version2.length()){
            char c1 = (ptr1>=version1.length())?'.' :version1.charAt(ptr1);
            char c2 = (ptr2>=version2.length())?'.' :version2.charAt(ptr2);
           
            if(c1=='.')flag1=true;
            if(c2=='.')flag2 =true;
            if(!flag1){
                num1*=10;
                num1+=c1-'0';
                ptr1++;}
            if(!flag2){
                num2*=10;
                num2+=c2-'0';
                ptr2++;}
            if(flag1 && flag2){
                if(num1>num2)return 1;
                else if(num1<num2)return -1;
                num1=0;
                num2=0;
                flag1=false;
                flag2 = false;
                 ptr1++;
            ptr2++;
                
            }
            
            

        }
        if (num1 > num2) return 1;
        if (num1 < num2) return -1;
        return 0;
       // return 0;
        
    }
}