package LeetCodeQuestions;

class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    Node(int data, Node next) {
        this.data = data;
        this.next = next;
        this.prev = null;
    }

    Node(int data, Node prev, Node next) {
        this.data = data;
        this.prev = prev;
        this.next = next;
    }
}

class DoublyLL {
    Node head;

    public void insertNodeBeforeHead(int x) {
        Node newNode = new Node(x);

        if(head == null) {
            head = newNode;
            return ;
        }
        Node temp = head;
        newNode.next = head;
        temp.prev = newNode;
        head = newNode;
    }

    public void display() {
        if(head == null) {
            System.out.println("Empty LL");
            return ;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    public void deleteHeadOfDLL() {
        if(head == null) {
            System.out.println("No node present in the DLL!");
            return ;
        }
        if(head.next == null) {
            head = null;
            return ;
        }
        Node temp = head;
        head = temp.next;
        head.prev = null;
    }

    public void reverseADLL() {
        if(head == null || head.next == null) {
            System.out.println("LL will remain same!");
            return ;
        }
    }

    
}


public class InsertNodeBeforeHeadInDLL {
    public static void main(String[] args) {
        DoublyLL ll = new DoublyLL();
        ll.insertNodeBeforeHead(1);
        ll.insertNodeBeforeHead(2);
        ll.insertNodeBeforeHead(3);
        ll.insertNodeBeforeHead(4);
        ll.display();
    }
}