import java.util.*;

class B{
    public static void main(String[] args){
        String s = "cczazcc";  // zzcccac
        int repeatLimit = 3;

        String res = repeatLimitedString(s, repeatLimit);

        System.out.println(res);
        
    }

    public static String repeatLimitedString(String s, int repeatLimit){
        Map<Character, Integer> freqMap = new HashMap<>();

        for(char c : s.toCharArray()){
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a,b) -> Character.compare(b,a));

        for(char c : freqMap.keySet()){
            maxHeap.offer(c);
        }

        StringBuilder res = new StringBuilder();

        while(!maxHeap.isEmpty()){
          char ch1 = maxHeap.poll();
          int count1 = freqMap.get(ch1);
          int times = Math.min(repeatLimit, count1);

          freqMap.put(ch1, count1 - times);

          for(int i=0; i<times; i++){
            res.append(ch1);
          }

          if(!maxHeap.isEmpty() && freqMap.get(ch1) > 0){
              char nextChar = maxHeap.poll();
              res.append(nextChar);
              freqMap.put(nextChar, freqMap.get(nextChar) - 1);

              if(freqMap.get(nextChar) > 0){
                  maxHeap.offer(nextChar);
              }

              maxHeap.offer(ch1);
          }
        }
      return res.toString();
    }
}