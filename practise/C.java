import java.util.*;
    // Leaf Nodes Identification. 
class C {
    public static void main(String[] args){
        int n = 5;
        int[][] edges = {{0,2},{1,2},{1,3},{2,4}};
        int[] values = {1,8,1,4,4};
        int k = 6;
        
        maxKDivisibleComponents(edges, values, n, k);
    }

    public static void maxKDivisibleComponents(int[][] edges, int[] values, int n, int k){
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] e : edges){
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        Queue<Integer> pq = new LinkedList<>();

        for(int i=0; i<n; i++){
            if(adj.get(i).size() <= 1){
                pq.add(i);
            }
        }

        while(!pq.isEmpty()){
            System.out.println(pq.remove());
        }
    }
} 

    // 0,3,4

    //     1
    //    / \
    //   2   3
    //  / \
    // 4   0