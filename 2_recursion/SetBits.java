class SetBits {

    public static void main(String[] args){

        int a = 4;
        String str = Integer.toBinaryString(a);
        int setbits = 0;

        // for(int i=0; i<str.length(); i++){
        //     char ch = str.charAt(i); 
        //     if( ){
        //         setbits++;
        //     }
        // }

        int n = str.length();
        boolean[] arr = new boolean[n];

        for(int num=0; num < (1 << n); num++){

            for(int i=0; i<n; i++){     // checking if ith bit is set or not
                if((num & (1 << i)) != 0){
                    arr[i] = true;
                }
            }
        }

        for(int i=0; i<n; i++){
            System.out.println(i + " " + arr[i]);
        }
    }
}