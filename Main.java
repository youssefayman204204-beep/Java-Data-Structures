public class Main {
    public static void main(String[] args) {
        ArrOP arr = new ArrOP(10);
        arr.insert("Kareem", "Zaki", 22);
        arr.insert("Ahmed", "Ali", 25);
        arr.insert("Omar", "Hassan", 30);
        arr.insert("Sara", "Mohamed", 28);
        arr.insert("Mona", "Sayed", 24);

        System.out.println("Before Sorting:");
        arr.display();

        arr.BubbleSort();
        System.out.println("After Bubble Sort:");
        arr.display();

        arr.SelectionSort();
        System.out.println("After Selection Sort:");
        arr.display();

        arr.InsertionSort();
        System.out.println("After Insertion Sort:");
        arr.display();

        String searchKey = "Ali";
        Person foundPerson = arr.Find(searchKey);
        if (foundPerson != null) {
            System.out.println("Found Person with last name '" + searchKey + "':");
            foundPerson.displayPerson();
        } else {
            System.out.println("Person with last name '" + searchKey + "' not found.");
        }

        String deleteKey = "Hassan";
        System.out.println("Deleting Person with last name '" + deleteKey + "':");
        arr.delete(deleteKey);

        System.out.println("After Deletion:");
        arr.display();
    }
}
