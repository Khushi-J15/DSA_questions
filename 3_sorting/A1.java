// Bubble Sort O(n^2)
// descending array
class A1{
    static void printArray(int arr[]){
        for(int i =0;i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        int arr[] = {7,8,3,2,9};

        for(int i =0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-1-i; j++){
                if(arr[j]<arr[j+1]){
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }          
            }
        }

        printArray(arr);
    }
}

// 9 8 7 3 2 