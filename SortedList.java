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

public class SortedList {
    private Link first;

    public SortedList() {// Constructor to initialize the linked list
        this.first = null;
    }

    public void insert(int data) {// Method to insert a new node in sorted order
        Link newLink = new Link(data);
        Link current = first;
        Link previous = null;

        while (current != null && current.data < data) {
            previous = current;
            current = current.next;
        }

        if (previous == null) {
            first = newLink;
        } else {
            previous.next = newLink;
        }
        newLink.next = current;
    }

    public Link delete(int key) {// Method to delete a node with the specified key and return it
        Link current = first;
        Link previous = null;

        while (current != null && current.data < key) {
            previous = current;
            current = current.next;
        }

        if (current == null || current.data != key) {
            System.out.println("Value not found in the list.");
            return null;
        }

        if (previous == null) {
            first = current.next;
        } else {
            previous.next = current.next;
        }
        return current;
    }

    public void Find(int key) {// Method to find a node with the specified key
        Link current = first;
        while (current != null && current.data < key) {
            current = current.next;
        }
        if (current != null && current.data == key) {
            System.out.println("Found the value: " + current.data);
        } else {
            System.out.println("Value not found in the list.");
        }
     }

    public void displayList() {// Method to display the list from first to last
        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
        System.out.println();
    }

}
