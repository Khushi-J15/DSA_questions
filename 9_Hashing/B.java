import java.util.HashSet;
import java.util.Iterator;

class B{ // union of two arrays

    public static void union(int arr1[], int arr2[]){
        HashSet<Integer> set = new HashSet<>();
        int n1 = arr1.length;
        int n2 = arr2.length;

        for(int i=0; i<n1; i++){
            set.add(arr1[i]);
        }

        for(int j=0; j<n2; j++){
            set.add(arr2[j]);
        }

        Iterator i = set.iterator();

        while(i.hasNext()){
            System.out.print(i.next() + " ");
        }

        System.out.println();
        System.out.println(set.size());
    }

    public static void main(String[] args){
        int[] arr1 = {7,3,9};
        int[] arr2 = {6,3,9,2,9,4};
        union(arr1,arr2);
    }
}

// 2 3 4 6 7 9 
// 6