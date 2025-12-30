class G{        // Height Calc.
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

    public static int height(Node root){
        if(root == null){
            return 0;
        }

        int leftHeight = height(root.left); // this will calculate left subtree height
        int rightHeight = height(root.right); // this will calculate right subtree height

        // we'll select out of the two left subtree height or right subtree height whichever is greater [ add root node to it ]....
        return Math.max(leftHeight , rightHeight) + 1; // +1 becoz we have to add that root node also in final height
    }
    

    public static void main(String[] args){
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();

        Node root = tree.buildTree(nodes);
        int h = height(root);
        System.out.println("Height of the tree is : " + h);
    }
}

// Height of the tree is : 3

//     1
//   /   \
//  2     3
// / \     \
// 4   5     6