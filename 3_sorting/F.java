class F{ // BackTracking through recursion
    static void printPerm(String str,int idx,String perm){
        if(str.length() == 0){
            System.out.println(perm);
            return;
        }

        for(int i=0; i<str.length(); i++){
            char current = str.charAt(i);
            String newStr = str.substring(0,i) + str.substring(i+1);
            printPerm(newStr,idx+1,perm + current);
        }
    }

    public static void main(String[] args){
       String str ="ABC";
       printPerm(str,0,""); 
    }
}

// ABC
// ACB
// BAC
// BCA
// CAB
// CBA
