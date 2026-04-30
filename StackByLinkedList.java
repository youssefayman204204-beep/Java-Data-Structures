class Link{
    int data;
    Link next;

    public Link(int data) {// Constructor to initialize the link with data
        this.data = data;
        this.next = null;
    }
    
    public void displayLink() {
        System.out.print(data + " ");
    }
}

class LinkedList{
    private Link first;

    public LinkedList() {// Constructor to initialize the linked list
        this.first = null;
    }

    public boolean isEmpty() {
        return (first == null);
    }

    public void insertFirst(int data) {// Method to insert a new node at the beginning of the list
        Link newLink = new Link(data);
        newLink.next = first;// Update the next reference of the new node to point to the current first node
        first = newLink;// Update the first reference to point to the new node
    }

    public Link deleteFirst() {// Method to delete the first node of the list and return it
        if (isEmpty()) {
            System.out.println("List is empty. Cannot delete.");
            return null;
        }
        Link temp = first;// Store the reference to the first node before deleting it
        first = first.next;// Update the first reference to point to the next node, effectively removing the first node from the list
        return temp;// Return the deleted node
    }

     public void Find(int key) {
        Link current = first;
        while (current != null) {
            if(current.data == key){
                System.out.println("Found the value: " + current.data);
                return;
            }
            current = current.next;
        }
        System.out.println("Value not found in the list.");
     }

}

public class StackByLinkedList {
    private LinkedList theList;

    public StackByLinkedList() {// Constructor to initialize the stack
        this.theList = new LinkedList();
    }

    public void push(int data) {// Method to push an element onto the stack
        theList.insertFirst(data);
    }

    public Link pop() {// Method to pop an element from the stack and return it
        return theList.deleteFirst();
    }

    public void peek() {// Method to peek at the top element of the stack without removing it
        if (theList.isEmpty()) {
            System.out.println("Stack is empty. Cannot peek.");
            return;
        }
        System.out.println("Top element: " + theList.deleteFirst().data);
    }

    public boolean isEmpty() {
        return theList.isEmpty();
    }

    public void displayStack() {// Method to display the elements in the stack
        System.out.print("Stack (top to bottom): ");
        theList.Find(0); // This will display all elements in the stack
    }
}
