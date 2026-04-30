public class RecursiveBinarySearch {
    public static int binarySearch(int[] arr, int target, int low, int high) {
        if (low > high) {
            return -1; // Target not found
        }

        int mid = low + (high - low) / 2;

        if (arr[mid] == target) {
            return mid; // Target found at index mid
        } else if (arr[mid] > target) {
            return binarySearch(arr, target, low, mid - 1); // Search in the left half
        } else {
            return binarySearch(arr, target, mid + 1, high); // Search in the right half
        }
    }
}
