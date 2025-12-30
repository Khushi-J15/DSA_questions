class F3 {

    public static void main(String[] args){
        int n = 4;
  
        for(int i=0; i<n; i++){ // 6 times chalega
            for(int j=n-i; j>0; j--){
                System.out.print(" ");
            }

            for(int j=0; j<=i; j++){
              System.out.print(j+1);
            }

            for(int k=0; k<i; k++){
              System.out.print(i-k);
            }
            System.out.println();
        }
    }
}

//     1
//    121
//   12321
//  1234321
