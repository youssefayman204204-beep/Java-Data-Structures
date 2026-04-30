public class QuickSort {
    private int[] array;
    private int nElems;

    public QuickSort(int max) {
        array = new int[max];
        nElems = 0;
    }

    public void insert(int value) {
        array[nElems] = value;
        nElems++;
    }

    public void display() {
        for (int i = 0; i < nElems; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public void quickSort() {
        recQuickSort(0, nElems - 1);
    }

    private void recQuickSort(int left, int right) {
        if (left >= right) {
            return;
        }
        int pivot = array[right];
        int partitionIndex = partition(left, right, pivot);
        recQuickSort(left, partitionIndex - 1);
        recQuickSort(partitionIndex + 1, right);
    }

    private int partition(int left, int right, int pivot) {
        int leftPtr = left - 1;
        int rightPtr = right;

        while (true) {
            while (array[++leftPtr] < pivot) {
                // do nothing
            }
            while (rightPtr > 0 && array[--rightPtr] > pivot) {
                // do nothing
            }
            if (leftPtr >= rightPtr) {
                break;
            } else {
                swap(leftPtr, rightPtr);
            }
        }
        swap(leftPtr, right);
        return leftPtr;
    }

    private void swap(int index1, int index2) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }
}
