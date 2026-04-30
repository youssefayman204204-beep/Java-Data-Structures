public class PriorityQueue {
    private int arr[];  
    private int nElems;

    public PriorityQueue(int s){ // constructor
        arr = new int[s];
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
        int i;
        for (i = nElems - 1; i >= 0; i--) {
            if (value > arr[i]) {
                arr[i + 1] = arr[i]; // shift elements to the right
            } else {
                break;
            }
        }
        arr[i + 1] = value; // insert value at the correct position
        nElems++;
    }

    public int Dequeue(){ // remove value from the front of the queue
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return-1;
        }
        return arr[--nElems]; // remove and return the highest priority element
    }

    public int PeekFront(){ // peek at the front value of the queue
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return-1;
        }
        return arr[nElems - 1]; // peek at the highest priority element
    }
}
