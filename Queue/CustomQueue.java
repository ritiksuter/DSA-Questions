public class CustomQueue {
    private int[] queue;
    private int front, rear, capacity, size;

    CustomQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full! Can't enqueue " + data);
            return;
        }
        rear = (rear + 1) % capacity;
        queue[rear] = data;
        size++;
        System.out.println(data + " enqueued.");
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Can't dequeue.");
            return -1;
        }
        int removed = queue[front];
        front = (front + 1) % capacity;
        size--;
        System.out.println(removed + " dequeued.");
        return removed;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Nothing to peek.");
            return -1;
        }
        return queue[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }
        System.out.print("Queue Elements : ");
        for (int i = 0; i < size; i++) {
            System.out.print(queue[(front + i) % capacity] + " ");
        }
        System.out.println();
    }

    public void clear() {
        front = 0;
        rear = -1;
        size = 0;
        System.out.println("Queue cleared.");
    }

    public boolean contains(int data) {
        for (int i = 0; i < size; i++) {
            if (queue[(front + i) % capacity] == data)
                return true;
        }
        return false;
    }

    public static void main(String[] args) {
        CustomQueue myQueue = new CustomQueue(5);
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);
        myQueue.enqueue(40);
        myQueue.enqueue(50);
        myQueue.display();
        myQueue.size();
        myQueue.dequeue();
        myQueue.dequeue();
        myQueue.display();

        System.out.println("Peek: " + myQueue.peek());
        System.out.println("Queue size: " + myQueue.size());
        System.out.println("Is queue empty? " + myQueue.isEmpty());
        System.out.println("Is queue full? " + myQueue.isFull());
        System.out.println("Contains 30? " + myQueue.contains(30));
        System.out.println("Contains 100? " + myQueue.contains(100));

        myQueue.clear();
        myQueue.display();
    }
}