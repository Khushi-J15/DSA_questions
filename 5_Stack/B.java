// stack using java collections
import java.util.Stack;
class B{
    public static void main(String[] args){
        Stack<Float> stack = new Stack<>();

        stack.push(1.7f);
        stack.push(8.8f);
        stack.push(4.5f);
        stack.push(9.3f);

        while(!stack.isEmpty()){
            System.out.println(stack.peek());
            stack.pop();
        }
    }
}

// 9.3
// 4.5
// 8.8
// 1.7