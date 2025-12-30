// selection sort O(n^2)

class B1{
    static void printArray(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        int arr[] = {7,8,1,3,2};

        for(int i =0; i<arr.length-1;i++){
            int max = i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[j]>arr[max]){
                    max = j;
                }
            }
            //swap
            int temp = arr[max];
            arr[max] = arr[i];
            arr[i] = temp;
        }
        printArray(arr);
    }
}

// 8 7 3 2 1 