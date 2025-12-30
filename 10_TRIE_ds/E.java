class E{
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

    public static void insert(String word){ // O(L)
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

    public static boolean search(String key){ //O(L)
        Node curr = root; 
        for(int i=0; i<key.length(); i++){
            int idx = key.charAt(i) - 'a';

            if(curr.children[idx] == null){
                return false; // i.e. the char doesn't exist in children array
            }
            if(i == key.length()-1 && curr.children[idx].eow == false){
                return false;
            }
            curr = curr.children[idx]; // if in children array the node already exists
        }
        return true;
    }

    public static void main(String[] args){
        String str = "ababa";

        for(int i=0; i<str.length(); i++){
            String suffix = str.substring(i);
            System.out.println(suffix);
        }
    }
}

// ababa
// baba
// aba
// ba
// a