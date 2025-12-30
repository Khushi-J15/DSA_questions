class LL{  // reversing all iteratively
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

    public void reverse(){
        if(head == null || head.next==null){
            return;
        }

        Node prevNode = head;
        Node currNode = head.next;

        while(currNode != null){
            Node nextNode = currNode.next; // saving next node 
            currNode.next = prevNode; // making prevNode <- currNode

            //update
            prevNode = currNode;
            currNode = nextNode;
        } // at the end our first node has single connection poiniting forward to second node so we remove it by
        // when we reach null we come out of loop and our currNOde is null and prevnoded is head
        head.next = null;
        head = prevNode;

    }
}

class A{


    public static void main(String[] args){
        LL list = new LL();
        list.addFirst("dog");
        list.addFirst("a");
        list.addFirst("is");
        list.addFirst("this");
        list.printList();
        list.reverse();
        list.printList();
    }
}

// this -> is -> a -> dog -> null
// dog -> a -> is -> this -> null