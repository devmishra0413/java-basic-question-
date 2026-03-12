public class Main {
    static class Queue {
        int arr[];
        int size;
        int rear;

        Queue(int size) {
            arr = new int[size];
            this.size = size;
            rear = -1;
        }

        boolean isEmpty() {
            return rear == -1;
        }

        void enqueue(int data) {
            if (rear == size - 1) {
                System.out.println("Queue is full");
                return;
            }
            arr[++rear] = data;
        }

        int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int front = arr[0];
            for (int i = 0; i < rear; i++) {
                arr[i] = arr[i + 1];
            }
            rear--;
            return front;
        }

        int peek() {
            if (isEmpty()) return -1;
            return arr[0];
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Front element: " + q.peek());
        System.out.println("Removed: " + q.dequeue());
        System.out.println("Front after removal: " + q.peek());
    }
}
        