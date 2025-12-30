import java.util.Scanner;

class B1{

    public static int BinarySearch(int arr[], int length){
         Scanner sc = new Scanner(System.in);
         int key = sc.nextInt();
        int low = 0; 
        int high = length-1;
        
        while(low <= high){
            int mid = (low+high)/2;
            if(key == arr[mid]){
                return mid;
            }
            if(key <= arr[mid]){
                high = mid-1;
            }
            else{ // key >= arr[mid]
                low = mid+1;
            }
        }
        return -1;
    }

    public static void main(String[] args){
        int arr[] = {2, 5, 19, 28, 42, 59, 88, 91};
    
        System.out.print("Enter a no. : ");
        int s = BinarySearch(arr,arr.length);
        System.out.println("number present at index : " + s);
    }
}