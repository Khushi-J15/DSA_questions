import java.util.*;

public class H{
    static class HashMap<K,V> {
        private class Node{
            K key;
            V value;

            public Node(K key, V value){
                this.key = key;
                this.value = value;
            }
        }

        private int n; // nodes
        private int N; // buckets
        private LinkedList<Node> buckets[];

        @SuppressWarnings("unchecked")
        public HashMap(){
            this.N = 4;
            this.buckets = new LinkedList[4];
            for(int i=0; i<4; i++){
                this.buckets[i] = new LinkedList<>();
            }
        }

        private int hashFunction(K key){
            int bi = key.hashCode();
            return Math.abs(bi) % N;
        }

        private int searchInLL(K key, int bi){
            LinkedList<Node> ll = buckets[bi];
            for(int i=0; i<ll.size(); i++){
                if(ll.get(i).key == key){
                    return i; // di
                }
            }
            return -1;
        }

        @SuppressWarnings("unchecked")
        private void rehash(){
            LinkedList<Node> oldBucket[] = buckets; // copying previous values
            buckets = new LinkedList[N*2]; // doubling the array

            for(int i=0; i<N*2; i++){
                buckets[i] = new LinkedList<>(); // empty LL
            }

            for(int i=0; i<oldBucket.length; i++){
                LinkedList<Node> ll = oldBucket[i]; // becoz at every index a linked list is there
                for(int j=0; j<ll.size(); j++){
                    Node node = ll.get(j); // iterating through each linked list we'll get a node
                    put(node.key, node.value);
                }
            }
        }

        public void put(K key, V value){
            int bi = hashFunction(key); // bucket index --> corresponding to specific key we get specific bi
            int di = searchInLL(key,bi); // di => data index 
            
            if(di == -1){ // when the key doesn't exist
                buckets[bi].add(new Node(key,value));
                n++;
            }
            else{ // when we are calling put funct. for the key already been added in the ll
                // we'll just update the data corresponding to that key
                Node node = buckets[bi].get(di);
                node.value = value;

            }

            double lambda = (double)n/N;
            if(lambda > 2.0){
                rehash();
            }
        }

        public boolean containsKey(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key,bi);

            if(di == -1){
                return false;
            }
            else{
                return true;
            }
        }

        public V remove(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key,bi);

            if(di == -1){
                return null;
            }
            else{         //linkedlist.remove(index)       
                Node node = buckets[bi].remove(di);
                return node.value;
            }
        }

        public V get(K key){
          int bi = hashFunction(key);
            int di = searchInLL(key,bi);

            if(di == -1){
                return null;
            }
            else{         //linkedlist.get(index)       
                Node node = buckets[bi].get(di);
                return node.value;
            }  
        }

        public ArrayList<K> keySet(){
            ArrayList<K> keys = new ArrayList<>();
            
            for(int i=0; i<buckets.length; i++){
                LinkedList<Node> ll = buckets[i];
                for(int j=0; j<ll.size(); j++){
                    Node node = ll.get(j);
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty(){
            return n == 0;
        }
    }

    public static void main(String[] args){
        HashMap<String,Integer> map = new HashMap<>();
        map.put("India", 190);
        map.put("China" , 200);
        map.put("US", 50);

        ArrayList<String> keys = map.keySet();

        for(int i=0; i<keys.size(); i++){
            System.out.println(keys.get(i) + " " + map.get(keys.get(i)));
        }

        map.remove("India");
        System.out.println(map.get("India"));
    }
}

// o/p: shows that in map the data is stored in unordered manner.

// US 50
// India 190
// China 200
// null