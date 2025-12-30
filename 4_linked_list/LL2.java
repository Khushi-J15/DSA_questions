class LL2{ //inserting in the middle
    Node head;
    private int size;

    LL2(){
        size = 0;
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

    public void addFirst(String data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void addInMid(int index,String data){
    
        if(index > size || index<0){
            System.out.println("Invalid Index");
            return;
        }

        size++;

        Node newNode = new Node(data); // node to be added
        if(head == null || index ==0 ){
            newNode.next = head;
            head = newNode;
            return;
        }

        Node currNode = head;
        for(int i=0; i<size; i++){
            if(i == index){ //at which index we wish to insert next node is just previous to that index 
                Node nextNode = currNode.next; // we have saved the address of node just after that index
                currNode.next = newNode;
                newNode.next = nextNode;
                break;
            } 
            currNode = currNode.next;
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

    public int getSize(){
        return size;
    }

    public static void main(String[] args){
        LL2 list = new LL2();
        list.addFirst("Dog");
        list.addFirst("is");
        list.addFirst("This");
        list.printList();
        list.addInMid(1,"a"); // pass the index after which we wish to insert.
        list.printList();

    }
}