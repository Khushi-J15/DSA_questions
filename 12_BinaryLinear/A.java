class A{ // linear search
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
        int key= 34;
        search(arr,arr.length, key);
    }
}