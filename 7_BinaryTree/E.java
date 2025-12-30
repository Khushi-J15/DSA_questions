import java.util.Queue;
import java.util.LinkedList;

class E{ // Level order traversal is BFS based 
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = left;
            this.right = right;
        }
    }

    static class BinaryTree{

        static int index = -1;
        public static Node buildTree(int nodes[]){
            index++;
            if(nodes[index] == -1){
                return null; // leaf node
            }

            Node newNode = new Node(nodes[index]);
            // System.out.println(newNode.data);

            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }
    }

    public static void levelorder(Node root){
      if(root == null) return;
      
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){ // jab tak queue empty na ho jaye tab tk
            Node curr = q.remove();
            if(curr == null){

                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null); // we are adding null for next line....
                }
                System.out.println();
            }
            else{
                System.out.print(curr.data + " ");
                if(curr.left != null){
                    q.add(curr.left);
                }
                if(curr.right != null){
                    q.add(curr.right);
                }
            }
        }
    }

    public static void main(String[] args){
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();

        Node root = tree.buildTree(nodes);
        levelorder(root);
    }
}

// 1 
// 2 3 
// 4 5 6 

//     1
//   /   \
//  2     3
// / \     \
// 4   5     6
