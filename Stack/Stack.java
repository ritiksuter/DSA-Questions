class MyStack {
    private int[] stack;
    private int top;
    private int capacity;

    public MyStack(int size) {
        stack = new int[size];
        capacity = size;
        top = -1;
    }
    public void push(int value) {
        if(top == capacity - 1) {
            System.out.println("Stack Overflow");
            return ;
        }
        stack[++top] = value;
    }
    public int pop() {
        if(isEmpty()) {
            System.out.println("Stack underflow");
            return -1;
        }
        return stack[top--];
    }
    public int peek() {
        if(isEmpty()) return -1;
        return stack[top];
    }
    public boolean isEmpty() {
        return top == -1;
    }

    public void display() {
        System.out.print("Stack :");
        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i] + ", ");
        }
        System.out.println();
    }
}

// class Node {
//     int data;
//     Node next;

//     Node(int data) {
//         this.data = data;
//         this.next = null;
//     }
// }

// class LinkedListStack {
//     private Node top;

//     public LinkedListStack() {
//         top = null;
//     }

//     public void push(int value) {
//         Node newNode = new Node(value);
//         newNode.next = top;
//         top = newNode;
//     }

//     public int pop() {
//         if(isEmpty()) {
//             System.out.println("Stack Underflow");
//             return -1;
//         }
//         int popped = top.data;
//         top = top.next;
//         return popped;
//     }

//     public int peek() {
//         if(isEmpty()) {
//             System.out.println("Stack is empty");
//             return - 1;
//         }
//         return top.data;
//     }

//     public boolean isEmpty() {
//         return top == null;
//     }

//     public void display() {
//         if(isEmpty()) {
//             System.out.println("Stack is empty!");
//             return ;
//         }
//         Node temp = top;
//         System.out.print("Stack : ");
//         while(temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }
//         System.out.println("NULL");
//     }
// }


class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class DLLStack {
    private Node top;

    public DLLStack() {
        this.top = null;
    }

    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        if(top != null) {
            top.prev = newNode;
        }
        top = newNode;
    }

    public int pop() {
        if(isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int popped = top.data;
        top = top.next;

        if(top != null) top.prev = null;

        return popped;
    }

    public int peek() {
        if(isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        }
        return top.data;
    }
    public boolean isEmpty() {
        return top == null;
    }

    public void display() {
        if(isEmpty()) {
            System.out.println("Stack is Empty!");
            return ;
        }
        Node temp = top;
        while(temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}


public class Stack {
    public static void main(String[] args) {
        // System.out.println("Using Array : ");
        // MyStack stack = new MyStack(5);
        // stack.push(1);
        // stack.push(2);
        // stack.push(3);
        // stack.display();
        // System.out.println("Popped : " + stack.pop());
        // System.out.println("Top : " + stack.peek());
        // System.out.println("Is Empty : " + stack.isEmpty());
        // stack.display();

        // System.out.println("\n\n\n");

        // System.out.println("Using Linked-List : ");
        // LinkedListStack lls = new LinkedListStack();
        // lls.push(10);
        // lls.push(20);
        // lls.push(30);
        // lls.push(40);
        // lls.display();
        // lls.pop();
        // lls.display();
        // System.out.println(lls.peek());
        // System.out.println(lls.isEmpty());
        // lls.display();



        DLLStack dls = new DLLStack();
        dls.push(10);
        dls.push(20);
        dls.push(30);
        dls.push(40);
        dls.display();
        System.out.println(dls.peek());
        System.out.println(dls.pop());
        System.out.println(dls.isEmpty());
        dls.display();
    }
}
