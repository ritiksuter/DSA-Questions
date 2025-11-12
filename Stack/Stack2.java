class Stack {
    int maxSize;
    int top;
    int[] stack;

    Stack(int size) {
        maxSize = size;
        stack = new int[maxSize];
        top = -1;
    }

    public void push(int value) {
        if(isFull()) {
            System.out.println("Stack is full, can't insert elements in this!");
            return ;
        }
        stack[++top] = value;
    }

    public int pop() {
        if(isEmpty()) {
            System.out.println("Stack is Empty, Can't delete the elements from the array.");
            return -1;
        }
        return stack[top--];
    }

    public int peek() {
        if(isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        }
        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == maxSize - 1;
    }

    public void display() {
        if(isEmpty()) {
            System.out.println("Stack is empty can't print elements");
            return ;
        }

        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class StackUsingLL {
    Node head;

    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public int pop() {
        if(head == null) {
            return -1;
        }
        int val = head.data;
        head = head.next;
        return val;
    }

    public int peek() {
        if(head == null) {
            return -1;
        }
        return head.data;
    }

    public void display() {
        if(head == null) {
            return ;
        }
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}

public class Stack2 {
    public static void main(String[] args) {
        // Stack st = new Stack(5);
        // st.push(10);
        // st.push(20);
        // st.push(30);
        // st.push(40);
        // st.display();
        // st.pop();
        // st.display();

        StackUsingLL sll = new StackUsingLL();
        sll.push(100);
        sll.push(200);
        sll.push(300);
        sll.push(400);
        sll.push(500);
        sll.display();
    }
}
