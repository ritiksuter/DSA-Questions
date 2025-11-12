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
    Node head;

    public void insertInEnd(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
            return ;
        }
        Node temp = head;
        while(temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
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

    public static LinkedList add2(LinkedList l1, LinkedList l2) {
        Node p1 = l1.head;
        Node p2 = l2.head;
        LinkedList result = new LinkedList();

        int carry = 0;

        while (p1 != null || p2 != null || carry > 0) {
            int sum = carry;

            if(p1 != null) {
                sum += p1.data;
                p1 = p1.next;
            }

            if(p2 != null) {
                sum += p2.data;
                p2 = p2.next;
            }

            carry = sum / 10;
            result.insertInEnd(sum % 10);
        }
        return result;
    }

    public void add2(Node ll1, Node ll2) {
        Node dummyNode = new Node(-1);
        Node current = dummyNode;
        Node temp1 = ll1;
        Node temp2 = ll2;

        int carry = 0;

        while(temp1 != null || temp2 != null) {
            int sum = carry;

            if(temp1 != null) {
                sum += temp1.data;
                temp1 = temp1.next;
            }

            if(temp2 != null) {
                sum += temp2.data;
                temp2 = temp2.next;
            }

            Node newNode = new Node(sum % 10);
            carry = sum / 10;

            current.next = newNode;
            current = current.next;
        }
        if(carry > 0) {
            Node newNode = new Node(carry);
            current.next = newNode;
        }
        head = dummyNode.next;
    }

    public void sort0s1s2s() {
        if(head == null){
            System.out.println("LL is Empty!");
            return ;
        }

        Node zeroNode = new Node(-1);
        Node oneNode = new Node(-1);
        Node twoNode = new Node(-1);

        Node zero = zeroNode;
        Node one = oneNode;
        Node two = twoNode;
        Node temp = head;

        while(temp != null) {
            if(temp.data == 0) {
                zero.next = temp;
                zero = zero.next;
            }
            else if(temp.data == 1) {
                one.next = temp;
                one = one.next;
            }
            else {
                two.next = temp;
                two = two.next;
            }
            temp = temp.next;
        }
        head = zeroNode.next;
        zero.next = oneNode.next != null ? (oneNode.next) : (twoNode.next);
        one.next = twoNode.next;
        two.next = null;
    }

    public void oddEven() {
        Node odd = head;
        Node even = head.next;
        Node evenHead = head.next;

        while(odd != null && odd.next != null) {
            odd.next = odd.next.next;
            even.next = even.next.next;
            odd = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
    }

    public void removeNthNodeFromEndOfLL(int k) {
        Node temp = head;
        int count = 0;

        while(temp != null) {
            temp = temp.next;
            count = count + 1;
        }

        int diff = count - k;
        Node temp2 = head;
        int i = 1;

        while(i != diff) {
            temp2 = temp2.next;
            i++;
        }

        temp2.next = temp2.next.next;
    }

    public void removeNthNodeFromEndOfLL2(int k) {
        Node slow = head;
        Node fast = head;

        for (int i = 1; i <= k; i++) {
            fast = fast.next;
        }
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
    }

    public void reverseALinkedList() {
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node front = current.next;
            current.next = prev;
            prev = current;
            current = front;
        }
        head = prev;
    }

    public Node reverseLL(Node head) {
        Node prev = null;
        Node temp = head;

        while(temp != null) {
            Node front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        return prev;
    }

    public boolean checkIfLinkedListIsPalindrome() {
        if (head == null || head.next == null) return true;

        Node slow = head;
        Node fast = head;

        while (fast.next != null &&  fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        Node reverseSecondHalf = reverseLL(slow.next);

        Node firstHalfHead = head;
        Node secondHalfHead = reverseSecondHalf;

        while (secondHalfHead != null) {
            if(firstHalfHead.data != secondHalfHead.data) {
                reverseLL(reverseSecondHalf);
                return false;
            }
            firstHalfHead = firstHalfHead.next;
            secondHalfHead = secondHalfHead.next;
        }
        reverseLL(reverseSecondHalf);
        return true;
    }

    public void addOneNumberToLL() {
        Node newHead = reverseLL(head);
        int carry = 1;
        Node dummyNode = new Node(-1);
        Node curr = dummyNode;

        Node temp = newHead;

        while (temp != null) {
            int sum = carry;

            sum += temp.data;

            Node newN = new Node(sum % 10);
            carry = sum / 10;

            curr.next = newN;
            curr = curr.next;

            temp = temp.next;
        }
        if(carry > 0) {
            Node newNode = new Node(carry);
            curr.next = newNode;
        }
        Node originalResult = reverseLL(dummyNode.next);
        head = originalResult;
    }

    public static Node intersectionPoint(Node head1, Node head2) {
        Node h1 = head1;
        Node h2 = head2;

        while(h1 != h2) {
            h1 = h1.next;
            h2 = h2.next;

            if(h1 == h2) return h1;

            if(h1 == null) h1 = head2;
            if(h2 == null) h2 = head1;
        }
        return h1;
    }

    public int findMiddleElementOfLL() {
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }

    public boolean detectLoopInLL() {
        Node slow = head;
        Node fast = head;

        while(slow != fast) {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) {
                return true;
            }
        }
        return false;
    }

    public int findLengthOfLoopInLL() {
        Node slow = head;
        Node fast = head;

        while(slow != fast) {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) {
                int count = 1;
                fast = fast.next;
                while(fast != slow) {
                    count++;
                    fast = fast.next;
                }
                return count;
            }
        }
        return 0;
    }

    public void deleteTheMiddleNode() {
        Node slow = new Node(-1);
        Node fast = head;
        slow.next = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
    }

    public int findTheStartingPointInLoopedLL() {
        Node slow = head;
        Node fast = head;

        while(slow != head) {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) {
                slow = head;
                while(slow != fast) {
                    fast = fast.next;
                }
                return fast.data;
            }
        }
        return -1;
    }

    public void reverseKGroupLL(int k) {
        Node temp = head;

        Node prevLast = null;

        while(temp != null) {
            Node kthNode = getKthNode(temp, k);
            if(kthNode == null) {
                if(prevLast != null) prevLast.next = temp;
                break ;
            }
            Node nextNode = kthNode.next;
            kthNode.next = null;
            reverseKLL(temp);
            if(temp == head) head = kthNode;
            else {
                prevLast.next = kthNode;
            }
            prevLast = temp;
            temp = nextNode;
        }
    }

    public Node getKthNode(Node temp, int k) {
        k -= 1;
        while (temp != null && k > 0) {
            k--;
            temp = temp.next;
        }
        return temp;
    }

    public Node reverseKLL(Node head) {
        Node prev = null;
        Node current = head;

        while(current != null) {
            Node front = current.next;
            current.next = prev;
            prev = current;
            current = front;
        }
        return prev;
    }

    public void rotateLL(int k) {
        // if(head == null || k == 0) head = head;
        Node tail = head;
        int len = 1;

        while(tail.next != null) {
            len = len + 1;
            tail = tail.next;
        }
        // if(k % len == 0) head = head;
        k = k % len;
        tail.next = head;
        Node newLastNode = findNthNode(head, len-k);
        head = newLastNode.next;
        newLastNode.next = null;
    }

    public Node findNthNode(Node temp, int k) {
        int cnt = 1;
        while(temp != null) {
            if(cnt == k) return temp;
            cnt++;
            temp = temp.next;
        }
        return temp;
    }

    public void mergeSortedLL(LinkedList l1, LinkedList l2) {
        Node h1 = l1.head;
        Node h2 = l2.head;
        Node dummyNode = new Node(-1);
        Node temp = dummyNode;

        while(h1 != null && h2 != null) {
            if(h1.data <= h2.data) {
                temp.next = h1;
                temp = h1;
                h1 = h1.next;
            }
            else {
                temp.next = h2;
                temp = h2;
                h2 = h2.next;
            }
        }
        if(h1 != null) temp.next = h1;
        else temp.next = h2;

        head = dummyNode.next;
    }
}

