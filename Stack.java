public class Stack { 
    private int[] arr;// array to hold stack elements
    private int nElems;// number of elements in stack
    private int top;// top of stack

    public Stack(int size){ // constructor
        arr = new int[size];
        nElems = 0;
        top = -1;
    }

    public boolean isEmpty(){// check if stack is empty
        return top == -1;
    }

    public boolean isFull(){ // check if stack is full
        return top == nElems;
    }

    public void Push(int value){// push value onto stack
        if (isFull()) {
            System.out.println("Stack is full");
            return;
        }
        arr[++top] = value;
        nElems++;
    }

    public int Pup(){// pop value from stack
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return-1;
        }
        return arr[top--];
    }

    public int Peek(){// peek at the top value of the stack
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return-1;
        }
        return arr[top];
    }
}