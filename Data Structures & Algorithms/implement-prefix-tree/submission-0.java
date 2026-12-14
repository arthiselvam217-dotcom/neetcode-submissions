public class TrieNode{
    TrieNode[] links=new TrieNode[26];
    boolean flag=false;
     void put(char ch, TrieNode node)
        {
               links[ch-'a']=node;
        }
        
        public boolean containsKey(char ch)
        {
            return links[ch-'a']!=null;
        }
        TrieNode get(char ch)
        {
            return links[ch-'a'];
        }
}
class PrefixTree {
    private TrieNode root;

    public PrefixTree() {

        root=new TrieNode();
       
         
    }

    public void insert(String word) {
        TrieNode node=root;
        for(int i=0;i<word.length();i++)
        {
            char ch=word.charAt(i);
          if(!node.containsKey(ch))
          {
            node.put(ch,new TrieNode());
          }
          node=node.get(ch);
        }
        node.flag=true;


    }

    public boolean search(String word) {
        TrieNode node=root;

        for(int i=0;i<word.length();i++)
        {
            char ch=word.charAt(i);
            if(!node.containsKey(ch))
            {
                return false;
            }
            node=node.get(ch);
        }
        return node.flag;

    }

    public boolean startsWith(String prefix) {
        TrieNode node=root;

        for(int i=0;i<prefix.length();i++)
        {
            char ch=prefix.charAt(i);
            if(!node.containsKey(ch))
            {
                return false;
            }
            node=node.get(ch);
        }
        return true;

    }
}
