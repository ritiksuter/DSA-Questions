import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;
import java.util.TreeMap;

class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class Pair {
    TreeNode node;
    int hd;

    Pair(TreeNode n, int h) {
        node = n;
        hd = h;
    }
}

class BinaryTreeImplementation {
    TreeNode root;
    static int diameter = 0;
    static int sum = 0;

    BinaryTreeImplementation() {
        this.root = null;
    }

    public void insert(int data) {
        TreeNode newNode = new TreeNode(data);
        if (root == null) {
            root = newNode;
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            TreeNode node = q.poll();

            if (node.left == null) {
                node.left = newNode;
                break;
            } else {
                q.add(node.left);
            }

            if (node.right == null) {
                node.right = newNode;
                break;
            } else {
                q.add(node.right);
            }
        }
    }

    public void preorder(TreeNode root) {
        if (root == null)
            return;

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public void inorder(TreeNode root) {
        if (root == null)
            return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public void postorder(TreeNode root) {
        if (root == null)
            return;

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    public List<Integer> preorederTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        helper(root, list);
        return list;
    }

    public void helper(TreeNode root, List<Integer> list) {
        if (root == null)
            return;

        list.add(root.data);
        helper(root.left, list);
        helper(root.right, list);
    }

    public void levelOrder(TreeNode root) {
        if (root == null)
            return;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            // int size = q.size();
            TreeNode temp = q.poll();
            System.out.print(temp.data + " ");

            if (temp.left != null)
                q.add(temp.left);
            if (temp.right != null)
                q.add(temp.right);
        }
    }

    public void iterativePreorder(TreeNode root) {
        if (root == null)
            return;

        Stack<TreeNode> s = new Stack<>();
        s.add(root);

        while (!s.isEmpty()) {
            TreeNode node = s.pop();

            System.out.print(node.data + " ");
            if (node.right != null)
                s.add(node.right);
            if (node.left != null)
                s.add(node.left);
        }
    }

    public void iterativeInorder(TreeNode root) {
        if (root == null)
            return;

        TreeNode temp = root;

        Stack<TreeNode> stack = new Stack<>();

        while (!stack.isEmpty()) {
            while (temp != null) {
                stack.push(temp);
                temp = temp.left;
            }

            temp = stack.pop();

            System.out.print(temp.data + " ");
            temp = temp.right;
        }
    }

    public void iterativePostorder(TreeNode root) {
        if (root == null)
            return;

        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        TreeNode lastVisited = null;

        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                TreeNode peek = stack.peek();
                if (peek.right != null && lastVisited != peek.right) {
                    curr = peek.right;
                } else {
                    System.out.print(peek.data + " ");
                    lastVisited = stack.pop();
                }
            }
        }
    }

    public int heightOfBT(TreeNode root) {
        if (root == null)
            return 0;

        return 1 + Math.max(heightOfBT(root.left), heightOfBT(root.right));
    }

    public boolean isBalanced(TreeNode root) {
        if (root == null)
            return true;

        return checkHeight(root) != -1;
    }

    private int checkHeight(TreeNode root) {
        if (root == null)
            return 0;

        int leftHeight = checkHeight(root.left);
        if (leftHeight == -1)
            return -1; // Not balanced

        int rightHeight = checkHeight(root.right);
        if (rightHeight == -1)
            return -1; // Not balanced

        // If difference > 1, not balanced
        if (Math.abs(leftHeight - rightHeight) > 1)
            return -1;

        return 1 + Math.max(leftHeight, rightHeight);
    }

    public int diameterOfBT(TreeNode root) {
        diameter = 0;
        height(root);
        return diameter;
    }

    public int height(TreeNode root) {
        if (root == null)
            return 0;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        diameter = Math.max(diameter, leftHeight + rightHeight + 1);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    public int maxPathSum(TreeNode root) {
        if (root == null)
            return 0;

        int leftHeight = Math.max(0, maxPathSum(root.left));
        int rightHeight = Math.max(0, maxPathSum(root.right));

        sum = Math.max(sum, rightHeight + leftHeight + root.data);

        return root.data + Math.max(leftHeight, rightHeight);
    }

    public int maxSum(TreeNode root) {
        sum = 0;
        maxPathSum(root);
        return sum;
    }

    public void zigZagPath(TreeNode root) {
        if(root == null) return ;

        List<List<Integer>> list = new ArrayList<>();

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        boolean leftToRight = true;

        while(!q.isEmpty()) {
            int size = q.size();
            List<Integer> innerList = new ArrayList<>();
            
            for (int i = 0; i < size; i++) {
                TreeNode node = q.remove();
                
                if(leftToRight) {
                    innerList.add(node.data);
                }
                else {
                    innerList.add(0, node.data);
                }

                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }
            list.add(innerList);
            leftToRight = !leftToRight;
        }
        System.out.println(list);
    }

    public List<Integer> boundaryTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if(root == null) return list;

        if(!isLeaf(root)) list.add(root.data);

        leftBoundaryTraversal(root, list);
        leafBoundaryTraversal(root, list);
        rightBoundaryTraversal(root, list);

        return list;
    }

    public void leftBoundaryTraversal(TreeNode root, List<Integer> list) {
        TreeNode temp = root.left;
        while(temp != null) {
            if(!isLeaf(temp)) {
                list.add(temp.data);
            }
            temp = temp.left;
        }
        System.out.println(list);
    }

    public void leafBoundaryTraversal(TreeNode root, List<Integer> list) {
        if(isLeaf(root)) {
            list.add(root.data);
            return ;
        }
        if(root.left != null) leafBoundaryTraversal(root.left, list);
        if(root.right != null) leafBoundaryTraversal(root.right, list);
    }

    public void rightBoundaryTraversal(TreeNode root, List<Integer> list) {
        TreeNode temp = root.right;
        List<Integer> revList = new ArrayList<>();
        while(temp != null) {
            if(!isLeaf(temp)) {
                revList.add(temp.data);
            }
            temp = temp.right;
        }
        int i;
        for(i = revList.size() - 1; i >= 0; --i) {
            list.add(revList.get(i));
        }
    }

    public boolean isLeaf(TreeNode root) {
        return ((root.left == null) && (root.right == null));
    }

    public List<List<Integer>> verticalOrderTraversal(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        if(root == null) return result;

        Map<Integer, List<Integer>> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        while(!q.isEmpty()) {
            Pair p = q.poll();
            TreeNode node = p.node;
            int hd = p.hd;

            map.putIfAbsent(hd, new ArrayList<>());
            map.get(hd).add(node.data);
            Collections.sort(map.get(hd));

            if(node.left != null) q.add(new Pair(node.left, hd-1));

            if(node.right != null) q.add(new Pair(node.right, hd+1));
        }
        System.out.println(map);

        for(List<Integer> col : map.values()) {
            result.add(col);
        }

        return result;
    }

    public void topView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if(root == null) return ;

        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        while(!q.isEmpty()) {
            Pair p = q.poll();
            TreeNode node = p.node;
            int hd = p.hd;

            map.putIfAbsent(hd, node.data);

            if(node.left != null) q.add(new Pair(node.left, hd-1));
            if(node.right != null) q.add(new Pair(node.right, hd+1));
        }

        for(int data : map.values()) {
            list.add(data);
        }
        System.out.println(list);
    }

    public void bottomView(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if(root == null) return ;

        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        while(!q.isEmpty()) {
            Pair p = q.poll();
            TreeNode node = p.node;
            int hd = p.hd;

            map.put(hd, node.data);

            if(node.left != null) q.add(new Pair(node.left, hd-1));
            if(node.right != null) q.add(new Pair(node.right, hd+1));
        }
        for(int data : map.values()) {
            list.add(data);
        }
        System.out.println(list);
    }

    public void rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if(root == null) return ;

        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        while (!q.isEmpty()) {
            Pair p = q.poll();
            TreeNode node = p.node;
            int hd = p.hd;

            map.put(hd, node.data);

            if(node.left != null) q.add(new Pair(node.left, hd+1));
            if(node.right != null) q.add(new Pair(node.right, hd+1));
        }
        for (int data : map.values()) {
            list.add(data);
        }
        System.out.println(list);
    }

    public boolean isSymmetricBT(TreeNode root) {
        return root == null || isSymmetricBTHelper(root.left, root.right);
    }

    private boolean isSymmetricBTHelper(TreeNode left, TreeNode right) {
        if(left == null || right == null) return left == right;

        if(left.data != right.data) return false;

        return isSymmetricBTHelper(left.left, right.right) && isSymmetricBTHelper(left.right, right.left);
    }

    private boolean getPath(TreeNode root, ArrayList<Integer> arr, int x) {
        if(root == null) return false;
        arr.add(root.data);
        if(root.data == x) return true;
        if(getPath(root.left, arr, x) || getPath(root.right, arr, x)) return true;
        arr.remove(arr.size() - 1);
        return false;
    }

    public ArrayList<Integer> solve(TreeNode A, int B) {
        ArrayList<Integer> arr = new ArrayList<>();
        if(A == null) return arr;
        getPath(A, arr, B);
        return arr;
    }

    public List<List<Integer>> rootToLeafPaths(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root == null) return result;

        List<Integer> path = new ArrayList<>();
        dfs(root, path, result);
        return result;
    }

    public void dfs(TreeNode node, List<Integer> path, List<List<Integer>> result) {
        if(node == null) return ;

        path.add(node.data);

        if(isLeaf(node)) {
            result.add(new ArrayList<>(path));
        }

        else {
            dfs(node.left, path, result);
            dfs(node.right, path, result);
        }

        path.remove(path.size() - 1);
    }

    public TreeNode lca(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || root == p || root == q) return root;

        TreeNode left = lca(root.left, p, q);
        TreeNode right = lca(root.right, p, q);

        if(left == null) return right;
        else if(right == null) return left;
        else return root;
    }

    public int maxWidthOfBinaryTree(TreeNode root) {
        if(root == null) return 0;

        int maxWidth = 0;

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));

        while(!q.isEmpty()) {
            int size = q.size();
            int minIndex = q.peek().hd;
            int first = 0;
            int last = 0;

            for (int i = 0; i < size; i++) {
                Pair p = q.poll();
                TreeNode node = p.node;
                int index = p.hd - minIndex;

                if(i == 0) first = index;
                if(i == size - 1) last = index;

                if(node.left != null) {
                    q.add(new Pair(node.left, 2 * index));
                }

                if(node.right != null) {
                    q.add(new Pair(node.right, 2 * index + 1));
                }
            }
            maxWidth = Math.max(maxWidth, last - first + 1);
        }
        return maxWidth;
    }

    public boolean checkChildrenSum(TreeNode root) {
        if(root == null) return true;
        if(isLeaf(root)) return true;

        int leftVal = (root.left != null) ? root.left.data : 0;
        int rightVal = (root.right != null) ? root.right.data : 0;

        return (root.data == leftVal + rightVal) && checkChildrenSum(root.left) && (checkChildrenSum(root.right));
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> result = new ArrayList<>();

        if(root == null) return result;

        return result;
    }

    public boolean findTarget(TreeNode root, TreeNode target) {
        if(root == null) return false;

        if(root == target) return true;

        return ((findTarget(root.left, target)) || (findTarget(root.right, target)));
    }

    public int timeToBurnTree(TreeNode root, int start) {
        if(root == null) return 0;
        int count = 1;

        return count;
    }

    public int countNodes(TreeNode root) {
        if(root == null) return 0;

        int left = getHeightLeft(root);
        int right = getHeightRight(root);

        if(left == right) return ((int) (Math.pow(2, left)) - 1);

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    public int getHeightLeft(TreeNode root) {
        int count = 0;
        while(root.left != null) {
            count++;
            root = root.left;
        }
        return count;
    }

    public int getHeightRight(TreeNode root) {
        int count = 0;
        while(root.right != null) {
            count++;
            root = root.right;
        }
        return count;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inMap = new HashMap<Integer, Integer>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        TreeNode root = buildTree(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1, inMap);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int preStart, int preEnd, int[] inorder, int inStart, int inEnd, Map<Integer, Integer> inMap) {
        if(preStart > preEnd || inStart > inEnd) return null;

        TreeNode root = new TreeNode(preorder[preStart]);
        int inRoot = inMap.get(root.data);
        int numsLeft = inRoot - inStart;

        root.left = buildTree(preorder, preStart+1, preStart+numsLeft, inorder, inStart, inRoot-1, inMap);
        root.right = buildTree(preorder, preStart+numsLeft+1, preEnd, inorder, inRoot+1, inEnd, inMap);

        return root;
    }

    public TreeNode buildTreeUsingInorderAndPreorder(int[] preorder, int[] inorder) {
        if(preorder.length != inorder.length) return null;

        if(preorder == null || preorder.length == 0) return null;

        TreeNode root = new TreeNode(preorder[0]);
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        int inIndex = 0;

        for (int i = 1; i < preorder.length; i++) {
            TreeNode node = stack.peek();

            if(node.data != inorder[inIndex]) {
                node.left = new TreeNode(preorder[i]);
                stack.push(node.left);
            }
            else {
                while(!stack.isEmpty() && stack.peek().data == inorder[inIndex]) {
                    node = stack.pop();
                    inIndex++;
                }
                node.right = new TreeNode(preorder[i]);
                stack.push(node.right);
            }
        }
        return root;
    }

    public TreeNode buildTreeUsingInorderAndPostorder(int[] inorder, int[] postorder) {
        Map<Integer, Integer> inMap = new HashMap<>();

        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }

        TreeNode root = helper(inorder, 0, inorder.length - 1, postorder, 0, postorder.length - 1, inMap);
        
        return root;
    }
    
    private TreeNode helper(int[] inorder, int inStart, int inEnd, int[] postorder, int postStart, int postEnd, Map<Integer, Integer> inMap) {
        if((inStart > inEnd) || (postStart > postEnd)) return null;
        
        TreeNode root = new TreeNode(postorder[postEnd]);
        
        int inRoot = inMap.get(root.data);
        int numsLeft = inRoot - inStart;
        
        root.left = helper(inorder, inStart, inRoot-1, postorder, postStart, postStart+numsLeft-1, inMap);
        root.right = helper(inorder, inRoot+1, inEnd, postorder, postStart+numsLeft, postEnd-1, inMap);
    
        return root;
    }

    public String serialize(TreeNode root) {
        if(root == null) return "";

        StringBuilder res = new StringBuilder();

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()) {
            TreeNode node = q.poll();

            if(node == null) {
                res.append("#,");
                continue ;
            }
            res.append(node.data + ",");
            q.add(node.left);
            q.add(node.right);
        }

        return res.toString();
    }

    public TreeNode deserialize(String data) {
        if(data == null) return null;

        Queue<TreeNode> q = new LinkedList<>();
        String[] value = data.split(",");

        TreeNode root = new TreeNode(Integer.parseInt(value[0]));
        q.add(root);

        for (int i = 1; i < value.length; i++) {
            TreeNode parent = q.poll();
            if(!value[i].equals("#")) {
                TreeNode left = new TreeNode(Integer.parseInt(value[i]));
                parent.left = left;
                q.add(left);
            }
            if(!value[++i].equals("#")) {
                TreeNode right = new TreeNode(Integer.parseInt(value[i]));
                parent.right = right;
                q.add(right);
            }
        }
        return root;
    }

    public List<Integer> getInorder(TreeNode root) {
        List<Integer> inorder = new ArrayList<>();
        TreeNode cur = root;

        while (cur != null) {
            if(cur.left == null) {
                inorder.add(cur.data);
                cur = cur.right;
            }
            
            else {
                TreeNode prev = cur.left;
                while(prev.right != null && prev.right != cur) {
                    prev = prev.right;
                }
                if(prev.right == null) {
                    prev.right = cur;
                    cur = cur.left;
                }
                else {
                    prev.right = null;
                    inorder.add(cur.data);
                    cur = cur.right;
                }
            }
        }
        return inorder;
    }

    public void flatten(TreeNode root) {
        if(root == null) return ;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while(!stack.isEmpty()) {
            TreeNode curr = stack.peek();
            stack.pop();

            if(curr.right != null) stack.push(curr.right);
            if(curr.left != null) stack.push(curr.left);

            if(!stack.isEmpty()) {
                curr.right = stack.peek();
            }
            curr.left = null;
        }
    }
}


