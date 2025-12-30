class LL5{  //Detecting cycle in a linked list

    static class Node{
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
        LL5 list = new LL5();
        // assign values to each linked list node
        list.head = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);

        // connect each node of linked list to next node
        list.head.next = second;
        second.next = third;
        third.next = fourth;

        // make loop in LinkedList
        fourth.next = second;

        // list.printList(); infinite loop

        boolean flag = list.hasCycle();
        if(flag){
            System.out.println("list has cycle");
        }
        else{
            System.out.println("list doesn't have cycle");
        }
    }
}

// list has cycle