public class PalindromeLL{ // singly linked list
    
    class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public int size;
    public Node head = null;
    public Node tail = null;

    public void addNode(int data){
        //create a new node
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            tail = newNode;
        }
        else{ // newNode will be added after tail such that tail's next will point to newNode
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public Node reverseList(Node temp){
        Node curr = temp;
        Node prev = null;
        Node next = null;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public void printList(){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data +" -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    public Node findMiddle(Node head){
        Node hare = head;
        Node turtle = head;

        while(hare.next != null && hare.next.next != null){
           hare = hare.next.next;
           turtle = turtle.next;
        }
        return turtle;
    }
    
    public void isPalindrome(){
        Node curr = head;
        boolean flag = true;
        Node middle = findMiddle(head); 
        // reverse the list after middle node
        Node revHead = reverseList(middle.next);

        while(head != null && revHead != null){
            if(head.data != revHead.data){
                flag = false;
                break;
            }
            head = head.next;
            revHead = revHead.next;
        }

        if(flag){
            System.out.println("linked list is a palindrome");
        }
        else{
            System.out.println("linked list is not a palindrome");
        }
    }

    public static void main(String[] args){
        PalindromeLL list = new PalindromeLL();
        list.addNode(1);
        list.addNode(2);
        list.addNode(5);
        list.addNode(2);
        list.addNode(1);

        list.printList();
        list.isPalindrome();
    }

}

// correct code for checking palindrome

// 1 -> 2 -> 5 -> 2 -> 1 -> null
// linked list is a palindrome