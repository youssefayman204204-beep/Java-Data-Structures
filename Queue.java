// this is a template for the Queue class. Simple Queue implementation using an array.
public class Queue {
    private int[] arr; // array to hold queue elements
    private int nElems; // number of elements in queue
    private int Size ; // size of the queue

    public Queue(int s){ // constructor
        arr = new int[s];
        nElems = 0;
        Size = s;
    }

    public boolean isEmpty(){ // check if queue is empty
        return nElems == 0;
    }

    public boolean isFull(){ // check if queue is full
        return nElems == Size;
    }

    public void Enqueue(int value){ // add value to the end of the queue
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        arr[nElems++] = value;
    }

    public int Dequeue(){ // remove value from the front of the queue
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return-1;
        }
        int temp = arr[0];
        for (int i = 0; i < nElems - 1; i++) {
            arr[i] = arr[i + 1];
        }
        nElems--;
        return temp;
    }

    public int Peek(){ // peek at the front value of the queue
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return-1;
        }
        return arr[0];
    }


}
