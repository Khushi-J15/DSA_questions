class J{ // this approach of finding diameter is O(n) 
// since we are side by side calculating height also..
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

    static class TreeInfo {
        int ht;
        int dia;

        TreeInfo(int ht, int dia){
            this.ht = ht;
            this.dia = dia;
        }
    
    } 

    public static TreeInfo diameter2(Node root){
        if(root == null){
            return new TreeInfo(0,0);
        }

        TreeInfo leftTI = diameter2(root.left);
        TreeInfo rightTI = diameter2(root.right);
        
        int myHeight = Math.max(leftTI.ht , rightTI.ht) + 1;

        int diam1 = leftTI.dia;
        int diam2 = rightTI.dia;
        int diam3 = leftTI.ht + rightTI.ht + 1;

        int myDiam = Math.max(Math.max(diam1 , diam2) , diam3);
        return new TreeInfo(myHeight,myDiam);
    }

    public static void main(String[] args){
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();

        Node root = tree.buildTree(nodes);
        int d = diameter2(root).dia; // diameter means no of nodes that lie in the longest distance between two nodes..
        System.out.println("the diameter of tree is : " + d);
    }
}

// the diameter of tree is : 5

//     1
//   /   \
//  2     3
// / \     \
// 4   5     6