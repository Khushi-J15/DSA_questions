class E{
    public static int first = -1;
    public static int last = -1;

   static void getIndices(String str, char key, int idx){
        if(idx == str.length()){
            return;
        }

        if(str.charAt(idx) == key){
            if(first == -1){
                first = idx; // we have got the index of first occurence of key.
            }
            else{ // if key has occured previously
                last = idx;
            }
        }
        getIndices(str,key,idx+1);
    }

    public static void main(String[] args){
        String str = "tabcdfghijakkk";
        char key = 'a';
        getIndices(str,key,0);
        System.out.println("first Occurence:" + first);
        System.out.println("last Occurence:" + last);
    }
}

// first Occurence:1
// last Occurence:10