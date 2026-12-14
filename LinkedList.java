public class LinkedList<T> {
    private Node head;
    public LinkedList() {
        this.head = null;
    }

    public void add(Student data) {
        Node<Student> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<Student> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }//else
    }//add-method.

    public void display() {
        Node<Student> current = head;
        while (current.next != null) {
            System.out.println(current.student + " ");
            current = current.next;
        }
        System.out.println();
    }

    public Student getStudent(int id) {
        Node<T> current = head;
        while (current != null) {
            if (current.student.getId() == id) {
                return current.student;
            }
            current = current.next;
        }
        return null;
    }

    public Node delete(int id) {
        if (head == null) {
            System.out.println("The Student List is Empty!");
            return null;
        }
        if (head.student.getId() == id) {//if id of student is on head
            Node<T> temp = head;
            head = head.next;
            return temp;
        }
        Node<T> current = head;
        while (current.next != null) {
            if (current.next.student.getId() == id) {
                current.next = current.next.next;
                return current;
            }
            current = current.next;
        }
        return null;
    }

    private class Node<T> {
        public Student student;
        T data;
        Node<T> next;

        public Node(Student data) {
            this.student = data;
            this.data = (T) data;
            this.next = null;
        }
    }//node

}
