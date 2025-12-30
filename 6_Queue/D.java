import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayDeque;
// Queue implementation using java collection 
class D{
    public static void main(String[] args){
        // Queue<Integer> q = new LinkedList<>();
        Queue<Integer> q = new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}

// 1
// 2
// 3
// 4
// 5