import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import java.util.TreeMap;

class Node {
    Integer data;
    Node left;
    Node right;

    public Node(Integer data) {
        this.data = data;
        this.left = this.right = null;
    }
}

class Tuple {
    Node node;
    int row, col;
    Tuple(Node _node, int _row, int _col) {
        node = _node;
        row = _row;
        col = _col;
    }
}

class Pair {
    Node node;
    int line;

    Pair(Node node, int line) {
        this.node = node;
        this.line = line;
    }
}

class BinaryTree {
    Node root;

    BinaryTree() {
        this.root = null;
    }

    public void insertBT(Integer data) {
        Node newNode = new Node(data);

        if (root == null) {
            root = newNode;
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node temp = queue.poll();

            // Check left child
            if (temp.left == null) {
                temp.left = newNode;
                break;
            } 
            else {
                queue.add(temp.left);
            }

            // Check right child
            if (temp.right == null) {
                temp.right = newNode;
                break;
            } 
            else {
                queue.add(temp.right);
            }
        }
    }

    public void insert(int data) {
        Node newNode = new Node(data);
        if (root == null) {
            root = newNode;
            return;
        }

        Node current = root;
        Node parent = null;

        while (true) {
            parent = current;
            if (current.data > data) {
                current = current.left;
                if (current == null) {
                    parent.left = newNode;
                    return;
                }
            }

            else {
                current = current.right;
                if (current == null) {
                    parent.right = newNode;
                    return;
                }
            }
        }
    }

