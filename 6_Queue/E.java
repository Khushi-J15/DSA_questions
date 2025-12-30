import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
// Queue implementation using 2 stacks
class E{
    static class Queue{
        static Stack<Integer> s1 = new Stack<>();   //  MAIN
        static Stack<Integer> s2 = new Stack<>(); // stack in which we'll copy elements of s1

        public static boolean isEmpty(){
            return s1.isEmpty();
        }

        public void add(int data){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }

            s1.push(data);

            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }

        public static int remove(){
            return s1.pop();
        }

        public static int peek(){
            return s1.peek();
        }
    }

    public static void main(String[] args){
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}

// 1
// 2
// 3