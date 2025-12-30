class A{
    static class Node {
        Node[] children; // each node has array of children [children type => Node]
        boolean eow;

        public Node(){
            children = new Node[26];
            for(int i=0; i<26; i++){
                children[i] = null; 
            }
            eow = false;
        }

    }

    static Node root = new Node();

    public static void insert(String word){
        Node curr = root; 
        for(int i=0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';

            if(curr.children[idx] == null){
                curr.children[idx] = new Node(); // add new node
            }
            if(i == word.length()-1){
                curr.children[idx].eow = true;
            }
            curr = curr.children[idx]; // if in children array the node already exists
        }
    }

    public static void main(String[] args){
        String[] words = {"the", "a", "there" , "their", "any" , "khush"};
        for(int i=0; i<words.length; i++){
        insert(words[i]);
        }
        for(int i=0; i<words.length; i++){
        System.out.println(words[i]);
        }
    }
}

// the
// a
// there
// their
// any
// khush