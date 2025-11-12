import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BinaryTree {
    Node root;

    BinaryTree() {
        this.root = null;
    }

    public void insert(int data) {
        Node newNode = new Node(data);
        if(root == null) {
            root = newNode;
            return ;
        }

        Node current = root;
        Node parent = null;

        while(true) {
            parent = current;
            if(current.data > data) {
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

    public void preorder(Node root) {
        if(root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    public boolean search(int key) {
        if(root == null) {
            return false;
        }
        if(root.data == key) return true;

        Node current = root;

        while(current != null) {
            if(current.data == key) return true;

            if(current.data > key) {
                current = current.left;
            }
            else {
                current = current.right;
            }
        }
        return false;
    }

    public int findMin() {
        Node current = root;
        if(current == null) return -1;

        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    public void delete(int key) {
        Node parent = null;
        Node current = root;
        boolean isLeftChild = false;

        while(current != null && current.data != key) {
            parent = current;
            if(current.data > key) {
                isLeftChild = true;
                current = current.left;
            }
            else {
                isLeftChild = false;
                current = current.right;
            }
        }
        
        if(current == null) return ;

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
        }
    }

    private Node getSuccessor(Node delNode) {
        Node successorParent = delNode;
        Node successor = delNode;
        Node current = delNode.right;

        while ((current != null)) {
            successorParent = successor;
            successor = current;
            current = current.left;
        }

        if(successor != delNode.right) {
            successorParent.left = successorParent.right;
            successor.right = delNode.right;
        }
        return successor;
    }

    public List<List<Integer>> levelOrderTraversal() {
        Queue<Node> queue = new LinkedList<>();
        List<List<Integer>> wrapList = new LinkedList<List<Integer>>();
        if(root == null) return wrapList;
        queue.offer(root);

        while(!queue.isEmpty()) {
            int levelNum = queue.size();
            List<Integer> sublist = new LinkedList<Integer>();
            for (int i = 0; i < levelNum; i++) {
                if(queue.peek().left != null) queue.offer(queue.peek().left);
                if(queue.peek().right != null) queue.offer(queue.peek().right);
                sublist.add(queue.poll().data);
            }
            wrapList.add(sublist);
        }
        return wrapList;
    }

    public List<Integer> iterativePreorderTraversal() {
        List<Integer> preorder = new ArrayList<>();

        if(root == null) return preorder;

        Stack<Node> st = new Stack<Node>();
        st.push(root);

        while(!st.isEmpty()) {
            root = st.pop();
            preorder.add(root.data);
            if(root.right != null) st.push(root.right);
            if(root.left != null) st.push(root.left);
        }
        return preorder;
    }

    public List<Integer> iterativeInorderTraversal() {
        List<Integer> inorder = new ArrayList<Integer>();
        Stack<Node> st = new Stack<>();

        if(root == null) return inorder;

        Node node = root;

        while(true) {
            if(node != null) {
                st.push(node);
                node = node.left;
            }
            else {
                if(st.isEmpty()) {
                    break ;
                }
                node = st.pop();
                inorder.add(node.data);
                node = node.right;
            }
        }
        return inorder;
    }

    public List<Integer> iterativePostorderTraversal() {
        List<Integer> postorder = new ArrayList<>();
        Stack<Node> st1 = new Stack<Node>();
        Stack<Node> st2 = new Stack<Node>();

        if(root == null) return postorder;

        st1.push(root);

        while(!st1.isEmpty()) {
            root = st1.pop();
            st2.add(root);
            if(root.left != null) st1.push(root.left);
            if(root.right != null) st1.push(root.right);
        }
        while(!st2.isEmpty()) {
            postorder.add(st2.pop().data);
        }

        return postorder;
    }
}

public class BTPractice {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        bt.insert(10);
        bt.insert(5);
        bt.insert(12);
        bt.insert(4);
        bt.insert(6);
        bt.insert(11);
        bt.insert(13);
        bt.preorder(bt.root);
        System.out.println();
        System.out.println(bt.search(7));
        System.out.println(bt.findMin());
        // List<List<Integer>> ans = bt.levelOrderTraversal();
        // System.out.println(ans);

        List<Integer> ans = bt.iterativeInorderTraversal();
        System.out.println(ans);
    }
}