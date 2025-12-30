import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

class MatrixSum {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int k = sc.nextInt();
        int[][] mat = new int[N][N];

        for(int i=0; i<N; i++){
            for(int j=0; j<N; j++){
                mat[i][j] = sc.nextInt();
            }
        }

        Set<String> used = new HashSet<>();
        int sum = 0;

        for(int i=0; i<N; i++){
            sum += mat[i][i];   // sum of diagnol elements
            used.add(i + "," + i);

            if(i + 1 < N){
                sum += mat[i][i+1];
                used.add(i + "," + (i+1));
            }

            if(i + 1 < N){
                sum += mat[i+1][i];
                used.add((i+1) + "," + i);
            }
        }

        for(int i=0; i<N; i++){
            for(int j=0; j<N; j++){
                if(i==0 || i == N-1){
                    String key = i + "," + j;
                    if(!used.contains(key)){
                        sum += mat[i][j];
                        used.add(key);
                    }
                }
                else if(j == 0 || j == N-1){
                    String key = i + "," + j;
                    if(!used.contains(key)){
                        sum += mat[i][j];
                        used.add(key);
                    }
                }
            }
        }

        int start = (N-k) / 2;

        for(int i=start; i < start + k; i++){
            for(int j=start; j<start + k; j++){
                String key = i + "," + j;
                if(!used.contains(key)){
                    sum += mat[i][j];
                    used.add(key);
                }
            }
        }

        System.out.println(sum);
        
    }
}