class H{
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

    public static int sumOfNodes(Node root){
        if(root == null){
            return 0;
        }

        int leftsum = sumOfNodes(root.left); 
        int rightsum = sumOfNodes(root.right);

        return leftsum + rightsum + root.data; //we'll add root's data
    }
    

    public static void main(String[] args){
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();

        Node root = tree.buildTree(nodes);
        int sum = sumOfNodes(root);
        System.out.println("Sum of nodes of the tree is : " + sum);
    }
}

// Sum of nodes of the tree is : 21

//     1
//   /   \
//  2     3
// / \     \
// 4   5     6