import java.util.LinkedList;
import java.util.Queue;

class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}

class BinaryTree {
    Node root;

    public BinaryTree() {
        root = null;
    }

    public Node insert(Node root, int data) {
        if(root == null) {
            root = new Node(data);
            return root;
        }
        if(data < root.data) {
            root.left = insert(root.left, data);
        }
        else if(data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }
    
    public boolean search(Node root, int key) {
        if(root == null) return false;
        if(root.data == key) return true;
        return key < root.data ? search(root.left, key) : search(root.right, key);
    }

    public Node findMin(Node root) {
        while(root.left != null) root = root.left;
        return root;
    }

    public Node delete(Node root, int key) {
        if(root == null) return root;

        if(key < root.data) {
            root.left = delete(root.left, key);
        }
        else if(key > root.data) {
            root.right = delete(root.right, key);
        }
        else {
            if(root.left == null) return root.right;
            else if(root.right == null) return root.left;
            root.data = findMin(root.right).data;
            root.right = delete(root.right, root.data);
        }
        return root;
    }
    public int height(Node root) {
        if(root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public int countNodes(Node root) {
        if(root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}

class BinaryTreeTraversal {
    public void inorder(Node root) {
        if(root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }
    public void preorder(Node root) {
        if(root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }
    public void postorder(Node root) {
        if(root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    public void levelOrder(Node root) {
        if(root == null) return ;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()) {
            Node temp = queue.poll();
            System.out.print(temp.data + " ");

            if(temp.left != null) queue.add(temp.left);
            if(temp.right != null) queue.add(temp.right);
        }
    }
}

public class BinaryTreeImplementation {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        BinaryTreeTraversal traversal = new BinaryTreeTraversal();

        // Insert nodes
        tree.root = tree.insert(tree.root, 10);
        tree.insert(tree.root, 20);
        tree.insert(tree.root, 30);
        tree.insert(tree.root, 40);
        tree.insert(tree.root, 50);
        tree.insert(tree.root, 60);

        System.out.println("Inorder Traversal:");
        traversal.inorder(tree.root);
        System.out.println("\nPreorder Traversal:");
        traversal.preorder(tree.root);
        System.out.println("\nPostorder Traversal:");
        traversal.postorder(tree.root);
        System.out.println("\nLevel Order Traversal:");
        traversal.levelOrder(tree.root);

        // Search
        // System.out.println("\nSearching 40: " + tree.search(tree.root, 40));
        // System.out.println("Searching 90: " + tree.search(tree.root, 90));

        // // Height & Count
        // System.out.println("Height of tree: " + tree.height(tree.root));
        // System.out.println("Total nodes: " + tree.countNodes(tree.root));

        // // Delete
        // System.out.println("\nDeleting 20...");
        // tree.root = tree.delete(tree.root, 20);
        // traversal.inorder(tree.root);
    }
}