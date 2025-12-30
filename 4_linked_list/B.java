class LL{  // reversing all recursively
    Node head;

    public class Node{
        String data;
        Node next;

        Node(String data){
            this.data=data;
            this.next=null;
        }
    }

    public void printList(){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data+" -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    public void addFirst(String data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public Node reverseRecursive(Node head){
        if(head==null || head.next==null){
            return head;
        }

        Node newHead = reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
}

class B{
    public static void main(String[] args){
        LL list = new LL();
        list.addFirst("dog");
        list.addFirst("a");
        list.addFirst("is");
        list.addFirst("this");
        list.printList();
        list.head = list.reverseRecursive(list.head);
        list.printList();
    }
}

// this -> is -> a -> dog -> null
// dog -> a -> is -> this -> null