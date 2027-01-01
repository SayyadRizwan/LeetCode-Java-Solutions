class Solution {
    class Trie{
        Node node = new Node();
        void insert(String str){
            Node curr = node;
            for(int i=0;i<str.length();i++){
                char c = str.charAt(i);
          
              
               
                    if(curr.arr[c-'a']==null)  curr.arr[c-'a']= new Node();
                     curr = curr.arr[c-'a'];

            }
             curr.eow = true;
        }
        String search(String str){
            Node curr = node;
            for(int i=0;i<str.length();i++){
                char c = str.charAt(i);
              if(curr.arr[c-'a'] == null)
    return str;
                if(i==str.length()-1)return str;
                curr=curr.arr[c-'a'];
                if(curr.eow)return str.substring(0,i+1);
            }
            return str;
        }

        
        
    }
    class Node{
        Node[] arr = new Node[26];
        boolean eow  = false;
    }
    public String replaceWords(List<String> dictionary, String sentence) {
        Trie trie = new Trie();
        for(int i=0;i<dictionary.size();i++){
            trie.insert(dictionary.get(i));
        }
        String[] sent = sentence.split(" ");
        StringBuilder answer = new StringBuilder();
        for(int i =0;i<sent.length;i++){
           answer.append(trie.search(sent[i]));
           if(i!=sent.length-1)answer.append(" ");
        }
        return answer.toString();
        
    }
}