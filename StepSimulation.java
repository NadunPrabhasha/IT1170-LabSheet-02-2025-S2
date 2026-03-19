import java.util.Scanner;

public class StepSimulation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("\nInitial Array:");
        printArray(arr);

        // Insertion Sort with step-by-step simulation
        for (int j = 1; j < arr.length; j++) {
            int key = arr[j];
            int i = j - 1;

            System.out.println("\n--- Step " + j + " ---");
            System.out.println("Key = " + key);

            while (i >= 0 && arr[i] > key) {
                arr[i + 1] = arr[i];

                System.out.print("Shift " + arr[i] + ": ");
                printArray(arr);

                i--;
            }

            arr[i + 1] = key;

            System.out.print("After inserting " + key + ": ");
            printArray(arr);
        }

        System.out.println("\nFinal Sorted Array:");
        printArray(arr);

        sc.close();
    }

    // Method to print array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}