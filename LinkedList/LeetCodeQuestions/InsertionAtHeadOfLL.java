package LeetCodeQuestions;

class ListNode {
    int data;
    ListNode next;
    
    ListNode(int data) {
        this.data = data;
        this.next = null;
    }
    ListNode(int data, ListNode next) {
        this.data = data;
        this.next = next;
    }
}

class LinkedList {
    ListNode head;

    public void insertAtBeginning(int x) {
        ListNode newNode = new ListNode(x);

        if(head == null) {
            head = newNode;
            return ;
        }
        newNode.next = head;
        head = newNode;
    }

    public void display() {
        ListNode temp = head;

        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }

    public void insertAtTheEnd(int x) {
        ListNode newNode = new ListNode(x);
        if(head == null) {
            insertAtBeginning(x);
            return ;
        }
        ListNode temp = head;
        while(temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = null;
    }

    public void deleteNodeFromLL(ListNode node) {
        if(node == head) {
            head = head.next;
            return ;
        }

        if(node == null) {
            System.out.println("Something went wrong while deleting the node. Node doesn't exist!");
            return ;
        }

        ListNode temp = head;

        while(temp.next != node) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
    }

    public boolean searchKey(ListNode head, int key) {
        ListNode temp = head;

        while(temp != null) {
            if(temp.data == key) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }
}

public class InsertionAtHeadOfLL {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        // System.out.println(ll.insertAtBeginning(ll.head, 1));
        // System.out.println(ll.insertAtBeginning(ll.head, 2));
        // System.out.println(ll.insertAtBeginning(ll.head, 3));

        ll.insertAtTheEnd(1);
        ll.insertAtTheEnd(2);
        ll.insertAtTheEnd(3);
        ll.insertAtTheEnd(4);
        // ll.deleteNodeFromLL(ll.head.next.next.next);
        ll.display();
        System.out.println((ll.searchKey(ll.head, 5)));
    }
}
