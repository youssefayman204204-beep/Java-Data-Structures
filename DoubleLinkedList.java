class Link{
    int data;
    Link next;
    Link prev;
    public Link(int data) {// Constructor to initialize the link with data
        this.data = data;
        this.next = null;
        this.prev = null;
    }
    
    public void displayLink() {
        System.out.print(data + " ");
    }
}

public class DoubleLinkedList {
    private Link first;
    private Link last;

    public DoubleLinkedList() {// Constructor to initialize the linked list
        this.first = null;
        this.last = null;
    }

    public boolean isEmpty() {
        return (first == null);
    }
    
    public void insertFirst(int data) {// Method to insert a new node at the beginning of the list
        Link newLink = new Link(data);
        if (isEmpty()) {
            last = newLink;// If the list is empty, update the last reference to point to the new node
        } else {
            first.prev = newLink;// Update the previous reference of the current first node to point to the new node
        }
        newLink.next = first;// Update the next reference of the new node to point to the current first node
        first = newLink;// Update the first reference to point to the new node
    }

    public void insertLast(int data) {// Method to insert a new node at the end of the list
        Link newLink = new Link(data);
        if (isEmpty()) {
            first = newLink;// If the list is empty, update the first reference to point to the new node
        } else {
            last.next = newLink;// Update the next reference of the current last node to point to the new node
            newLink.prev = last;// Update the previous reference of the new node to point to the current last node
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
        } else {
            first.next.prev = null; // Update the previous reference of the second node to null
        }
        first = first.next;// Update the first reference to point to the next node, effectively removing the first node from the list
        return temp;// Return the deleted node
    }

    public Link deleteLast() {// Method to delete the last node of the list and return it
        if (isEmpty()) {
            System.out.println("List is empty. Cannot delete.");
            return null;
        }
        Link temp = last;// Store the reference to the last node before deleting it
        if (last.prev == null) { // If there is only one node in the list, update first reference as well
            first = null;
        } else {
            last.prev.next = null; // Update the next reference of the second-to-last node to null
        }
        last = last.prev;// Update the last reference to point to the previous node, effectively removing the last node from the list
        return temp;// Return the deleted node
    }

    public void insertAfter(int key, int data) {// Method to insert a new node after a node with a specific key
        Link current = first;
        while (current != null) {
            if (current.data == key) {
                Link newLink = new Link(data);
                newLink.next = current.next;
                newLink.prev = current;
                if (current.next != null) {
                    current.next.prev = newLink;
                } else {
                    last = newLink;
                }
                current.next = newLink;
                return;
            }
            current = current.next;
        }
        System.out.println("Key not found in the list.");
    }

    public void deleteKey(int key) {// Method to delete a node with a specific key
        Link current = first;
        while (current != null) {
            if (current.data == key) {
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    first = current.next; // Deleting the first node
                }
                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    last = current.prev; // Deleting the last node
                }
                return;
            }
            current = current.next;
        }
        System.out.println("Key not found in the list.");
    }

    public void Find(int key) {// Method to find a node with a specific key
        Link current = first;
        while (current != null) {
            if (current.data == key) {
                System.out.println("Found the value: " + current.data);
                return;
            }
            current = current.next;
        }
        System.out.println("Value not found in the list.");
    }

    public void displayForward() {// Method to display the list from first to last
        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
        System.out.println();
    }

    public void displayBackward() { // Method to display the list from last to first
        Link current = last;
        while (current != null) {
            current.displayLink();
            current = current.prev;
        }
        System.out.println();
    }  
}
