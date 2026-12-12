class WordDictionary {
    Node Node = new Node();
    public WordDictionary() {
        
    }
    
    public void addWord(String word) {
        Node curr = Node;
        for(int i=0;i<word.length();i++){
            int idx = word.charAt(i)-'a';
            if(curr.children[idx]==null)curr.children[idx]=new Node();
           curr= curr.children[idx];
        }
        curr.isEnd=true;
    }
  
    public boolean search(String word) {
      return checkFor(word,0,Node);
    }

   boolean checkFor(String word,int idx,Node curr){
        if(idx==word.length()){
            return curr.isEnd;
        }
        if(word.charAt(idx)=='.'){
            boolean flag ;
            for(int i=0;i<26;i++){
                if(curr.children[i]==null)continue;
                if( checkFor(word,idx+1,curr.children[i])) return true;
            }
            return false;

        }
        if(word.charAt(idx)=='.')return false;
        int val = word.charAt(idx)-'a';
        if(curr.children[val]==null)return false;
        return checkFor(word,idx+1,curr.children[val]);


    }
















}
class Node{
    Node[] children = new Node[26];
    boolean isEnd;
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */