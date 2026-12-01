package Trees;

public class BinaryTree {
    Object Root;
    BinaryTree left;
    BinaryTree right;

    // Constructors
    BinaryTree(Object Root) {
        this.Root = Root;
    }

    BinaryTree(Object Root, BinaryTree left, BinaryTree right) {
        this.Root = Root;
        this.left = left;
        this.right = right;
    }

    // 1. Preorder Traversal (Root -> Left -> Right)
    public String preOrder() {
        StringBuffer sb = new StringBuffer();
        sb.append(Root + " ");
        if (left != null) sb.append(left.preOrder());
        if (right != null) sb.append(right.preOrder());
        return sb.toString();
    }

    // 2. Inorder Traversal (Left -> Root -> Right)
    public String inOrder() {
        StringBuffer sb = new StringBuffer();
        if (left != null) sb.append(left.inOrder());
        sb.append(Root + " ");
        if (right != null) sb.append(right.inOrder());
        return sb.toString();
    }

    // 3. Postorder Traversal (Left -> Right -> Root)
    public String postOrder() {
        StringBuffer sb = new StringBuffer();
        if (left != null) sb.append(left.postOrder());
        if (right != null) sb.append(right.postOrder());
        sb.append(Root + " ");
        return sb.toString();
    }

    // 4. Recursive Size (Total Nodes)
    public int size() {
        if (left == null && right == null) return 1;
        if (left == null) return 1 + right.size();
        if (right == null) return 1 + left.size();
        return 1 + left.size() + right.size();
    }

    // 5. Recursive Height (Edges from root to deepest leaf; leaf = 0, empty = -1)
    public int height() {
        if (Root == null) return -1;
        int leftH = 0, rightH = 0;
        if (left != null) leftH = 1 + left.height();
        if (right != null) rightH = 1 + right.height();
        return leftH > rightH ? leftH : rightH;
    }

    // 6. Recursive Search / Contains (FIXED: checks return value!)
    public boolean search(Object val) {
        if (Root.equals(val)) return true;
        if (left != null && left.search(val)) return true;
        if (right != null && right.search(val)) return true;
        return false;
    }

    // 7. Count Leaf Nodes
    public int countLeaves() {
        if (left == null && right == null) return 1;
        int leaves = 0;
        if (left != null) leaves += left.countLeaves();
        if (right != null) leaves += right.countLeaves();
        return leaves;
    }

    // 8. Print Specific Level (used to build Level Order Traversal!)
    public void printLevel(int targetLevel) {
        if (targetLevel == 0) {
            System.out.print(Root + " ");
        } else {
            if (left != null) left.printLevel(targetLevel - 1);
            if (right != null) right.printLevel(targetLevel - 1);
        }
    }

    public static void main(String[] args) {
        // Bottom-up or Nested Construction (Exam Favorite!)
        BinaryTree D = new BinaryTree("D");
        BinaryTree E = new BinaryTree("E");
        BinaryTree F = new BinaryTree("F");
        BinaryTree G = new BinaryTree("G");
        BinaryTree B = new BinaryTree("B", D, E);
        BinaryTree C = new BinaryTree("C", F, G);
        BinaryTree A = new BinaryTree("A", B, C);

        System.out.println("Preorder:  " + A.preOrder());
        System.out.println("Inorder:   " + A.inOrder());
        System.out.println("Postorder: " + A.postOrder());
        System.out.println("Size:      " + A.size());
        System.out.println("Height:    " + A.height());
        System.out.println("Has 'H'?   " + A.search("H"));

        // Level Order using printLevel()
        System.out.print("LevelOrder: ");
        for (int i = 0; i <= A.height(); i++) {
            A.printLevel(i);
        }
    }
}