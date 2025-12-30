//Maze paths : rules: 
// you can only go right and downwards. 
class K{
    static int mazePaths(int i,int j,int n,int m){
        if(i == n-1 && j == m-1){
            return 1;
        }
        if(i == n || j == m){
            return 0;
        }

        int down =mazePaths(i+1,j,n,m); //moving downwards
        int right =mazePaths(i,j+1,n,m); //moving right
        int total = down + right;
        return total;

    }
    public static void main(String[] args){
        // n x m 
        int n=3; //no of rows
        int m=3; //no of columns
        System.out.println(mazePaths(0,0,n,m));
    }
} //6