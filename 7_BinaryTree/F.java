class F{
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

    public static int countOfNodes(Node root){
        if(root == null){
            return 0;
        }

        int leftSubtree = countOfNodes(root.left); // this will calculate left subtree nodes count
        int rightSubtree = countOfNodes(root.right); // this will calculate right subtree nodes count

        return leftSubtree + rightSubtree + 1; // +1 becoz we have to count that node also whose left and right subtree we are counting
    }
    

    public static void main(String[] args){
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();

        Node root = tree.buildTree(nodes);
        int count = countOfNodes(root);
        System.out.println("The total number of nodes in Tree are : " + count);
    }
}

// The total number of nodes in Tree are : 6

//     1
//   /   \
//  2     3
// / \     \
// 4   5     6