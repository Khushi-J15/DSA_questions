class I {
    public static void main(String[] args){
        int n = 4;

        for(int i=0; i<n; i++){
            for(int j=0; j<=i; j++){
                System.out.print(j+1);
            }

            for(int k=0; k<i; k++){
                System.out.print("*");
            }

            System.out.println();
        }

    }
}

// 1
// 12*
// 123**
// 1234***