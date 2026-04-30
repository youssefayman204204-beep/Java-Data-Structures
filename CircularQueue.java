public class CircularQueue {
    private int arr[];  
    private int Front;
    private int Rear;
    private int nElems;

    public CircularQueue(int s){ // constructor
        arr = new int[s];
        Front = 0;
        Rear = -1;
        nElems = 0;
    }

    public boolean isEmpty(){ // check if queue is empty
        return nElems == 0;
    }

    public boolean isFull(){ // check if queue is full
        return nElems == arr.length;
    }

    public void Enqueue(int value){ // add value to the end of the queue
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        Rear = (Rear + 1) % arr.length; // circular increment
        arr[Rear] = value;
        nElems++;
    }

    public int Dequeue(){ // remove value from the front of the queue
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return-1;
        }
        int temp = arr[Front];
        Front = (Front + 1) % arr.length; // circular increment
        nElems--;
        return temp;
    }

    public int PeekFront(){ // peek at the front value of the queue
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return-1;
        }
        return arr[Front];
    }

    public int PeekRear(){ // peek at the rear value of the queue
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return-1;
        }
        return arr[Rear];
    }
}