//Tower of HANOI 
class C{
    public static void towerOfHanoi(int n, String src,String helper,String dest){
        if(n==1){
            System.out.println("transfer disk " + n +" from " +src + " to " +dest);
            return;
        }
        // trensfer of n-1 (top)disks from src to helper using dest as 'helper'
        towerOfHanoi(n-1,src,dest,helper);

        System.out.println("transfer disk " + n + " from " + src +" to "+ dest);
        // transfer n-1 disks from helper to dest using src as 'helper'
        towerOfHanoi(n-1,helper,src,dest);
    }
    public static void main(String[] args){
        int n = 3;
        towerOfHanoi(n,"A","B","C");
    }
} // note : the largest no. disk is transfered in O(1).  

// transfer disk 1 from A to C
// transfer disk 2 from A to B
// transfer disk 1 from C to B
// transfer disk 3 from A to C
// transfer disk 1 from B to A
// transfer disk 2 from B to C
// transfer disk 1 from A to C