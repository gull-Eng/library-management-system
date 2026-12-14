public class BooksBST<T> {
    public Node<T> root;
    int size;

    public  BooksBST() {
        this.root = null;
        size = 0;
    }

    //Methods
    public void insert(Book b) {
        root = insertRec(root, b);
    }

    Node insertRec(Node root, Book book) {
        if (root == null) {
            root = new Node(book);
            return root;
        }

        if (book.getReferenceNo() < root.book.getReferenceNo())
            root.left = insertRec(root.left, book);
        else if (book.getReferenceNo() > root.book.getReferenceNo())
            root.right = insertRec(root.right, book);

        return root;
    }

    public void remove(Book b) {
        root = deleteRec(root, b);
    }

    public Node deleteRec(Node root, Book b) {
        if (isEmpty())
            return root;

        if (b.getReferenceNo() < root.book.getReferenceNo())
            root.left = deleteRec(root.left, b);
        else if (b.getReferenceNo() > root.book.getReferenceNo())
            root.right = deleteRec(root.right, b);
        else {
            // Node with only one child or no child
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            // Node with two children: Get the inorder successor (smallest in the right subtree)
            root.book.setReferenceNo(minValue(root.right));

            // Delete the inorder successor
            root.right = deleteRec(root.right, root.book);
        }
        return root;
    }

    // Method to find the smallest node value in a subtree
    public long minValue(Node root) {
        long minValue = root.book.getReferenceNo();
        while (root.left != null) {
            minValue = root.left.book.getReferenceNo();
            root = root.left;
        }
        return minValue;
    }

    public void update(Book b, Book updatedBook) {
        b.setReferenceNo(updatedBook.getReferenceNo());
        b.setName(updatedBook.getName());
        b.setAuthorName(updatedBook.getAuthorName());
        b.setEdition(updatedBook.getEdition());
    }

    public Book getBookByRef(Node root, long ref) {
        if (root == null)
            return null;

        if (root.book.getReferenceNo() == ref) {
            return root.book;
        }

        if (ref < root.book.getReferenceNo())
            return getBookByRef(root.left, ref);
        return getBookByRef(root.right, ref);
    }

    public Book getBookByName(Node root, String name) {
        String n = name.toUpperCase();
        if (root == null) {
            return null;
        }

        if (root.book.getName().equals(n)) {
            return root.book;
        }

        // Search in the left subtree
        Book leftResult = getBookByName(root.left, n);
        if (leftResult != null) {
            return leftResult;
        }
        // Search in the right subtree
        return getBookByName(root.right, n);
    }

    public boolean isEmpty() {
        return root == null;
    }


    public void display() {
        inorderRec(root);
    }

    // Inorder traversal of the BST
    public void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.book.toString() + "\n ");
            inorderRec(root.right);
        }
    }

    public class Node<T> {
        Node<T> left;
        Node<T> right;
        Book book;

        public Node(Book book) {
            left = null;
            right = null;
            this.book = book;
        }

    }
    
}
