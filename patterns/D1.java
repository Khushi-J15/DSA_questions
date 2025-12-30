class D1 {
    // pattern 6 combining two patterns
    public static void main(String[] args){
        int n = 5;

        for(int i=0; i<n; i++){ // 5 times chalega
            for(int j=0; j<=i; j++){
                System.out.print(i+1);
            }
            System.out.println();
        }
        for(int i=n; i>=0; i--){ // 6 times chalega
            for(int j=i; j>=0; j--){
                System.out.print(i+1);
            }
            System.out.println();
        }
    }
}