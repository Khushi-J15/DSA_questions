import java.util.*;

// Implement a last-in-first-out (LIFO) stack using only two queues.

class MyStack {
    Queue<Integer> q1; // MAIN queue
    Queue<Integer> q2; // helper queue

    public MyStack() {
        q1 = new ArrayDeque<>();
        q2 = new ArrayDeque<>();
    }
    
    public void push(int x) {
        q2.add(x);
        while(!q1.isEmpty()){
            q2.add(q1.remove());
        }
        
        // swapping queues
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }
    
    public int pop() {
        return q1.remove(); // removing element from front
    }
    
    public int top() {
        return q1.peek();
    }
    
    public boolean isEmpty() {
        return q1.isEmpty();
    }

    public static void main(String[] args){
        MyStack st = new MyStack();

        st.push(4);
        st.push(40);
        st.push(400);
        st.push(40000);

        System.out.println(st.top());
        System.out.println(st.pop());
        System.out.println(st.isEmpty());
        System.out.println(st.top());
    }
}