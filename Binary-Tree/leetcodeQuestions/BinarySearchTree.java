import java.util.ArrayList;
import java.util.List;

class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BinarySearchTreeImplementation {
    TreeNode root;
    static int count;
    static int result;

    private TreeNode first;
    private TreeNode prev;
    private TreeNode middle;
    private TreeNode last;

    BinarySearchTreeImplementation() {
        this.root = null;
        count = 0;
    }

    public TreeNode insert(TreeNode root, int data) {
        if (root == null) {
            root = new TreeNode(data);
            return root;
        }

        if (data < root.data) {
            root.left = insert(root.left, data);
        }

        else if (data > root.data) {
            root.right = insert(root.right, data);
        }

        return root;
    }

    public void inorder(TreeNode root) {
        if (root == null)
            return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public int floorOfBst(TreeNode root, int key) {
        int ans = -1;
        if (root == null)
            return ans;

        while (root != null) {
            if (root.data == key) {
                return root.data;
            }

            else if (key < root.data) {
                root = root.left;
            } else {
                ans = root.data;
                root = root.right;
            }
        }
        return ans;
    }

    public int ceilOfBST(TreeNode root, int key) {
        int ans = -1;
        if (root == null)
            return ans;

        while (root != null) {
            if (root.data == key) {
                return root.data;
            }
            if (root.data < key) {
                root = root.right;
            } else {
                ans = root.data;
                root = root.left;
            }
        }
        return ans;
    }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode newNode = new TreeNode(val);

        if (root == null) {
            return newNode;
        }

        TreeNode temp = root;

        while (true) {
            if (temp.data > val) {
                if (temp.left == null) {
                    temp.left = newNode;
                    break;
                }
                temp = temp.left;
            } else {
                if (temp.right == null) {
                    temp.right = new TreeNode(val);
                    break;
                }
                temp = temp.right;
            }
        }
        return root;
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null)
            return null;

        if (root.data == key) {
            return helper(root);
        }

        TreeNode dummy = root;

        while (root != null) {
            if (root.data > key) {
                if (root.left != null && root.left.data == key) {
                    root.left = helper(root.left);
                    break;
                } 
                else root = root.left;
            } 
            else {
                if (root.right != null && root.right.data == key) {
                    root.right = helper(root.right);
                    break;
                } 
                else root = root.right;
            }
        }
        return dummy;
    }

    public TreeNode helper(TreeNode root) {
        if (root.left == null)
            return root.right;

        if (root.right == null)
            return root.left;

        else {
            TreeNode rightChild = root.right;
            TreeNode lastNode = rightLastNode(root.left);
            lastNode.right = rightChild;
            return root.left;
        }
    }

    public TreeNode rightLastNode(TreeNode root) {
        if (root.right == null) {
            return root;
        }
        return rightLastNode(root.right);
    }

    public int kthSmallest(TreeNode root, int k) {
        count = 0;
        result = -1;
        inorder(root, k);
        return result;
    }

    public void inorder(TreeNode root, int k) {
        if(root == null) return ;
        inorder(root.left, k);
        count++;
        if(count == k) result = root.data;
        inorder(root.right, k);

        return ;
    }

    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean isValidBST(TreeNode root, long minVal, long maxVal) {
        if(root == null) return true;

        if(root.data >= maxVal || root.data <= minVal) return false;

        return isValidBST(root.left, minVal, root.data) && isValidBST(root.right, root.data, maxVal);
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || root == p || root == q) return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if(left == null) return right;
        if(right == null) return left;
        else return root;
    }

    public TreeNode bstFromPreorder(int[] preorder) {
        return makeBst(preorder, Integer.MAX_VALUE, new int[] {0});
    }

    public TreeNode makeBst(int[] preorder, int bound, int[] i) {
        if(i[0] == preorder.length || preorder[i[0]] > bound) return null;

        TreeNode root = new TreeNode(preorder[i[0]++]);
        root.left = makeBst(preorder, root.data, i);
        root.right = makeBst(preorder, bound, i);

        return root;
    }

    public List<Integer> inorderSuccessor(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inorderSuccessor(root, list);
        return list;
    }

    public void inorderSuccessor(TreeNode root, List<Integer> list) {
        if(root == null) return ;

        inorderSuccessor(root.left, list);
        list.add(root.data);
        inorderSuccessor(root.right, list);
    }

    public int inorderSuccessor(TreeNode root, TreeNode p) {
        if(root == null) return -1;

        List<Integer> list = inorderSuccessor(root);
        int j = 0;

        for (int i = 0; i < list.size(); i++) {
            if(list.get(i) == p.data) {
                j = i;
                break;
            }
        }
        j = j + 1;
        if(j > list.size()) return -1;

        return list.get(j);
    }

    public TreeNode inorderSuccessor2(TreeNode root, TreeNode p) {
        TreeNode successor = null;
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

    private void inorder2(TreeNode root) {
        if(root == null) return ;
        inorder2(root.left);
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
        inorder2(root.right);
    }

    public void recoverTree(TreeNode root) {
        first = middle = last = null;
        prev = new TreeNode(Integer.MIN_VALUE);
        inorder2(root);

        if(first != null && last != null) {
            int temp = first.data;
            first.data = last.data;
            last.data = temp;
        }
        else if(first != null && middle != null) {
            int temp = first.data;
            first.data = middle.data;
            middle.data = temp;
        }
    }
}

public class BinarySearchTree {
    public static void main(String[] args) {
        BinarySearchTreeImplementation bst = new BinarySearchTreeImplementation();
        bst.root = bst.insert(bst.root, 50);
        bst.insert(bst.root, 30);
        bst.insert(bst.root, 20);
        bst.insert(bst.root, 40);
        bst.insert(bst.root, 70);
        bst.insert(bst.root, 60);
        bst.insert(bst.root, 80);

        // System.out.print("Inorder traversal of BST : ");
        // bst.inorder(bst.root);
        // System.out.println(bst.floorOfBst(bst.root, 35));
        // System.out.println(bst.inorderSuccessor2(bst.root, bst.root.left.left).data);
    
        
    }
}