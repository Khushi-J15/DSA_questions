// print all the 'unique subsequences' of a String ... the concept of subseq is that whether the char want to take part 
// or not ...each char has choice to be or not to be a part of subseq
import java.util.HashSet;

class I1{
    static void subseq(String str,int idx, String newStr,HashSet<String> set){
        if(idx == str.length()){
            if(set.contains(newStr)){ // we already have that subseq
                return;
            }
            else{
            System.out.println(newStr);
            set.add(newStr);
            return;
            }
        }
        
        char curr = str.charAt(idx);
        // char want to be a part
        subseq(str, idx+1, newStr+curr,set);

        // don't want to be a part
        subseq(str, idx+1, newStr,set);
    }

    public static void main(String[] args){
        String str = "aaa";
        HashSet<String> set = new HashSet<>();
        subseq(str,0,"",set);
    }
}

// aaa
// aa
// a