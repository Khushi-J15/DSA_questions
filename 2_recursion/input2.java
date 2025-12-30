import java.util.*;

public class input2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the number of strings
        int n = sc.nextInt();
        sc.nextLine(); // consume the leftover newline

        // Read the strings into an array
        String[] arr = new String[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextLine(); // or sc.next() for single-word strings
        }

        // Print the array to verify
        System.out.println(Arrays.toString(arr));
    }
}
