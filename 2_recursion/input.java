import java.util.*;

public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take a single integer input
        int n = sc.nextInt();

        // Take an array of n integers
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Print to verify
        System.out.println("Array: " + Arrays.toString(arr));
    }
}
