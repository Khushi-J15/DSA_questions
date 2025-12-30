class LL4{ //Detecting cycle in a linked list
    
     class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public Node head = null;
    public Node tail = null;

    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
    }

    public boolean hasCycle(){
        Node hare = head;
        Node turtle = head;

        while(hare != null && hare.next != null){
            hare = hare.next.next;
            turtle = turtle.next;

            if(hare == turtle){
                return true;
            }
        }

        return false;

    }

    public void printList(){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data +" -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }


    public static void main(String[] args){
        LL4 list = new LL4();
        // here we have simple ll without cycle
        list.addFirst(1);
        list.addFirst(3);
        list.addFirst(5);
        list.addFirst(2);
        list.addFirst(1);
        list.printList();
        boolean flag = list.hasCycle();
        if(flag){
            System.out.println("list has cycle");
        }
        else{
            System.out.println("list doesn't have cycle");
        }
    }
}

// 1 -> 3 -> 5 -> 2 -> 1 -> null
// list doesn't have cycle