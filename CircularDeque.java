
class CircularDeque {
    int[] arr;
    int front, rear, size, capacity;

    public CircularDeque(int k) {
        capacity = k;
        arr = new int[k];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean insertLast(int value) {
        if (size == capacity) return false;
        rear = (rear + 1) % capacity;
        arr[rear] = value;
        size++;
        return true;
    }

    public int getFront() {
        return size == 0 ? -1 : arr[front];
    }

    public static void main(String[] args) {
        CircularDeque dq = new CircularDeque(3);
        dq.insertLast(1);
        System.out.println(dq.getFront());
    }
}
