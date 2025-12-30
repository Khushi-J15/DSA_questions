// reverse a string 
class D1{
    public static void main(String[] args){
        String str ="abcd";
        int s =str.length()-1;
        for(int i =s; i>=0; i--){
            System.out.print(str.charAt(i));
        }
    }
}

//dcba