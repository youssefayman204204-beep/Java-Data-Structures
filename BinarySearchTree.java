class Node{// Node class to represent each node in the binary search tree
    int data;
    Node left;
    Node right;

    public Node(int data){ // Constructor to initialize the node with data and set left and right children to null
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public void displayNode(){
        System.out.print(data + " ");
    }
}

public class BinarySearchTree {
    Node root;

    public BinarySearchTree(){
        this.root = null;
    }
// Method to insert a new node with the given data into the binary search tree
    public void insert(int data){
        Node newNode = new Node(data);
        if(root == null){
            root = newNode;
            return;
        }
        Node current = root;
        Node parent = null;
        while(true){
            parent = current;
            if(data < current.data){
                current = current.left;
                if(current == null){
                    parent.left = newNode;
                    return;
                }
            } else {
                current = current.right;
                if(current == null){
                    parent.right = newNode;
                    return;
                }
            }
        }
    }
// Method to find a node with the given key in the binary search tree
    public void Find(int Key){
        Node current = root;
        while(current != null){
            if(current.data == Key){
                System.out.println("Found: " + Key);
                return;
            } else if(Key < current.data){
                current = current.left;
            } else {
                current = current.right;
            }
        }
        System.out.println("Not Found: " + Key);
    }
// Method to delete a node with the given key from the binary search tree
    public boolean delete(int key){
        Node current = root;
        Node parent = null;
        boolean isLeftChild = false;

        while(current != null && current.data != key){
            parent = current;
            if(key < current.data){
                isLeftChild = true;
                current = current.left;
            } else {
                isLeftChild = false;
                current = current.right;
            }
        }

        if(current == null){
            return false; // Key not found
        }

        // Case 1: No children
        if(current.left == null && current.right == null){
            if(current == root){
                root = null;
            } else if(isLeftChild){
                parent.left = null;
            } else {
                parent.right = null;
            }
        }
        // Case 2: One child (right)
        else if(current.left == null){
            if(current == root){
                root = current.right;
            } else if(isLeftChild){
                parent.left = current.right;
            } else {
                parent.right = current.right;
            }
        }
        // Case 3: One child (left)
        else if(current.right == null){
            if(current == root){
                root = current.left;
            } else if(isLeftChild){
                parent.left = current.left;
            } else {
                parent.right = current.left;
            }
        }
        // Case 4: Two children
        else {
            Node successorParent = current;
            Node successor = current.right;

            while(successor.left != null){
                successorParent = successor;
                successor = successor.left;
            }

            if(successorParent != current){
                successorParent.left = successor.right;
                successor.right = current.right;
            }
            successor.left = current.left;

            if(current == root){
                root = successor;
            } else if(isLeftChild){
                parent.left = successor;
            } else {
                parent.right = successor;
            }
        }
        return true; // Key deleted
    }

}
