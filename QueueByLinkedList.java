class Link {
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

class LinkedList {
    private Link first;
    private Link last;

    public LinkedList() {// Constructor to initialize the linked list
        this.first = null;
        this.last = null;
    }

    public boolean isEmpty() {
        return (first == null);
    }

    public void insertLast(int data) {// Method to insert a new node at the end of the list
        Link newLink = new Link(data);
        if (isEmpty()) {
            first = newLink;// If the list is empty, update the first reference to point to the new node
        } else {
            last.next = newLink;// Update the next reference of the current last node to point to the new node
        }
        last = newLink;// Update the last reference to point to the new node
    }

    public Link deleteFirst() {// Method to delete the first node of the list and return it
        if (isEmpty()) {
            System.out.println("List is empty. Cannot delete.");
            return null;
        }
        Link temp = first;// Store the reference to the first node before deleting it
        if (first.next == null) { // If there is only one node in the list, update last reference as well
            last = null;
        }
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

    public void displayList() {
        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
        System.out.println();
    }

}

public class QueueByLinkedList {
    private LinkedList theList;

    public QueueByLinkedList() {// Constructor to initialize the queue
        this.theList = new LinkedList();
    }

    public boolean isEmpty() {
        return theList.isEmpty();
    }

    public void insert(int data) {// Method to insert a new element at the end of the queue
        theList.insertLast(data);
    }

    public Link delete() {// Method to delete an element from the front of the queue and return it
        return theList.deleteFirst();
    }

    public void Find(int key) {
        theList.Find(key);
    }

    public void displayQueue() {
        System.out.println("Queue (front-->rear): ");
        theList.displayList();
    }
    
}