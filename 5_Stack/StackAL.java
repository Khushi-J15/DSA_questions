import java.util.ArrayList;

public class StackAL{
    static class Stack{
        ArrayList<Integer> list = new ArrayList<>();

        public void push(int data){
            list.add(data);
        }

        public boolean isEmpty(){
            return list.size() == 0;
        }

        public int pop(){
            if(isEmpty()){
                return -1;
            } // size keeps changing in arraylist 
            int top = list.remove(list.size()-1);
            return top;
        }

        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return list.get(list.size()-1);
        }

        public static void main(String[] args){
            Stack stack = new Stack();
            stack.push(2);
            stack.push(5);
            stack.push(7);
            stack.push(8);

            while(!stack.isEmpty()){
                System.out.println(stack.peek());
                stack.pop();
            }
        }
    }
}

// 8
// 7
// 5
// 2
