import java.util.ArrayList;
// subsequence of n natural numbers..
class N{
    static void printSubset(ArrayList<Integer> subset){
        for(int i = 0; i<subset.size(); i++){
            System.out.print(subset.get(i)+ " ");
        }
        System.out.println();
    }

    static void findSubsets(int n, ArrayList<Integer> subset){
        if(n == 0){ // all elements have given their choice
            printSubset(subset);
            return;
        }

        subset.add(n); // add hoga
        findSubsets(n-1,subset);

        subset.remove(subset.size()-1); // add ni hoga
        findSubsets(n-1,subset);

    }

    public static void main(String[] args){
        int n = 3;
        ArrayList<Integer> subset = new ArrayList<>();
        findSubsets(n,subset);
    }
}

// 3 2 1 
// 3 2 
// 3 1 
// 3 
// 2 1 
// 2 
// 1 