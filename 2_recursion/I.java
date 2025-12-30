// print all the subsequences of a String ... the concept of subseq is that whether the char want to take part 
// or not ...each char has choice to be or not to be a part of subseq

class I{
    static void subseq(String str,int idx, String newStr){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        
        char curr = str.charAt(idx);
        // char want to be a part
        subseq(str, idx+1, newStr+curr);

        // don't want to be a part
        subseq(str, idx+1, newStr);
    }

    public static void main(String[] args){
        String str = "abc";
        subseq(str,0,"");
    }
}

// abc
// ab
// ac
// a
// bc
// b
// c