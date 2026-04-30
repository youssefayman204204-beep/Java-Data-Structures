public class Deque {
    private int[] arr; // array to hold deque elements
    private int front; // index of the front element
    private int rear; // index of the rear element
    private int nElems; // number of elements in deque
    private int Size ; // size of the deque

    public Deque(int s){ // constructor
        arr = new int[s];
        front = 0;
        rear = -1;
        nElems = 0;
        Size = s;
    }

    public boolean isEmpty(){ // check if deque is empty
        return nElems == 0;
    }

    public boolean isFull(){ // check if deque is full
        return nElems == Size;
    }

    public void EnqueueFront(int value){ // add value to the front of the deque
        if (isFull()) {
            System.out.println("Deque is full");
            return;
        }
        front = (front - 1 + Size) % Size; // circular decrement
        arr[front] = value;
        nElems++;
    }

    public void EnqueueRear(int value){ // add value to the rear of the deque
        if (isFull()) {
            System.out.println("Deque is full");
            return;
        }
        rear = (rear + 1) % Size; // circular increment
        arr[rear] = value;
        nElems++;
    }

    public int DequeueFront(){ // remove value from the front of the deque
        if (isEmpty()) {
            System.out.println("Deque is Empty");
            return-1;
        }
        int temp = arr[front];
        front = (front + 1) % Size; // circular increment
        nElems--;
        return temp;
    }

    public int DequeueRear(){ // remove value from the rear of the deque
        if (isEmpty()) {
            System.out.println("Deque is Empty");
            return-1;
        }
        int temp = arr[rear];
        rear = (rear - 1 + Size) % Size; // circular decrement
        nElems--;
        return temp;
    }

    public int PeekFront(){ // peek at the front value of the deque
        if (isEmpty()) {
            System.out.println("Deque is Empty");
            return-1;
        }
        return arr[front];
    }

    public int PeekRear(){ // peek at the rear value of the deque
        if (isEmpty()) {
            System.out.println("Deque is Empty");
            return-1;
        }
        return arr[rear];
    }
}
