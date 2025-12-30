class LL{
    Node head;
    private int size;

     LL(){
        size =0;
     } 
       
    public class Node{
        String data;
        Node next;

        Node(String data){ // means whenever node will be formed it would have data and point to next
            this.data = data; // at starting we have nodes and not LL.
            this.next = null; 
            size++; 
        }
    }

        
    public void printList(){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data +" -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    public void addFirst(String data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(String data){
        Node newNode = new Node(data);

        if(head == null){ // corner cases [i.e. when the ll is empty]
            head = newNode;
            return;
        }

        Node currNode = head;
        while(currNode.next != null){ //means we have reached our last node [currNode.next == null]
        currNode = currNode.next; 
        }

        currNode.next = newNode; //adding to last Node
    }

    public void deleteFirst(){
        if(head == null){ // head is null
            System.out.println("the list is empty");
            return;
        }
        size--;
        head = head.next;
    }

    public void deleteLast(){
        if(head == null){ // head is null
            System.out.println("the list is empty");
            return;
        }

        size--;
        if(head.next == null){ // means there is single element[node] in a ll
            head = null; // deleting the one and only element[node]
        }

        Node secondLast = head;
        Node lastNode = head.next;
        while(lastNode.next != null){
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }
        //we have reached lastNode
        secondLast.next = null;
    }

    public int getSize(){
        return size;
    }

    public static void main(String[] args){
        LL list = new LL();
        list.addFirst("a");
        list.addFirst("is");
        list.printList();

        list.addLast("list");
        list.printList();

        list.addFirst("This");
        list.printList();

        list.deleteFirst();
        list.printList();

        list.deleteLast();
        list.printList();

        System.out.println(list.getSize());
        list.addFirst("This");
        System.out.println(list.getSize());

    }
}

// is -> a -> null
// is -> a -> list -> null
// This -> is -> a -> list -> null
// is -> a -> list -> null
// is -> a -> null
// 2
// 3
