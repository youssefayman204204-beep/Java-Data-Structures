public class ArrOP {
    private Person Arr[];
    private int nElems;
    
    public ArrOP (int max){    // Constractor
        Arr = new Person[max];
        nElems = 0;
    }

    public void insert (String f , String l , int a){   //insert of Element
        Arr[nElems]= new Person(f, l, a);
        nElems++;
    }
    
    public Person Find (String SearchKey){   //Find of Element
        int i;
        for ( i=0 ; i<nElems ; i++){
            if(Arr[i].getlast().equals(SearchKey))
                break;
        }
        if (i==nElems)
            return null;
        else
            return Arr[i];
    }
    
    public void delete (String SearchKey){ // Delete an Element
       int i;
        for ( i=0 ; i<nElems ; i++){
            if(Arr[i].getlast().equals(SearchKey))
                break;
        }
        if (i==nElems)
            System.out.println("Sorry : I didnot find this Person");
        else{
            int j ;
            for (j = i; j < nElems ; j++){
                Arr[j] = Arr[j + 1];
            }
            nElems--;
            System.out.println("Deleting Correct");
        }
    }

    public void display(){ // Display of Element
        for (int i = 0; i < nElems; i++) {
            Arr[i].displayPerson();
            System.out.println("********************");
        }
    }

    public void BubbleSort(){   // Bubble Sort
        for (int i = 0; i < nElems - 1; i++) {
            for (int j = 0; j < nElems - i - 1; j++) {
                if (Arr[j].getlast().compareTo(Arr[j + 1].getlast()) > 0) {
                    Person temp = Arr[j];
                    Arr[j] = Arr[j + 1];
                    Arr[j + 1] = temp;
                }
            }
        }
    }

    public void SelectionSort(){   // Selection Sort
        for (int i = 0; i < nElems - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < nElems; j++) {
                if (Arr[j].getlast().compareTo(Arr[minIndex].getlast()) < 0) {
                    minIndex = j;
                }
            }
            Person temp = Arr[i];
            Arr[i] = Arr[minIndex];
            Arr[minIndex] = temp;
        }
    }

    public void InsertionSort(){   // Insertion Sort
        for (int i = 1; i < nElems; i++) {
            Person key = Arr[i];
            int j = i - 1;
            while (j >= 0 && Arr[j].getlast().compareTo(key.getlast()) > 0) {
                Arr[j + 1] = Arr[j];
                j--;
            }
            Arr[j + 1] = key;
        }
    }
}