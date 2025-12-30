class F1 {
    // pattern 8 [ PYRAMID ]

    public static void main(String[] args){
        int n = 5;

        for(int i=0; i<n; i++){ // 6 times chalega
            for(int j=n-i; j>0; j--){
                System.out.print(" ");
            }

            for(int j=0; j<(2*i + 1); j++){
              System.out.print(j+1);
            }
            System.out.println();
        }
    }
}