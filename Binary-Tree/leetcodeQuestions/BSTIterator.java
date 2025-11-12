import java.util.Stack;

class TreeNode {
    TreeNode left;
    TreeNode right;
    int data;

    public TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class Iterator {
    private Stack<TreeNode> stack = new Stack<>();
    boolean reverse = true;

    public Iterator(TreeNode root, boolean isReverse) {
        reverse = isReverse;
        pushAll(root);
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    public int next() {
        TreeNode tempNode = stack.pop();
        if(reverse == false) pushAll(tempNode.right);
        else pushAll(tempNode.left);
        return tempNode.data;
    }

    private void pushAll(TreeNode root) {
        while(root != null) {
            stack.push(root);
            if(reverse == true) root = root.right;
            else root = root.left;
        }
    }

    public boolean findTarget(TreeNode root, int k) {
        if(root == null) return false;

        Iterator l = new Iterator(root, false);
        Iterator r = new Iterator(root, true);

        int i = l.next();
        int j = r.next();

        while(i < j) {
            if(i + j == k) return true;
            else if(i + j < k) i = l.next();
            else j = r.next();
        }
        return false;
    }
}

public class BSTIterator {
    public static void main(String[] args) {
        
    }
}