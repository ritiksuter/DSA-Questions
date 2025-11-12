package doubleLinkedList;

class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
    Node(int data, Node prev, Node next) {
        this.data = data;
        this.prev = prev;
        this.next = next;
    }
}

class DoubleLinkedList {
    Node head;

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
            return ;
        }
        Node temp = head;
        while(temp.next != null) {
            temp = temp.next;
        }
        newNode.prev = temp;
        temp.next = newNode;
    }

    public void reverseLL() {
        if(head == null || head.next == null) {
            System.out.println("Doubly linked list is empty!");
            return ;
        }

        Node prev = null;
        Node current = head;

        while(current != null) {
            prev = current.prev;
            current.prev = current.next;
            current.next = prev;
            current = current.prev;

            if(prev != null) {
                head = prev.prev;
            }
        }

    }

    public void display() {
        if(head == null) {
            System.out.println("Doubly Linked list is empty!");
            return ;
        }
        Node temp = head;

        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }
}

public class ReverseDLL {
    public static void main(String[] args) {
        DoubleLinkedList ll = new DoubleLinkedList();
        ll.insertAtEnd(10);
        ll.insertAtEnd(20);
        ll.insertAtEnd(30);
        ll.insertAtEnd(40);
        ll.insertAtEnd(50);
        ll.insertAtEnd(60);
        ll.display();
        ll.reverseLL();
        ll.display();
    }
}