    public void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    public boolean search(int key) {
        if (root == null) {
            return false;
        }
        if (root.data == key)
            return true;

        Node current = root;

        while (current != null) {
            if (current.data == key)
                return true;

            if (current.data > key) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }

    public int findMin() {
        Node current = root;
        if (current == null)
            return -1;

        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    public void delete(int key) {
        Node parent = null;
        Node current = root;
        boolean isLeftChild = false;

        while (current != null && current.data != key) {
            parent = current;
            if (current.data > key) {
                isLeftChild = true;
                current = current.left;
            } else {
                isLeftChild = false;
                current = current.right;
            }
        }

        if (current == null)
            return;

        if (current.left == null && current.right == null) {
            if (current == root)
                root = null;
            else if (isLeftChild)
                parent.left = null;
            else
                parent.right = null;
        }

        else if (current.left == null) {
            if (current == root)
                root = current.right;
            else if (isLeftChild)
                parent.left = current.right;
            else
                parent.right = current.right;
        }

        else if (current.right == null) {
            if (current == root)
                root = current.left;
            else if (isLeftChild)
                parent.left = current.left;
            else
                parent.right = current.left;
        }

        else {
            Node successor = getSuccessor(current);
            if (current == root)
                root = successor;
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

        if (successor != delNode.right) {
            successorParent.left = successorParent.right;
            successor.right = delNode.right;
        }
        return successor;
    }

    public void levelOrder(Node root) {
        if (root == null)
            return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node temp = queue.poll();
            System.out.print(temp.data + " ");

            if (temp.left != null)
                queue.add(temp.left);
            if (temp.right != null)
                queue.add(temp.right);
        }
    }

    public List<Integer> iterativePreorderTraversal() {
        List<Integer> preorder = new ArrayList<>();

        if (root == null)
            return preorder;

        Stack<Node> st = new Stack<Node>();
        st.push(root);

        while (!st.isEmpty()) {
            root = st.pop();
            preorder.add(root.data);
            if (root.right != null)
                st.push(root.right);
            if (root.left != null)
                st.push(root.left);
        }
        return preorder;
    }

    public List<Integer> iterativeInorderTraversal() {
        List<Integer> inorder = new ArrayList<Integer>();
        Stack<Node> st = new Stack<>();

        if (root == null)
            return inorder;

        Node node = root;

        while (true) {
            if (node != null) {
                st.push(node);
                node = node.left;
            } else {
                if (st.isEmpty()) {
                    break;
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

        if (root == null)
            return postorder;

        st1.push(root);

        while (!st1.isEmpty()) {
            root = st1.pop();
            st2.add(root);
            if (root.left != null)
                st1.push(root.left);
            if (root.right != null)
                st1.push(root.right);
        }
        while (!st2.isEmpty()) {
            postorder.add(st2.pop().data);
        }

        return postorder;
    }

    public int maxDepth(Node root) {
        if (root == null)
            return 0;
        int lh = maxDepth(root.left);
        int rh = maxDepth(root.right);
        return 1 + Math.max(lh, rh);
    }

    public boolean isBalanced(Node root) {
        return dfsHeight(root) != -1;
    }

    public int dfsHeight(Node root) {
        if (root == null)
            return 0;
        int lh = dfsHeight(root.left);
        if (lh == -1)
            return -1;
        int rh = dfsHeight(root.right);
        if (rh == -1)
            return -1;
        if (Math.abs(lh - rh) > 1)
            return -1;
        return Math.max(lh, rh) + 1;
    }

    public int diameterOfBT(Node root) {
        int[] diameter = new int[1];
        height(root, diameter);
        return diameter[0];
    }

    private int height(Node node, int[] diameter) {
        if (node == null)
            return 0;
        int lh = height(node.left, diameter);
        int rh = height(node.right, diameter);
        diameter[0] = Math.max(diameter[0], lh + rh);
        return 1 + Math.max(lh, rh);
    }

    public int maxPathSumInBT(Node root) {
        int[] maxValue = new int[1];
        maxValue[0] = Integer.MIN_VALUE;
        maxPathDown(root, maxValue);
        return maxValue[0];
    }

    private int maxPathDown(Node node, int[] maxValue) {
        if (node == null)
            return 0;
        int left = Math.max(0, maxPathDown(node.left, maxValue));
        int right = Math.max(0, maxPathDown(node.right, maxValue));
        maxValue[0] = Math.max(maxValue[0], left + right + node.data);
        return Math.max(left, right) + node.data;
    }

    public boolean isIdentical(Node p, Node q) {
        if (p == null || q == null)
            return p == q;
        return (p.data == q.data) && (isIdentical(p.left, q.left)) && (isIdentical(p.right, q.right));
    }

    public List<List<Integer>> zigZagLevelTraversal(Node root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root == null) return result;
        Queue<Node> nodesQueue = new LinkedList<>();
        nodesQueue.offer(root);
        boolean leftToRight = true;

        while(!nodesQueue.isEmpty()) {
            int size = nodesQueue.size();
            Integer[] row = new Integer[size];
            for (int i = 0; i < size; i++) {
                Node node = nodesQueue.poll();
                int index = leftToRight ? i : (size - 1 - i);
                row[index] = node.data;
                if(node.left != null) nodesQueue.offer(node.left);
                if(node.right != null) nodesQueue.offer(node.right);
            }
            result.add(Arrays.asList(row));
            leftToRight = !leftToRight;
        }
        return result;
    }

    public void addLeftBoundary(Node root, ArrayList<Integer> res) {
        Node curr = root.left;
        while(curr != null) {
            if(isLeaf(curr) == false) res.add(curr.data);
            if(curr.left != null) curr = curr.left;
            else curr = curr.right;
        }
    }

    public void addRightBoundary(Node root, ArrayList<Integer> res) {
        Node curr = root.right;
        ArrayList<Integer> temp = new ArrayList<Integer>();

        while (curr != null) {
            if(isLeaf(curr) == false) temp.add(curr.data);
            if(curr.right != null) curr = curr.right;
            else curr = curr.left;
        }
        int i;
        for(i = temp.size() - 1; i >= 0; i--) {
            res.add(temp.get(i));
        }
    }
    
    public void addLeafNodes(Node root, ArrayList<Integer> res) {
        if(isLeaf(root)) {
            res.add(root.data);
            return ;
        }
        if(root.left != null) addLeafNodes(root.left, res);
        if(root.right != null) addLeafNodes(root.right, res);
    }
    
    public ArrayList<Integer> printBoundary(Node node) {
        ArrayList<Integer> ans = new ArrayList<Integer>();
        if(isLeaf(node) == false) ans.add(node.data);
        addLeftBoundary(node, ans);
        addLeafNodes(node, ans);
        addRightBoundary(node, ans);
        return ans;
    }
    
    public boolean isLeaf(Node node) {
        if (node == null) {
            return false;
        }
        return (node.left == null && node.right == null);
    }

    public List<List<Integer>> verticalTraversal(Node root) {
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        Queue<Tuple> q = new LinkedList<Tuple>();
        q.offer(new Tuple(root, 0, 0));
        while(!q.isEmpty()) {
            Tuple tuple = q.poll();
            Node node = tuple.node;
            int x = tuple.row;
            int y = tuple.col;

            if(!map.containsKey(x)) {
                map.put(x, new TreeMap<>());
            }
            if(!map.get(x).containsKey(y)) {
                map.get(x).put(y, new PriorityQueue<>());
            }
            map.get(x).get(y).offer(node.data);
            if(node.left != null) {
                q.offer(new Tuple(node.left, x-1, y+1));
            }
            if(node.right != null) {
                q.offer(new Tuple(node.right, x+1, y+1));
            }
        }
        List<List<Integer>> list = new ArrayList<>();
        for(TreeMap<Integer, PriorityQueue<Integer>> ys : map.values()) {
            list.add(new ArrayList<>());
            for(PriorityQueue<Integer> nodes : ys.values()) {
                while(!nodes.isEmpty()) {
                    System.out.println(nodes.peek());
                    list.get(list.size() - 1).add(nodes.poll());
                }
            }
        }
        return list;
    }

    public ArrayList<Integer> topViewInBST(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<Pair>();
        q.add(new Pair(root, 0));
        while(!q.isEmpty()) {
            Pair it = q.remove();
            int hd = it.line;
            Node temp = it.node;
            if(map.get(hd) == null) map.put(hd, temp.data);
            if(temp.left != null) {
                q.add(new Pair(temp.left, hd-1));
            }
            if(temp.right != null) {
                q.add(new Pair(temp.right, hd+1));
            }
        }
        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            ans.add(entry.getValue());
        }
        return ans;
    } 

    public ArrayList<Integer> bottomViewInBST(Node root) {
        ArrayList<Integer> ans = new ArrayList<Integer>();
        if(root == null) return ans;
        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<Pair>();
        q.add(new Pair(root, 0));

        while(!q.isEmpty()) {
            Pair it = q.remove();
            Node temp = it.node;
            int line = it.line;

            map.put(line, temp.data);

            if(temp.left != null) {
                q.add(new Pair(temp.left, line-1));
            }
            
            if(temp.right != null) {
                q.add(new Pair(temp.right, line+1));
            }
        }

        for(Map.Entry<Integer, Integer> elements : map.entrySet()) {
            ans.add(elements.getValue());
        }
        return ans;
    }

    public ArrayList<Integer> rightViewInBST(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null) return ans;

        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        while(!q.isEmpty()) {
            Pair it = q.remove();
            int line = it.line;
            Node temp = it.node;
            
            map.put(line, temp.data);

            if(temp.left != null) {
                q.add(new Pair(temp.left, line+1));
            }
            if(temp.right != null) {
                q.add(new Pair(temp.right, line+1));
            }
        }
        for(Map.Entry<Integer, Integer> element : map.entrySet()) {
            ans.add(element.getValue());
        }
        return ans;
    }

    public ArrayList<Integer> leftViewInBST(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null) return ans;

        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        while(!q.isEmpty()) {
            Pair it = q.remove();
            Node temp = it.node;
            int line = it.line;

            if(map.get(line) == null) map.put(line, temp.data);

            if(temp.left != null) {
                q.add(new Pair(temp.left, line+1));
            }
            
            if(temp.right != null) {
                q.add(new Pair(temp.right, line+1));
            }
        }
        for(Map.Entry<Integer, Integer> element : map.entrySet()) {
            ans.add(element.getValue());
        }
        return ans;
    }

    public boolean isSymmetric(Node root) {
        return root == null || isSymmetricHelp(root.left, root.right);
    }

    public boolean isSymmetricHelp(Node left, Node right) {
        if(left == null || right == null) return left == right;

        if(left.data != right.data) return false;

        return isSymmetricHelp(left.left, right.right) && isSymmetricHelp(left.right, right.left);
    }

    public boolean getPath(Node root, ArrayList<Integer> arr, int x) {
        if(root == null) return false;

        if(root.data == x) return true;

        arr.add(root.data);

        if(getPath(root.left, arr, x) || getPath(root.right, arr, x)) return true;

        arr.remove(arr.size() - 1);

        return false;
    }

    public ArrayList<Integer> solve(Node root, int B) {
        ArrayList<Integer> arr = new ArrayList<>();
        if(root == null) return arr;
        getPath(root, arr, B);
        return arr;
    }

    public Node lowestCommonAncestor(Node root, Node p, Node q) {
        if(root == null || root == q || root == p) {
            return root;
        }
        Node left = lowestCommonAncestor(root.left, p, q);
        Node right = lowestCommonAncestor(root.right, p, q);

        if(left == null) return right;
        else if(right == null) return left;
        else return root;
    }

    public int widthOfBT(Node root) {
        if(root == null) return 0;
        int ans = 0;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));

