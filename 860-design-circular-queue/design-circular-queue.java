class MyCircularQueue {

    int arr[];
    int front;
    int rear;
    int capacity;
    int canAdd;

    public MyCircularQueue(int k) {
        arr = new int[k];
        front = -1;
        rear = -1;
        capacity = k;
        canAdd = 0;
    }

    public boolean enQueue(int val) {
        if (canAdd == capacity) {
            System.out.println("Queue is full");
            return false;
        }
        if (front == -1) {
            front = 0;
        }
        rear = (rear+1)%capacity;
        arr[rear] = val;
        canAdd++;
        return true;
    }

    public boolean deQueue() {
        if (canAdd==0) {
            System.out.println("Queue is empty");
            return false;
        }
        System.out.println("Removed: " + arr[front]);
        front = (front + 1) % capacity;
        canAdd--;
        return true;
    }

    public int Front() {
        if (canAdd == 0) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }

    public int Rear() {
        if (canAdd == 0) return -1;
        return arr[rear];
    }

    public boolean isEmpty() {
        return canAdd == 0;
    }

    public boolean isFull() {
        if(canAdd == capacity) return true;
        return false;
    }
}
