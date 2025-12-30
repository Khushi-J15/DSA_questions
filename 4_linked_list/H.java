// Bit manipulation
class H{

    public static void main(String[] args){
        int a = 0101;
        int b = 0011;
        
        System.out.println(a);
        System.out.println(b);

        int c = a & b; //0001
        System.out.println(c);
        int d = a | b; //0111 --> 4 + 2 + 1
        System.out.println(d);
        int e = ~a;
        System.out.println(e);
        int f = a^b;
        System.out.println(f);
        System.out.println(Integer.toBinaryString(f));
    }
}