import java.util.ArrayList;
import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;
// Topological sort [uses modified dfs] 
// Toplogical sort works only on dag[directed acyclic graph] and topolog. sort is implemented using modified dfs.
public class G{
    static class Edge {
        int src;
        int dest;

        Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<Edge>();
        }

        graph[2].add(new Edge(2,3));
       
        graph[3].add(new Edge(3,1));

        graph[4].add(new Edge(4,0));
        graph[4].add(new Edge(4,1));

        graph[5].add(new Edge(5,0));
        graph[5].add(new Edge(5,2));

    }

    public static void dfs(ArrayList<Edge> graph[], int curr, boolean vis[], Stack<Integer> stack){
        vis[curr] = true;

        // finding neighbours
        for(int i = 0; i<graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]){  // if node is not visited
                dfs(graph, e.dest, vis, stack);
            }
        }

        stack.push(curr);
        
    }

    public static void topSort(ArrayList<Edge> graph[], int V){
        boolean vis[] = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<V; i++){
            if(!vis[i]){
                dfs(graph, i, vis, stack);
            }
        }

        while(!stack.isEmpty()){
            System.out.print(stack.pop() + " ");
        }
    }
   
    public static void main(String[] args){
        int V = 6;

        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        
        topSort(graph, V);
        
    }
} 

// 5 4 2 3 1 0 