import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}

class BinaryTree {
    Node root;

    public BinaryTree() {
        root = null;
    }

    public void insert(int data) {
        Node newNode = new Node(data);
        if(root == null) {
            root = newNode;
            return ;
        }
        Node current = root, parent = null;

        while(true) {
            parent = current;
            if(data < current.data) {
                current = current.left;
                if(current == null) {
                    parent.left = newNode;
                    return ;
                }
            }
            else {
                current = current.right;
                if(current == null) {
                    parent.right = newNode;
                    return ;
                }
            }
        }
    }

    public boolean search(int key) {
        Node current = root;
        while(current != null) {
            if(current.data == key) return true;
            current = key < current.data ? current.left : current.right;
        }
        return false;
    }

    public Node findMin() {
        Node current = root;
        if(current == null) return null;
        while(current.left != null) {
            current = current.left;
        }
        return current;
    }

    public void delete(int key) {
        Node parent = null;
        Node current = root;
        boolean isLeftChild = false;

        while(current != null && current.data != key) {
            parent = current;
            if(key < current.data) {
                isLeftChild = true;
                current = current.left;
            }
            else {
                isLeftChild = false;
                current = current.right;
            }
        }
        
        if(current == null) return ;    // Not Found

        if(current.left == null && current.right == null) {
            if(current == root) root = null;
            else if(isLeftChild) parent.left = null;
            else parent.right = null;
        }

        else if(current.left == null) {
            if(current == root) root = current.right;
            else if(isLeftChild) parent.left = current.right;
            else parent.right = current.right; 
        }

        else if(current.right == null) {
            if(current == root) root = current.left;
            else if(isLeftChild) parent.left = current.left;
            else parent.right = current.left;
        }

        else {
            Node successor = getSuccessor(current);
            if(current == root) root = successor;
            else if(isLeftChild) parent.left = successor;
            else parent.right = successor;
            successor.left = current.left;
        }
    }

    private Node getSuccessor(Node delNode) {
        Node successorParent = delNode;
        Node successor = delNode;
        Node current = delNode.right;

        while(current != null) {
            successorParent = successor;
            successor = current;
            current = current.left;
        }

        if(successor != delNode.right) {
            successorParent.left = successor.right;
            successor.right = delNode.right;
        }
        return successor;
    }

    public int height() {
        if(root == null) return 0;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        int height = 0;

        while(!queue.isEmpty()) {
            int size = queue.size();
            if(size-- > 0) {
                Node node = queue.poll();
                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);
            }
            height++;
        }
        return height;
    }

    public int countNodes() {
        if(root == null) return 0;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        int count = 0;

        while(!queue.isEmpty()) {
            Node node = queue.poll();
            count++;
            if(node.left != null) queue.add(node.left);
            if(node.right != null) queue.add(node.right);
        }
        return count;
    }
}

class BinaryTreeTraversal {
    public void inorder(Node root) {
        Stack<Node> stack = new Stack<>();
        Node current = root;

        while(current != null || !stack.isEmpty()) {
            while(current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            System.out.print(current.data + " ");
            current = current.right;
        }
    }

    public void preorder(Node root) {
        if (root == null) return;
        Stack<Node> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            System.out.print(node.data + " ");
            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
        }
    }

    public void postorder(Node root) {
        if (root == null) return;
        Stack<Node> stack1 = new Stack<>();
        Stack<Node> stack2 = new Stack<>();
        stack1.push(root);
        while (!stack1.isEmpty()) {
            Node node = stack1.pop();
            stack2.push(node);
            if (node.left != null) stack1.push(node.left);
            if (node.right != null) stack1.push(node.right);
        }
        while (!stack2.isEmpty()) {
            System.out.print(stack2.pop().data + " ");
        }
    }

    public void levelOrder(Node root) {
        if (root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            System.out.print(node.data + " ");
            if (node.left != null) queue.add(node.left);
            if (node.right != null) queue.add(node.right);
        }
    }
}

public class BinaryTreeImplementationWithoutRecursion {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        BinaryTreeTraversal traversal = new BinaryTreeTraversal();

        tree.insert(10);
        tree.insert(50);
        tree.insert(30);
        tree.insert(40);
        tree.insert(60);
        tree.insert(70);
        tree.insert(80);

        System.out.println("\nInorder Traversal:");
        traversal.inorder(tree.root);
        System.out.println("\nPreorder Traversal:");
        traversal.preorder(tree.root);
        System.out.println("\nPostorder Traversal:");
        traversal.postorder(tree.root);
        System.out.println("\nLevel Order Traversal:");
        traversal.levelOrder(tree.root);
    }
}