class LL2{  // deleting the nth node from end
    static Node head;

    public class Node{
        String data;
         Node next;

        Node(String data){
            this.data=data;
            this.next=null;
        }
    }

    public void addFirst(String data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void printList(){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data +" -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

     public Node removeN(Node head,int n){
        if(head.next==null){ // when ll have single node.
            return null;
        }

        //size
        int size=0;
        Node curr = head;
        while(curr != null){
            curr = curr.next;
            size++;
        }

        if(n == size){ // the nth node from last that we want to delete is = size of ll
            return head.next;  // in that case head would be deleted and we will return node just after head
        }

    // for deleting nth node we would need index of prev node to nth node.

        int indexPrev = size-n;  // index of prev node 
        Node prev = head;
        int i = 1; //position from where we start
        while(i < indexPrev){
            prev = prev.next;
            i++;
        }
        //i = indexPrev [i.e. we have found the index of prev node to nth node]..
        prev.next = prev.next.next;
        return head;
    }
    
    public static void main(String[] args){
        LL2 list = new LL2();
        list.addFirst("dog");
        list.addFirst("a");
        list.addFirst("is");
        list.addFirst("this");
        list.printList();

        head = list.removeN(head,2); // delete second node from last
        list.printList();
    }
}

// this -> is -> a -> dog -> null
// this -> is -> dog -> null
