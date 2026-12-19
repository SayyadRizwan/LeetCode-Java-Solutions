class Solution {
    public int compareVersion(String version1, String version2) {
        String[] arr1 = version1.split("\\.");
        String[] arr2 = version2.split("\\.");
      
        for(int i=0;i<Math.max(arr1.length,arr2.length);i++){
            int val1 = (i>=arr1.length || arr1[i].equals(""))?0:Integer.parseInt(arr1[i]);
           int val2 = (i>=arr2.length || arr2[i].equals(""))?0:Integer.parseInt(arr2[i]);
           if(val1!=val2)return (val1<val2)?-1:1;
        }
        return 0;
    }
}