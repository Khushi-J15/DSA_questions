class H{ // remove duplicates from string
    // boolean array initially having all indeices filled with false
    public static boolean[] map = new boolean[26];

    public static void removeDuplicates(String str,int idx, String newStr){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }

        char curr = str.charAt(idx);
        if(map[curr - 'a']){ // this condition hits when the duplicate element is found i.e. previously we have found that element
            removeDuplicates(str, idx+1, newStr);
        }
        else{ // when unique character is found
            newStr += curr; // add it to the String
            map[curr - 'a'] = true; // and place true at that index of first occurence.
            removeDuplicates(str, idx+1, newStr); 
        }
    }

    public static void main(String[] args){
        String str = "ababbcddcd";
        removeDuplicates(str,0,"");
    }
}

// abcd