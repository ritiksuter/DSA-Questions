package doubleLinkedList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }

    Node(int data, Node prev) {
        this.data = data;
        this.prev = prev;
        this.next = null;
    }

    Node(int data, Node prev, Node next) {
        this.data = data;
        this.prev = prev;
        this.next = next;
    }
}

class DLinkedList {
    Node head;

    public void display() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        if (head != null) {
            newNode.next = head;
            head.prev = newNode;
        }
        head = newNode;
        newNode.prev = null;
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        newNode.prev = temp;
        temp.next = newNode;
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
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
    }

    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        head = head.next;
        if (head != null) {
            head.prev = null;
        }
    }

    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    public void deleteByValue(int val) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.data == val) {
            deleteFromBeginning();
            return;
        }
        Node temp = head;
        while (temp != null && temp.data != val) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Value in not present in the list, we can't delete!");
            return;
        }
        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }
        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }
    }

    public boolean search(int data) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == data) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public void deleteAllOccurencesInAnDLL(int key) {
        Node temp = head;

        while(temp != null) {
            if(temp.data == key) {
                if(temp == head) head = temp.next;
                Node front = temp.next;
                Node prev = temp.prev;
                if(front != null) front.prev = prev;
                if(prev != null) prev.next = front;
                temp = front;
            }
            else {
                temp = temp.next;
            }
        }
    }
 
    public ArrayList<int[]> findPairs(int givenSum) {
        ArrayList<int[]> list = new ArrayList<int[]>();

        if(head == null) return list;

        Node start = head;
        Node end = findTail(head);

        while((start != null && end != null) && (start != end) && (start.data < end.data)) {
            if((start.data + end.data) == givenSum) {
                list.add(new int[] {start.data, end.data});

                start = start.next;
                end = end.prev;
            }
            else if((start.data + end.data) < givenSum) {
                start = start.next;
            }
            else {
                end = end.prev;
            }
        }
        return list;
    }

    private Node findTail(Node head) {
        Node temp = head;
        while(temp.next != null) {
            temp = temp.next;
        }
        return temp;
    }


    public void removeDuplicatesFromDLL() {
        Node temp = head;

        while (temp != null && temp.next != null) {
            while(temp.next != null && temp.data == temp.next.data) {
                temp.next = temp.next.next;
            }
            if(temp.next != null) temp.next.prev = temp;
            temp = temp.next;
        }
    }

}

public class DoubleLL {
    public static void main(String[] args) {
        DLinkedList ll = new DLinkedList();
        // ll.insertAtBeginning(10);
        // ll.insertAtBeginning(20);
        // ll.insertAtBeginning(30);
        // ll.insertAtEnd(10);
        // ll.insertAtEnd(30);
        // ll.insertAtEnd(40);
        // ll.insertAtEnd(50);
        // ll.insertAtPosition(2, 20);
        // ll.deleteFromBeginning();
        // ll.deleteFromEnd();
        // ll.deleteByValue(50);
        // System.out.println(ll.search(10));
        // ll.display();

        ll.insertAtEnd(1);
        ll.insertAtEnd(1);
        ll.insertAtEnd(1);
        ll.insertAtEnd(2);
        ll.insertAtEnd(2);
        ll.insertAtEnd(2);
        ll.insertAtEnd(3);
        ll.insertAtEnd(4);
        ll.display();
        // ArrayList<int[]> ans = ll.findPairs(5);
        // for (int[] pair : ans) {
            //     System.out.println(Arrays.toString(pair));
            // }
            
            ll.removeDuplicatesFromDLL();
            ll.display();
        }
}