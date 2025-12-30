import java.util.*;

// Storing elements (characters) in heap in lexicographically order .
//  MaxHeap means descending order .
 
class A{
    public static void main(String[] args){
        String s = "cczazcc";
        int repeatLimit = 3;

        PriorityQueue<Character> pq = repeatLimitedString(s, repeatLimit);

        while(!pq.isEmpty()){
            System.out.println(pq.peek());
            pq.poll();
        }
        
    }

    public static PriorityQueue<Character> repeatLimitedString(String s, int repeatLimit){
        Map<Character, Integer> freqMap = new HashMap<>();

        for(char c : s.toCharArray()){
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a,b) -> Character.compare(b,a));

        for(char c : freqMap.keySet()){
            maxHeap.offer(c);
        }

        return maxHeap;
    }
  
}