// Todo -> distanceK, verticalOrderTraversal, timeToBurnTree

public class BinaryTree {
    public static void main(String[] args) {
        BinaryTreeImplementation bt = new BinaryTreeImplementation();
        bt.insert(10);
        bt.insert(20);
        bt.insert(30);
        bt.insert(40);
        bt.insert(60);
        bt.insert(50);
        bt.insert(70);
        // System.out.print("Preorder ----> ");
        // bt.preorder(bt.root);
        // System.out.println("\n");
        // System.out.print("Inorder ------> ");
        // bt.inorder(bt.root);
        // System.out.println("\n");
        // System.out.print("Postorder -----> ");
        // bt.postorder(bt.root);
        // System.out.println("\n");

        // System.out.print("Preorder =====> ");
        // List<Integer> ans = bt.preorederTraversal(bt.root);
        // System.out.println(ans);
        // System.out.println("\n");

        // bt.levelOrder(bt.root);
        // System.out.println("\n");

        // System.out.print("Iterative Preorder ----> ");
        // bt.iterativePreorder(bt.root);
        // System.out.println("\n");

        // System.out.println("Iterative Inorder -----> ");
        // bt.iterativeInorder(bt.root);
        // System.out.println("\n");

        // System.out.println(null == null);
        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(20);
        // list.add(30);
        // list.add(0, 200);
        // list.add(0, 300);
        // System.out.println(list);
        // bt.leftBoundaryTraversal(bt.root, new ArrayList<>());
        // System.out.println(bt.isLeaf(bt.root.left.right));
    
        // bt.leftBoundaryTraversal(bt.root, new ArrayList<>());
        // bt.rightBoundaryTraversal(bt.root, new ArrayList<>());

        // List<Integer> list = new ArrayList<>();
        // bt.leafBoundaryTraversal(bt.root, list);
        // System.out.println(list);

        // System.out.println(bt.boundaryTraversal(bt.root));

        // System.out.println(bt.verticalOrderTraversal(bt.root));
        // bt.topView(bt.root);
        // bt.bottomView(bt.root);
        // bt.rightSideView(bt.root);

        // System.out.println(bt.countNodes(bt.root));

        System.out.println(bt.serialize(bt.root));
    }
}