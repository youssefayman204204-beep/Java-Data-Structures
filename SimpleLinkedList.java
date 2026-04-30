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
public class SimpleLinkedList { // Singly Linked List implementation
    private Link first;

    public SimpleLinkedList() {// Constructor to initialize the linked list
        this.first = null;
    }

    public boolean isEmpty() {
        return (first == null);
    }

    public void insertFirst(int data) {// Constructor to insert a new node at the beginning of the list
        Link newLink = new Link(data);
        newLink.next = first;//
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

    public void displayList() {
        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
        System.out.println();
    }
    
}