public class AllQues {
    public static void main(String[] args) {
        // LinkedList ll1 = new LinkedList();
        // ll1.insertInEnd(3);
        // ll1.insertInEnd(5);
        // ll1.display();
        // LinkedList ll2 = new LinkedList();
        // ll2.insertInEnd(4);
        // ll2.insertInEnd(5);
        // ll2.insertInEnd(9);
        // ll2.insertInEnd(9);
        // ll2.display();
        // LinkedList result = new LinkedList();
        // result.add2(ll1.head, ll2.head);
        // result.display();


        // LinkedList ll = new LinkedList();
        // ll.insertInEnd(1);
        // ll.insertInEnd(2);
        // ll.insertInEnd(3);
        // ll.insertInEnd(4);
        // ll.insertInEnd(5);
        // ll.display();
        // ll.oddEven();
        // ll.display();


        // LinkedList ll = new LinkedList();
        // ll.insertInEnd(1);
        // ll.insertInEnd(0);
        // ll.insertInEnd(1);
        // ll.insertInEnd(2);
        // ll.insertInEnd(0);
        // ll.insertInEnd(2);
        // ll.insertInEnd(1);
        // ll.display();
        // ll.sort0s1s2s();
        // ll.display();


        // LinkedList ll1 = new LinkedList();
        // ll1.insertInEnd(3);
        // ll1.insertInEnd(1);
        // ll1.insertInEnd(4);
        // ll1.insertInEnd(6);
        // ll1.insertInEnd(2);
        // LinkedList ll2 = new LinkedList();
        // ll2.insertInEnd(1);
        // ll2.insertInEnd(2);
        // ll2.insertInEnd(4);
        // ll2.insertInEnd(5);
        // ll2.insertInEnd(4);
        // ll2.insertInEnd(6);
        // ll2.insertInEnd(2);
        // ll1.display();
        // ll2.display();

        // System.out.println(LinkedList.intersectionPoint(ll1.head, ll2.head));


        // LinkedList ll = new LinkedList();
        // ll.insertInEnd(1);
        // ll.insertInEnd(2);
        // ll.insertInEnd(3);
        // ll.insertInEnd(4);
        // ll.insertInEnd(5);
        // // ll.insertInEnd(6);
        // ll.display();
        // // System.out.println(ll.findMiddleElementOfLL());
        // // System.out.println(ll.detectLoopInLL());
        // // System.out.println(ll.findLengthOfLoopInLL());
        // // ll.deleteTheMiddleNode();
        // // ll.reverseKGroupLL(3);
        // // ll.display();

        // ll.rotateLL(2);
        // ll.display();


        LinkedList ll1 = new LinkedList();
        LinkedList ll2 = new LinkedList();
        ll1.insertInEnd(2);
        ll1.insertInEnd(4);
        ll1.insertInEnd(8);
        ll1.insertInEnd(10);
        ll1.display();
        ll2.insertInEnd(1);
        ll2.insertInEnd(3);
        ll2.insertInEnd(3);
        ll2.insertInEnd(6);
        ll2.insertInEnd(11);
        ll2.insertInEnd(14);
        ll2.display();

        LinkedList result = new LinkedList();
        result.mergeSortedLL(ll1, ll2);
        result.display();
    }
}