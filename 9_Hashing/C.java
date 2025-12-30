import java.util.HashSet;
import java.util.Iterator;

class C{ // intersection of two arrays

    public static void intersection(int arr1[], int arr2[]){
        HashSet<Integer> set = new HashSet<>();
        int count = 0;

        for(int i=0; i<arr1.length; i++){
            set.add(arr1[i]);
        } // we have created a set of unique elemnts from arr1

        for(int j=0; j<arr2.length; j++){
            if(set.contains(arr2[j])){
                count++;
                System.out.print(arr2[j] +" ");
                set.remove(arr2[j]);
            }
        }
        
        System.out.println();
        System.out.println("count : " + count);

        Iterator i = set.iterator();
        while(i.hasNext()){
            System.out.println(i.next());
        }

    }    

    public static void main(String[] args){
        int[] arr1 = {7,3,9};
        int[] arr2 = {6,3,9,2,9,4};
        intersection(arr1,arr2);
    }
}

// 3 9 
// count : 2
// 7 -> unique's
