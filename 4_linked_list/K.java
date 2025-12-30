class LL6{  //Detecting cycle in a linked list and removing it....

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
                removeCycle(turtle);
                return true;
            }
        }

        return false;
    }

    public void removeCycle(Node turtle){
        Node temp = head;
    // turtle is moving inside loop
        while(turtle.next != temp.next){ 
            turtle = turtle.next;
            temp = temp.next;
        }
        turtle.next = null; // breaking the loop;
        // means we have reached the node which is to be made to point to null[and this node is prev node of starting node of loop]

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
        LL6 list = new LL6();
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

        boolean flag = list.hasCycle();
        list.printList(); 

        if(flag){
            System.out.println("list had cycle and we removed it");
        }
        else{
            System.out.println("list doesn't have cycle");
        }
    }
}

// 1 -> 2 -> 3 -> 4 -> null
// list had cycle and we removed it