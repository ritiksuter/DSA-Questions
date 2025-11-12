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

class BST {
    Node root;
    static int result = -1;
    static int count = 0;

    BST() {
        this.root = null;
    }

    public void insert(int data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        }
        else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    public void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public Node searchBST(Node root, int data) {
        while(root != null && root.data != data) {
            root = data < root.data ? root.left : root.right;
        }
        return root;
    }

    public int findCeil(Node root, int key) {
        int ceil = -1;
        while(root != null) {
            if(root.data == key) {
                ceil = root.data;
                return ceil;
            }
            if(key > root.data) {
                root = root.right;
            }
            else {
                ceil = root.data;
                root = root.left;
            }
        }
        return ceil;
    }

    public int findFloor(Node root, int key) {
        int floor = -1;

        while(root != null) {
            if(root.data == key) {
                floor = root.data;
                return floor;
            }
            if(key > root.data) {
                floor = root.data;
                root = root.right;
            }
            else {
                root = root.left;
            }
        }
        return floor;
    }

    public Node insertInBST(Node root, int val) {
        if(root == null) return new Node(val);
        Node cur = root;
        while(true) {
            if(cur.data <= val) {
                if(cur.right != null) {
                    cur = cur.right;
                }
                else {
                    cur.right = new Node(val);
                    break ;
                }
            }
            else {
                if(cur.left != null) {
                    cur = cur.left;
                }
                else {
                    cur.left = new Node(val);
                    break ;
                }
            }
        }
        return root;
    }

    public Node deleteNode(int key) {
        if(root == null) return null;

        if(root.data == key) {
            return helper(root);
        }
        Node dummy = root;
        while(root != null) {
            if(root.data > key) {
                if(root.left != null && root.left.data == key) {
                    root.left = helper(root.left);
                    break ;
                }
                else {
                    root = root.left;
                }
            }
            else {
                if(root.right != null && root.right.data == key) {
                    root.right = helper(root.right);
                    break ;
                }
                else {
                    root = root.right;
                }
            }
        }
        return dummy;
    }

    public Node helper(Node root) {
        if(root.left == null) {
            return root.right;
        }
        else if(root.right == null) {
            return root.left;
        }
        else {
            Node rightChild = root.right;
            Node lastRight = findLastChild(root.left);
            lastRight.right = rightChild;
            return root.left;
        }
    }

    private Node findLastChild(Node root) {
        if(root.right == null) return root;
        return findLastChild(root.right);
    }

    public void inorder(Node root, int k) {
        if(root == null) return ;
        inorder(root.left, k);
        count++;
        if(count == k) {
            result = root.data;
            return ;
        }
        inorder(root.right, k);
    }

    public int kthSmallest(Node root, int k) {
        inorder(root, k);
        return result;
    } 

    public boolean isValidBST(Node root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    
    public boolean isValidBST(Node root, long minVal, long maxVal) {
        if(root == null) return true;
        if(root.data >= maxVal || root.data <= minVal) {
            return false;
        }
        return isValidBST(root.left, minVal, root.data) && isValidBST(root.right, root.data, maxVal);
    }

    public Node lca(Node root, Node p, Node q) {
        if(root == null) return null;
        int curr = root.data;
        if(curr < p.data && curr < q.data) {
            return lca(root.right, p, q);
        }
        if(curr > p.data && curr > q.data) {
            return lca(root.left, p, q);
        }
        return root;
    }

    public Node inorderSuccessor(Node root, Node p) {
        Node successor = null;
        while(root != null) {
            if(p.data >= root.data) {
                root = root.right;
            }
            else {
                successor = root;
                root = root.left;
            }
        }
        return successor;
    }

    public Node bstFromPreorder(int[] A) {
        return bstFromPreorder(A, Integer.MAX_VALUE, new int[]{0});
    }
    
    public Node bstFromPreorder(int[] A, int bound, int[] i) {
        if(i[0] == A.length || A[i[0]] > bound) return null;
        Node root = new Node(A[i[0]++]);
        System.out.println(i[0]);
        root.left = bstFromPreorder(A, root.data, i);
        root.right = bstFromPreorder(A, bound, i);

        return root;
    }

}

class BSTIterator {
    private Stack<Node> stack = new Stack<Node>();

    public BSTIterator(Node root) {
        pushAll(root);
    }
    public boolean hasNext() {
        return !stack.isEmpty();
    }
    public int next() {
        Node tempNode = stack.pop();
        pushAll(tempNode.right);
        return tempNode.data;
    }
    public void pushAll(Node node) {
        for(; node != null; stack.push(node), node=node.left);
    }
}

class Solution {
    private Node first;
    private Node prev;
    private Node middle;
    private Node last;

    private void inorder(Node root) {
        if(root == null) return ;
        inorder(root.left);
        if(prev != null && (root.data < prev.data)) {
            if(first == null) {
                first = prev;
                middle = root;
            }
            else {
                last = root;
            }
        }
        prev = root;
        inorder(root.right);
    }

    public void recoverTree(Node root) {
        first = middle = last = null;
        prev = new Node(Integer.MIN_VALUE);
        inorder(root);
        if(first != null && last != null) {
            int t = first.data;
            first.data = last.data;
            last.data = t;
        }
        else if(first != null && middle != null) {
            int t = first.data;
            first.data = middle.data;
            middle.data = t;
        }
    }
}

class NodeValue {
    public int maxNode, minNode, maxSize;
    NodeValue(int minNode, int maxNode, int maxSize) {
        this.maxNode = maxNode;
        this.minNode = minNode;
        this.maxSize = maxSize;
    }
}

class Solution2 {
    private NodeValue largestBSTSubtreeHelper(Node root) {
        if(root == null) {
            return new NodeValue(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }

        NodeValue left = largestBSTSubtreeHelper(root.left);
        NodeValue right = largestBSTSubtreeHelper(root.right);

        if(left.maxNode < root.data && root.data < right.minNode) {
            return new NodeValue(Math.min(root.data, left.minNode), Math.max(root.data, right.maxNode), left.maxSize + right.maxSize + 1);
        }

        return new NodeValue(Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left.maxSize, right.maxSize));
    }

    public int largestBSTSubtree(Node root) {
        return largestBSTSubtreeHelper(root).maxSize;
    }
}

public class BinarySearchTree {
    public static void main(String[] args) {
        // BST bt = new BST();
        // bt.insert(8);
        // bt.insert(3);
        // bt.insert(10);
        // bt.insert(1);
        // bt.insert(6);
        // bt.insert(14);
        // bt.insert(4);
        // bt.insert(7);
        // bt.insert(13);
        // bt.inorder(bt.root);
        // System.out.println("\n");
        // System.out.println(bt.kthSmallest(bt.root, 3));

        // int arr[] = {8,5,1,7,10,12};
        // BST b = new BST();
        // System.out.println(b.bstFromPreorder(arr));
    
        BST b = new BST();
        BSTIterator bst = new BSTIterator(b.root);
    }
}
