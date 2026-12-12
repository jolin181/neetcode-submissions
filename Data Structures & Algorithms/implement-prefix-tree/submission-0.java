class PrefixTree {
    Trie trie;
    public PrefixTree() {
        trie=new Trie();
    }

    public void insert(String word) {
        trie.insertt(word);
    }

    public boolean search(String word) {
        Node cur=trie.node;
        for(char ch:word.toCharArray()){
            if(!cur.contains(ch-'a')){
                return false;
            }
            cur=cur.get(ch-'a');
        }
        return cur.end;
    }

    public boolean startsWith(String prefix) {
        Node cur=trie.node;
        for(char ch:prefix.toCharArray()){
            if(!cur.contains(ch-'a')){
                return false;
            }
            cur=cur.get(ch-'a');
        }
        return true;
    }
}

class Trie{
    Node node;

    public Trie(){
        node=new Node();
    }
    public void insertt(String s){
        Node cur=node;
        for(char ch:s.toCharArray()){
            int ind=ch-'a';
            if(!cur.contains(ind)){
                cur.put(ind);
            }
            cur=cur.get(ind);
        }
        cur.setEnd();
    }
    public boolean isEnd(){
        return node.end;
    }
    public boolean contains(int ind){
        return node.contains(ind);
    }
    public Node get(int ind){
        return node.get(ind);
    }
}
class Node{
    Node []child;
    boolean end;

    public Node(){
        child=new Node[26];
        end=false;
    }

    public void setEnd(){
        end=true;
    }

    public boolean contains(int ind){
        return child[ind]!=null;
    }
    
    public void put(int ind){
        child[ind]=new Node();

    }
    public Node get(int ind){
        return child[ind];
    }


}