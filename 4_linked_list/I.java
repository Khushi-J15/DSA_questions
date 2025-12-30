class LL3{  // checking if the linked list is palindrome or not
    // time comp = O(n)
    // space comp = O(1)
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

    public Node reverse(Node temp){ // we have taken argument as second half starting node
        Node curr = temp;
        Node prev = null;
        Node next = null;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
    
        return prev; // this is new head i.e. head of the second half..
    }

    public Node findMiddle(Node head){
        Node hare = head;
        Node turtle = head;

        while(hare.next != null && hare != null){
           hare = hare.next.next;
           turtle = turtle.next;
        }
        return turtle;
    }

    public void printList(){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data +" -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    public void isPalindrome(){
        boolean bool = true;
        if(head == null || head.next == null){ // if ll is empty or has single element
            bool = true; // then it is a palindrome
        }

        Node middle = findMiddle(head);
        Node shs = reverse(middle.next); //second half start element

        Node fhs = head; //first half start of linked list.
        while(shs != null && fhs != null){ // jab tak second half ka start null na ho jaye ... or jaise hi null ke equal ho jaye we'll stop our comparisons
                if(fhs.data != shs.data){
                    System.out.println(fhs.data + " " + shs.data);
                    bool = false;
                    break;
                }
                fhs = fhs.next;
                shs = shs.next;   
        }

        if(bool){
            System.out.println("linked list is a palindrome");
        }
        else{
            System.out.println("linked list is not a palindrome");
        }
    }

    public static void main(String[] args){
        LL3 list = new LL3();
        list.addFirst(1);
        list.addFirst(3);
        list.addFirst(5);
        list.addFirst(2);
        list.addFirst(1);
        list.printList();
        list.isPalindrome();
    }
}

// 1 -> 3 -> 5 -> 2 -> 1 -> null
// 3 2
// linked list is not a palindrome