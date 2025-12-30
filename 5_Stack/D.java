import java.util.Stack;
// reversing the stack using recursion....
class D{

    public static void pushAtBottom(Stack<Integer> s,int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }

        int temp = s.pop();
        pushAtBottom(s,data); //jo element sabse last me pop hua vo sabse pehle push hoga..
        s.push(temp);
    }

    public static void reverse(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }

        int top = s.pop(); // recursively pop all elements
        reverse(s);
        pushAtBottom(s,top); // jo element sabse last me pop hoga wo sabse pehle add hoga
    }       // fir uske bad usse pehle pop hua element add hoga lekin at the bottom through function
        // in this way we'll get reverse stack using recursion..

    public static void main(String[] args){
        Stack<Integer> stack = new Stack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);
    //  3 2 1
        reverse(stack);

        System.out.println("Stack after reverse ");
        while(!stack.isEmpty()){
            System.out.print(stack.pop() + " ");
        }
    }
}

// Stack after reverse 
// 1 2 3 