        while(!q.isEmpty()) {
            int size = q.size();
            int mmin = q.peek().line;
            int first = 0; int last = 0;
            for (int i = 0; i < size; i++) {
                int cur_id = q.peek().line - mmin;
                Node node = q.peek().node;
                q.poll();
                if(i == 0) first = cur_id;
                if(i == size - 1) last = cur_id;
                if(node.left != null) {
                    q.offer(new Pair(node.left, cur_id * 2 + 1));
                }
                if(node.right != null) {
                    q.offer(new Pair(node.right, cur_id * 2 + 2));
                }
            }
            ans = Math.max(ans, last - first + 1);
        }
        return ans;
    }

    public int maxWidthOfBT(Node root) {
        if(root == null) return 0;

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        int ans = 0;

        while(!q.isEmpty()) {
            int size = q.size();
            int first = 0, last = 0;

            for (int i = 0; i < size; i++) {
                int curr_id = q.peek().line;
                Node node = q.peek().node;
                q.remove();

                if(i == 0) first = curr_id;
                if(i == size - 1) last = curr_id;

                if(node.left != null) q.add(new Pair(node.left, 2 * curr_id + 1));
                if(node.right != null) q.add(new Pair(node.right, 2 * curr_id + 2));
            }
            ans = Math.max(ans, last - first + 1);
        }
        return ans;
    }
    
    public void changeTree(Node root) {
        if(root == null) return ;
        int child = 0;
        if(root.left != null) {
            child += root.left.data;
        }
        if(root.right != null) {
            child += root.right.data;
        }
        if(child >= root.data) root.data = child;
        else {
            if(root.left != null) root.left.data = root.data;
            else if(root.right != null) root.right.data = root.data;
        }
        changeTree(root.left);
        changeTree(root.right);
        int top = 0;
        if(root.left != null) top += root.left.data;
        if(root.right != null) top += root.right.data;
        if((root.left != null) || (root.right != null)) root.data = top;
    }

    public int countNodes(Node root) {
        if (root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    public int countNodes2(Node root) {
        if(root == null) return 0;
        int left = getHeightLeft(root);
        int right = getHeightRight(root);
        if(left == right) return ((2 << (left)) - 1);
        else return 1 + countNodes(root.left) + countNodes(root.right);
    }

    public int getHeightLeft(Node root) {
        int count = 0;
        while(root.left != null) {
            count++;
            root = root.left;
        }
        return count;
    }

    public int getHeightRight(Node root) {
        int count = 0;
        while(root.right != null) {
            count++;
            root = root.right;
        }
        return count;
    }

    public Node buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inMap = new HashMap<Integer, Integer>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        Node root = buildTree(preorder, 0, preorder.length - 1, inorder, 0, inorder.length-1, inMap);

        return root;
    }
    
    public Node buildTree(int[] preorder, int preStart, int preEnd, int[] inorder, int inStart, int inEnd, Map<Integer, Integer> inMap) {
        if(preStart > preEnd || inStart > inEnd) return null;
        Node root = new Node(preorder[preStart]);
        int inRoot = inMap.get(root.data);
        int numsLeft = inRoot - inStart;
        root.left = buildTree(preorder, preStart+1, preStart + numsLeft, inorder, inStart, inRoot - 1, inMap);
        root.right = buildTree(preorder, preStart+numsLeft, preEnd, inorder, inRoot + 1, inEnd, inMap);

        return root;
    }

    public String serialize(Node root) {
        if(root == null) return "";

        Queue<Node> q = new LinkedList<>();
        StringBuilder res = new StringBuilder();
        q.add(root);

        while(!q.isEmpty()) {
            Node node = q.poll();
            if(node == null) {
                res.append("#,");
                continue;
            }
            res.append(node.data + ",");
            q.add(node.left);
            q.add(node.right);
        }
        return res.toString();
    }

    public Node deserialize(String data) {
        if(data == "") return null;
        Queue<Node> q = new LinkedList<>();
        String[] values = data.split(",");
        System.out.println(Arrays.toString(values));
        Node root = new Node(Integer.parseInt(values[0]));
        q.add(root);

        for(int i=1; i < values.length; i++) {
            Node parent = q.poll();
            if(!values[i].equals("#")) {
                Node left = new Node(Integer.parseInt(values[i]));
                parent.left = left;
                q.add(left);
            }
            if(!values[++i].equals("#")) {
                Node right = new Node(Integer.parseInt(values[i]));
                parent.right = right;
                q.add(right);
            }
        }
        return root;
    }

    public List<Integer> getInorder(Node root) {
        List<Integer> inorder = new ArrayList<>();
        Node curr = root;
        while(curr != null) {
            if(curr.left == null) {
                inorder.add(curr.data);
                curr = curr.right;
            }
            else {
                Node prev = curr.left;
                while(prev.right != null && prev.right != curr) {
                    prev = prev.right;
                }
                if(prev.right == null) {
                    prev.right = curr;
                    curr = curr.left;
                }
                else {
                    prev.right = null;
                    inorder.add(curr.data);
                    curr = curr.right;
                }
            }
        }
        return inorder;
    }
}

