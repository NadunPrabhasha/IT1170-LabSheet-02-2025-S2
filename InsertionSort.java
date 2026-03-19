public class InsertionSort {

    // Ascending Order Insertion Sort with shift count
    public static void insertionSortAscending(int[] arr) {
        int shiftCount = 0;

        for (int j = 1; j < arr.length; j++) {
            int key = arr[j];
            int i = j - 1;

            while (i >= 0 && arr[i] > key) {
                arr[i + 1] = arr[i];
                i--;
                shiftCount++;
            }

            arr[i + 1] = key;
        }

        System.out.println("Sorted Array (Ascending):");
        printArray(arr);
        System.out.println("Total shifts (Ascending): " + shiftCount);
    }

    // Descending Order Insertion Sort
    public static void insertionSortDescending(int[] arr) {
        int shiftCount = 0;

        for (int j = 1; j < arr.length; j++) {
            int key = arr[j];
            int i = j - 1;

            while (i >= 0 && arr[i] < key) {
                arr[i + 1] = arr[i];
                i--;
                shiftCount++;
            }

            arr[i + 1] = key;
        }

        System.out.println("\nSorted Array (Descending):");
        printArray(arr);
        System.out.println("Total shifts (Descending): " + shiftCount);
    }

    // Method to print array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] originalArray = {5, 2, 9, 1, 5, 6};

        // Copy arrays (so original is not modified)
        int[] ascArray = originalArray.clone();
        int[] descArray = originalArray.clone();

        System.out.println("Original Array:");
        printArray(originalArray);

        // Call ascending sort
        insertionSortAscending(ascArray);

        // Call descending sort
        insertionSortDescending(descArray);
    }
}