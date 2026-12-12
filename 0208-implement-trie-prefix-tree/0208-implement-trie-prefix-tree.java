class Trie {
     Node node = new Node();
    public Trie() {
       
    }
    
    public void insert(String word) {
        Node curr = node;
        for(int i=0;i<word.length();i++){
            char c = word.charAt(i);
            if(curr.children[c-'a']==null)curr.children[c-'a']=new Node();
            curr = curr.children[c-'a'];

        }
        curr.isEnd= true;
    }
    
    public boolean search(String word) {
         Node curr = node;
        for(int i=0;i<word.length();i++){
            char c = word.charAt(i);
            if(curr.children[c-'a']==null)return false;
            curr=curr.children[c-'a'];
        }
        return curr.isEnd;
    }
    
    public boolean startsWith(String word) {
          Node curr = node;
        for(int i=0;i<word.length();i++){
            char c = word.charAt(i);
            if(curr.children[c-'a']==null)return false;
            curr=curr.children[c-'a'];
        }
        return true;
    }
}


 class Node{
Node[] children = new Node[26];
boolean isEnd;
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */