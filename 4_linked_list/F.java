// take numbers as input from the user in the range 1 to 10 in a ll
// and  delete all nodes which have value greater than 5
import java.util.Scanner;
import java.util.LinkedList;

class F{
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>();
        // Scanner sc = new Scanner(System.in);
        // System.out.print("enter nodes: ");

        list.add(7);
        list.add(1);
        list.add(3);
        list.add(5);
        list.add(6);
        list.add(8);
// list ka size 6 5 4
// i goes from 0 1 2 3 
        for(int i=0; i<list.size();){
            
            if(list.get(i)>5){
                list.remove(i);
            }

            else{
                i++;
            }
        }    
        System.out.print(list); 
    }
}

// [1, 3, 5]