public class LeetCodeBT {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        // bt.insert(10);
        // bt.insert(5);
        // bt.insert(4);
        // bt.insert(6);
        // bt.insert(13);
        // bt.insert(11);
        // bt.insert(15);
        // bt.insert(16);
        // bt.insert(17);
        // bt.insert(18);
        // bt.insert(19);
        // bt.insert(20);
        // bt.levelOrder(bt.root);
        // bt.verticalTraversal(bt.root);
        // System.out.println("\n");
        // System.out.println(bt.maxDepth(bt.root));
        // System.out.println(bt.topViewInBST(bt.root));
        // System.out.println(bt.bottomViewInBST(bt.root));
        // System.out.println(bt.rightViewInBST(bt.root));
        // System.out.println(bt.leftViewInBST(bt.root));
        // System.out.println(bt.isSymmetric(bt.root));

        // bt.insertBT(1);
        // bt.insertBT(3);
        // bt.insertBT(2);
        // bt.insertBT(5);
        // bt.insertBT(null);
        // bt.insertBT(null);
        // bt.insertBT(4);
        // bt.insertBT(7);
        // bt.insertBT(null);
        // bt.insertBT(null);
        // bt.insertBT(null);
        // bt.insertBT(null);
        // bt.insertBT(null);
        // bt.insertBT(null);
        // bt.insertBT(6);
        // bt.levelOrder(bt.root);
        // System.out.println("\n");
        // System.out.println(bt.lowestCommonAncestor(bt.root,  bt.root.left.right.right, bt.root.right.left).data);
        // System.out.println(bt.widthOfBT(bt.root));
        // System.out.println(bt.maxWidthOfBT(bt.root));
        
        bt.insertBT(1);
        bt.insertBT(2);
        bt.insertBT(3);
        bt.insertBT(4);
        bt.insertBT(5);
        bt.insertBT(6);
        // bt.levelOrder(bt.root);
        
        // // System.out.println(bt.countNodes(bt.root));
        // String data = bt.serialize(bt.root);
        // System.out.println(bt.deserialize(data).data);
        System.out.println(bt.getInorder(bt.root));
    }
}
