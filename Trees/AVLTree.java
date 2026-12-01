package Trees;


public class AVLTree {
    private int key;
    private int height;
    private AVLTree left;
    private AVLTree right;

    // Constructor 1: Sirf NIL sentinel node banane ke liye
    private AVLTree() {
        left = right = this;
        height = -1;
    }

    // Constructor 2: Rotations ke dauran naya child + auto-height banane ke liye
    private AVLTree(int key, AVLTree left, AVLTree right) {
        this.key = key;
        this.left = left;
        this.right = right;
        height = 1 + Math.max(left.height, right.height);
    }

    // Constructor 3: Public constructor (naya leaf node, height = 0 default)
    public AVLTree(int key) {
        this.key = key;
        left = right = NIL;
    }

    // Shared NIL sentinel (replaces null everywhere)
    public static final AVLTree NIL = new AVLTree();

    public int size() {
        if (this == NIL) return 0;
        return 1 + left.size() + right.size();
    }

    public int getHeight() {
        return height;
    }

    // Public add(): returns true if inserted, false if duplicate
    public boolean add(int key) {
        int oldSize = size();
        grow(key);
        return size() > oldSize;
    }

    // Recursive BST Insert + Automatic AVL Rebalancing
    public AVLTree grow(int key) {
        if (this == NIL) return new AVLTree(key);   // Base case: khali jagah mil gayi
        if (key == this.key) return this;           // Duplicate ignore karo

        if (key < this.key) {
            left = left.grow(key);                  // Chota hai -> Left jao
        } else {
            right = right.grow(key);                // Bara hai -> Right jao
        }

        rebalance();                                // Wapas aate hue balance check karo!
        height = 1 + Math.max(left.height, right.height);
        return this;
    }

    // === ALL FOUR ROTATION PATTERNS (Exam Favorite: 2024 Q4a & 2025 Q2b!) ===
    private void rebalance() {
        if (right.height > left.height + 1) {               // Right-heavy (BF < -1)
            if (right.left.height > right.right.height) {   // RL Case?
                right.rotateRight();                        // Step 1: Convert RL -> RR
            }
            rotateLeft();                                   // Step 2: Fix RR
        } else if (left.height > right.height + 1) {        // Left-heavy (BF > +1)
            if (left.right.height > left.left.height) {     // LR Case?
                left.rotateLeft();                          // Step 1: Convert LR -> LL
            }
            rotateRight();                                  // Step 2: Fix LL
        }
    }

    // Single Left Rotation (fixes RR) — Hubbard 3-line style
    private void rotateLeft() {
        left = new AVLTree(key, left, right.left);  // Purana root + left + orphan (right.left) neeche gaya
        key = right.key;                            // Right child ki key upar aa gayi
        right = right.right;                        // Right child ka right ab mera right ban gaya
    }

    // Single Right Rotation (fixes LL) — Hubbard 3-line style
    private void rotateRight() {
        right = new AVLTree(key, left.right, right); // Purana root + orphan (left.right) + right neeche gaya
        key = left.key;                              // Left child ki key upar aa gayi
        left = left.left;                            // Left child ka left ab mera left ban gaya
    }

    // Inorder Traversal (Sorted output check!)
    public String inOrder() {
        if (this == NIL) return "";
        StringBuffer sb = new StringBuffer();
        if (left != NIL) sb.append(left.inOrder());
        sb.append(key + " ");
        if (right != NIL) sb.append(right.inOrder());
        return sb.toString();
    }

    public static void main(String[] args) {
        AVLTree tree = new AVLTree(10);
        tree.add(20);
        tree.add(30);
        tree.add(40);
        tree.add(50);
        tree.add(25);

        System.out.println("Inorder traversal of the constructed AVL tree is:");
        System.out.println(tree.inOrder());
    }
}