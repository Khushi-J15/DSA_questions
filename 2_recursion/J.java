// keypad notation

class J{
    static String[] keypad = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs","tu", "vwx", "yz"};

    static void printComb(String str,int idx,String comb){
        if(idx == str.length()){
            System.out.println(comb);
            return;
        }
                  //str.charAt(0);      
                  //str.charAt(1);      
        char curr = str.charAt(idx); // curr = 2,3
        // taking out mapping corresponding to char
        String mapping = keypad[curr - '0']; //def, ghi 
        // idx = 0,1,2 [str -> length = 2]

        //at first for 'd' iteration recursive call to next level ghi and at that level loop will run 3 times
        //and successively hit base case condn.
        // at second iteration for 'e' again loop will run 3 times for ghi..
        // at third iter..... 
        for(int i = 0; i<mapping.length(); i++){ 
            printComb(str,idx+1,comb+mapping.charAt(i)); // next level
        }
    }

    public static void main(String[] args){
        String str = "23";
        printComb(str,0,"");
    }
}

// dg
// dh
// di
// eg
// eh
// ei
// fg
// fh
// fi
