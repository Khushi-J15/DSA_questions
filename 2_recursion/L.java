//Placing tiles : fit a 1xm tile into nxm floor
//means length of tile and floor remains same[i.e. m] while breadth [i.e. n] keeps changing

class L{
    static int placingTiles(int n,int m){
        if(n==m){ //i.e. we have a square floor so we can fit all the tiles vertically or horizontally. 
            return 2; // therefore we have 2 ways
        }
        if(n<m){ //[3x4] floor then we can fit all the tiles horizontally i.e. only 1 way
            return 1;
        }

        int horizontalW = placingTiles(n-1,m);
        int verticalW = placingTiles(n-m,m);
        int totalW = horizontalW + verticalW;
        return totalW;
    } 

    public static void main(String[] args){
        //below condn where n>m
        int n = 4; // breadth
        int m = 2; // length of tile or floor
        System.out.println(placingTiles(n,m));
    }
} //5