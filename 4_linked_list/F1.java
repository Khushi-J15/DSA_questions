// take numbers as input from the user in the range 1 to 10 in a ll
// and  delete all nodes which have value greater than 5
import java.util.Scanner;
import java.util.LinkedList;

class F1{
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("enter nodes: ");

        list.add(sc.nextInt());
        list.add(sc.nextInt());
        list.add(sc.nextInt());
        list.add(sc.nextInt());
        list.add(sc.nextInt());
        list.add(sc.nextInt());
        list.add(sc.nextInt());
// list ka size 6 5 4
// i goes from 0 1 2 3 
        for(int i=0; i<list.size();){
            
            if(list.get(i)>=5){
                list.remove(i);
            }

            else{
                i++;
            }
        }    
        System.out.print(list); 
    }
}

// J:\DSA_java\4_linked_list>java F1
// enter nodes: 5 6 7 8  2 3 9
// [2, 3]