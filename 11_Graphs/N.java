import java.util.ArrayList;
 // Articulation Point using Tarjan's Algo O(V+E)
public class N{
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
        graph[0].add(new Edge(0,2));
        graph[0].add(new Edge(0,3));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,2));

        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,1));

        graph[3].add(new Edge(3,0));
        graph[3].add(new Edge(3,4));

        graph[4].add(new Edge(4,3));
       
    }

    public static void dfs(ArrayList<Edge> graph[], int curr, int par, int dt[], int lowdt[], boolean vis[], int time, boolean ap[]){
        vis[curr] = true;
        dt[curr] = lowdt[curr] = ++time;
        int children =0; 

        for(int i=0; i<graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            int neighbour = e.dest;

            if(par == neighbour){
                continue;
            }
            else if(vis[neighbour]){ //lowest updation
                lowdt[curr] = Math.min(lowdt[curr], dt[neighbour]);
            }
            else{ // (!vis[neighbour])
                dfs(graph, neighbour, curr, dt, lowdt, vis, time, ap);
                lowdt[curr] = Math.min(lowdt[curr], lowdt[neighbour]); // lowest updation after backtracking
                if(dt[curr] <= lowdt[neighbour] && par != -1){
                    ap[curr] = true;
                }
                children++;
            }
        }

        if(par == -1 && children > 1){
            ap[curr] = true;
        }
    }

    public static void getAP(ArrayList<Edge> graph[], int V){
        int dt[] = new int[V];
        int lowdt[] = new int[V];
        int time =0; 
        boolean vis[] = new boolean[V];
        boolean ap[] = new boolean[V];

        for(int i=0; i<V; i++){
            if(!vis[i]){
                dfs(graph, i, -1, dt, lowdt, vis, time, ap);
            }
        }

        for(int i=0; i<V; i++){
            if(ap[i]){
                System.out.println("AP : " + i);
            }
        }
    }
    
        
    public static void main(String[] args){
        int V = 5;

        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);

        getAP(graph, V);

    }
} 

    
    // 1 -- 0 --- 3
    //  \  /    / 
    //   2     4 

// AP : 0
// AP : 3
