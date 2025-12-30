// Bit manipulation
class H1{

    public static void main(String[] args){
        int a = 0b0101;
        int b = 0b0011;
        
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