// Merge Sort w.c : O(nlogn) 
// based on devide and conquer algo..

class D{
    static void conquer(int arr[] ,int si, int mid , int ei){
        int merged[] = new int[ei-si+1];
        int idx1 = si; // for first array
        int idx2 = mid+1; // for second array
        int x = 0;

        // this loop will work when we are comparing in both arrays
        // whichever arrays element will be smaller that will be put in merged array
        while(idx1 <= mid && idx2<= ei){
            if(arr[idx1] <= arr[idx2]){
                merged[x++] = arr[idx1++];
                //x++; idx1;
            }
            else{
                merged[x++] = arr[idx2++];
            }
        }
    // suppose in one array all the elements are compared and in other elements are left in that case 
 //any one while loop among the two below will work
        while(idx1 <= mid){ // this will work when first array have elements which are not yet compared.. 
                            // [or in other words when idx2 > ei]
            merged[x++] = arr[idx1++];
        }

        while(idx2 <= ei){ // when second array have elements left to be compared
            merged[x++] = arr[idx2++];
        }

        int j = si;

        for(int i=0; i<merged.length; i++){
            arr[j] = merged[i];
            j++;
        }

    }

    static void divide(int arr[],int si, int ei){
        if(si >= ei){
            return;
        }

        int mid =  si + (ei - si)/2;
        divide(arr, si, mid);
        divide(arr, mid+1, ei);
        conquer(arr, si, mid, ei);
    }

    public static void main(String[] args){
        int arr[] = {4,7,1,9,8};
        int n = arr.length;
        divide(arr,0,n-1);
        
        for(int i=0; i<n; i++){
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }
}

// 1 4 7 8 9 