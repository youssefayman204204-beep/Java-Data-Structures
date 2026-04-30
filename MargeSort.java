public class MargeSort {
    public static void mergeSort(int[] arr, int low, int high) {
        if (low < high) {
            int mid = low + (high - low) / 2;

            mergeSort(arr, low, mid); // Sort the left half
            mergeSort(arr, mid + 1, high); // Sort the right half

            merge(arr, low, mid, high); // Merge the sorted halves
        }
    }
    // Merging two halves of the array
    private static void merge(int[] arr, int low, int mid, int high) {
        // Create temporary arrays for left and right halves
        int n1 = mid - low + 1;
        int n2 = high - mid;

        int[] left = new int[n1];
        int[] right = new int[n2];

        for (int i = 0; i < n1; i++) {// Copy data to temp arrays
            left[i] = arr[low + i];
        }
        for (int j = 0; j < n2; j++) {// Copy data to temp arrays
            right[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = low;

        while (i < n1 && j < n2) {// Merge the temp arrays back into arr
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

        while (i < n1) {// Copy the remaining elements of left[], if there are any
            arr[k++] = left[i++];
        }

        while (j < n2) {// Copy the remaining elements of right[], if there are any
            arr[k++] = right[j++];
        }
    }

    public static void PrintArray(int[] arr) {// Utility function to print the array
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

}
