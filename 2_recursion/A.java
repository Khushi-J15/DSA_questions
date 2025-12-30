// print permutations of a string 

class A{
    static void printPermutation(String str, int idx, String perm){
        if(str.length() == 0){
            System.out.println(perm);
            return;
        }
        for(int i =0; i<str.length(); i++){ // i = 0,1,2
            char currentChar = str.charAt(i);
            String newStr = str.substring(0,i) + str.substring(i+1);
            printPermutation(newStr, idx + 1, perm+currentChar);

        }

    } 
 // no of permutations will be string -> length!
    public static void main(String[] args){
        String str = "abc";
        printPermutation(str,0,"");
    }
}

// abc
// acb
// bac
// bca
// cab
// cba