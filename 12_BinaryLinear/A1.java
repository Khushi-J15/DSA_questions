import java.util.Scanner;

class A1{ 
    public static void search(int arr[], int length, int key){
        for(int i=0; i<length; i++){
            if(arr[i] == key){
                System.out.println("number present at index : " + i);
             return;
            }
        }
    }

    public static void main(String[] args){
        int arr[] = {2, 6, 8, 34, 98, 57, 11};
        System.out.print("Enter a number : ");
        Scanner sc = new Scanner(System.in);
        int key = sc.nextInt();
        
        search(arr,arr.length, key);
    }
}