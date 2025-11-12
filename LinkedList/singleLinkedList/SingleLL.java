package singleLinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }

    Node(int data, Node next) {
        this.data = data;
        this.next = next;
    }
}

class LinkedList {
    Node head = null;


    public void display() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void insertAtLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = null;
    }

    public void insertAtPosition(int position, int data) {
        if (position < 1) {
            System.out.println("Invalid position!");
            return;
        }

        if (position == 1) {
            insertAtBeginning(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;

        for (int i = 1; i < position - 1; i++) {
            if (temp == null) {
                System.out.println("Position out of bounds!");
                return;
            }
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void deleteByValue(int val) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.data == val) {
            head = head.next;
            return;
        }

        Node temp = head;
        Node prev = null;

        while(temp.data != val) {
            prev = temp;
            temp = temp.next;
        }
        prev.next = temp.next;
    }

    public void deleteFromBeginning() {
        if(head == null) {
            System.out.println("Can't delete the items, empty list");
            return ;
        }
        head = head.next;
    }

    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;
        while(temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    public boolean search(int val) {
        Node temp = head;
        while (temp != null) {
            if(temp.data == val) {
                return true;
            }
            temp = temp. next;
        }
        return false;
    }

    public void reverseLL() {
        Node prev = null;
        Node curr = head;
        Node next = null;

        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }
}

public class SingleLL {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        // ll.insertAtBeginning(10);
        // ll.insertAtBeginning(20);
        // ll.insertAtBeginning(30);
        // ll.insertAtBeginning(40);

        ll.insertAtLast(50);
        ll.insertAtLast(60);
        ll.insertAtLast(70);
        ll.insertAtLast(80);
        ll.insertAtLast(90);

        // ll.insertAtPosition(1, 10);

        // ll.deleteByValue(60);

        // ll.deleteFromBeginning();

        // ll.deleteFromEnd();

        // System.out.println(ll.search(90));

        ll.reverseLL();

        ll.display();
    }
}