import java.util.*;

public class subarray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Create array
        int[] arr = new int[n];

        // Read array elements
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;

        // Generate all subarrays
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                int sum = 0;

                // Calculate the sum of the current subarray
                for (int k = i; k <= j; k++) {
                    sum += arr[k];
                }

                // Print the current subarray
                System.out.print("Subarray: ");
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }

                System.out.println(" Sum = " + sum);

                // Update maximum sum
                if (sum > max) {
                    max = sum;
                }
            }
        }

        System.out.println("\nMaximum Subarray Sum = " + max);

        sc.close();
    }
}