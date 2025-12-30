
     class Stack{ // Stack using LinkedList
        static int size = 0;
        static Node head;

        private static class Node{
            int data;
            Node next;

            Node(int data){
                this.data = data;
                this.next = next;
            }
        }

        public static void push(int data){
            Node newNode = new Node(data);

            if(head == null){ // stack is empty
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
            size++;
        }

        public static boolean isEmpty(){
            return  head == null;
        }

        public static int pop(){
            size--;
            if(head == null){
                return -1;
            }

            Node top = head;
            head = head.next; // we have removed head element
            return top.data;
        }

        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            Node top = head;
            return top.data;
        }

        public static void main(String[] args){
            Stack stack = new Stack();
            stack.push(1);
            stack.push(2);
            stack.push(3);
            stack.push(4);
        
            while(!stack.isEmpty()){
                System.out.println(stack.peek());
                stack.pop();
            }

        }
    }    

// 4
// 3
// 2
// 1