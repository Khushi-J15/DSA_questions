import java.util.ArrayList;
import java.util.Stack;
import java.util.LinkedList;
// O(V+E)
public class H{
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

        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,4)); // comment this line

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,2));
        graph[1].add(new Edge(1,4));

        graph[2].add(new Edge(2,1));
        graph[2].add(new Edge(2,3));
       
        graph[3].add(new Edge(3,2));

        graph[4].add(new Edge(4,0)); // comment this also
        graph[4].add(new Edge(4,1));
        graph[4].add(new Edge(4,5));

        graph[5].add(new Edge(5,4));

    }

    public static boolean isCycleUndirected(ArrayList<Edge> graph[], boolean vis[], int curr, int par){
        vis[curr] = true;

        for(int i = 0; i<graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            // condn 1 if the node is already visited and is not the parent then cycle exists.
            if(vis[e.dest] && e.dest != par){
                return true;
            }
            // condn 2 vis[e.dest] == true && e.dest == par [ in this condn we don't do anything ] 
            // condn 3 if the neighbour is not visisted then visit it and check for cycle at next level
            else if(!vis[e.dest]){
                if(isCycleUndirected(graph, vis, e.dest, curr)){
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args){
        int V = 6;

        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        
       System.out.println(isCycleUndirected(graph, new boolean[V], 0, -1));
        
    }
} 

// true
    //     1 -- 2
    //   / |    |
    // 0   |    |
    //  \  |    |   
    //    4     3
    //      \
    //       5 