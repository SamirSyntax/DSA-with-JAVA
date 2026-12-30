import java.lang.reflect.Array;
import java.util.*;
import java.util.LinkedList;
import java.util.Arrays;

public class Practice{
     static class Edge{
          int src;
          int dest;
          int wt;
          Edge(int src , int dest, int wt){
               this.src = src;
               this.dest = dest;
               this.wt = wt;
          }
     }
     //          Undirected Graph
     public static void createGraph(ArrayList<Edge> graph[]){
          for(int i=0; i<graph.length; i++){
               graph[i] = new ArrayList<>();
          }
          // 0 vertex
          graph[0].add(new Edge(0, 1, 1));
          graph[0].add(new Edge(0, 2, 1));

          // 1 vertex
          graph[1].add(new Edge(1, 0, 1));
          graph[1].add(new Edge(1, 3, 1));

          // 2 vertex
          graph[2].add(new Edge(2, 0, 1));
          graph[2].add(new Edge(2, 4, 1));

          // 3 vertex
          graph[3].add(new Edge(3, 1, 1));
          graph[3].add(new Edge(3, 4, 1));
          graph[3].add(new Edge(3, 5, 1));

          // 4 vertex
          graph[4].add(new Edge(4, 2, 1));
          graph[4].add(new Edge(4, 3, 1));
          graph[4].add(new Edge(4, 5, 1));

          // 5 vertex
          graph[5].add(new Edge(5, 3, 1));
          graph[5].add(new Edge(5, 4, 1));
          graph[5].add(new Edge(5, 6, 1));

          // 6 vertex
          graph[6].add(new Edge(6, 5, 1));

          
     }
     // create directed graph
     public static void createDirGraph(ArrayList<Edge> graph[]){
          for(int i=0; i<graph.length; i++){
               graph[i] = new ArrayList<>();
          }
          // Directed Graph
          graph[0].add(new Edge(0, 1, 2));
          graph[0].add(new Edge(0, 2, 4)); 
                      
          graph[1].add(new Edge(1, 3, 7));
          graph[1].add(new Edge(1, 2, 1));

          graph[2].add(new Edge(2, 4, 3));

          graph[3].add(new Edge(3, 5, 1));

          graph[4].add(new Edge(4, 3, 2));
          graph[4].add(new Edge(4, 5, 5));
     }

     // create directed Acyclic graph
     public static void createDirAcyclicGraph(ArrayList<Edge> graph[]){
          for(int i=0; i<graph.length; i++){
               graph[i] = new ArrayList<>();
          }
          graph[2].add(new Edge(2, 3, 1));

          graph[3].add(new Edge(3, 1, 1));

          graph[4].add(new Edge(4, 0, 1));
          graph[4].add(new Edge(4, 1, 1));

          graph[5].add(new Edge(5, 0, 1));
          graph[5].add(new Edge(5, 2, 1));
     }
     // BFS Traversal TC = O(V+E)
     public static void BFStraversal(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          Queue<Integer> q = new LinkedList<>();
          q.add(0); //src
          while(!q.isEmpty()){
               int curr = q.remove();
               if(!vis[curr]){
                    System.out.print(curr+" ");
                    vis[curr] = true;
                    //Add neighbours
                    for(int i=0; i<graph[curr].size(); i++){
                         Edge e = graph[curr].get(i);
                         q.add(e.dest);
                    }
               }
          }
     }
     // DFS Traversal
     public static void DFStraversal(ArrayList<Edge> graph[],int curr,boolean vis[]){
          // Visit
          System.out.print(curr+" ");
          vis[curr] = true;
          
          for(int i=0 ; i<graph[curr].size(); i++){
               Edge e = graph[curr].get(i);
               int neighbour = e.dest;
               // adding neighbours one by one
               if(!vis[neighbour]){
                    DFStraversal(graph, neighbour,vis);
               }
          }
     }
     
     // dfs using stack
     public static void DFStraversalStack(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          Stack<Integer> s = new Stack<>();
          s.push(0); //src
          while(!s.isEmpty()){
               int curr = s.pop();
               if(!vis[curr]){
                    System.out.print(curr+" ");
                    vis[curr] = true;
                    //Add neighbours
                    for(int i=0; i<graph[curr].size(); i++){
                         Edge e = graph[curr].get(i);
                         s.push(e.dest);
                    }
               }
          }
     }
     // (Has Path, TC : O(V+E))(DFS) if the path exists from src to dest,(logic : if path exists for my neighbour then,it will exist for me also)
     public static boolean HasPath(ArrayList<Edge> graph[], int src, int dest, boolean vis[]){
          if(src == dest){
               return true;
          }
          vis[src] = true;
          for(int i=0; i<graph[src].size(); i++){
               Edge e = graph[src].get(i);
               int neighbour = e.dest;
               if(!vis[neighbour] && HasPath(graph, neighbour, dest, vis)){
                    return true;
               }
          }
          return false;
     }
     // TC: O(V + E)
     // Returns number of edges between src and dest
     // If no path exists, returns -1
     public static int countEdges(ArrayList<Edge> graph[], int src, int dest,boolean vis[]){
          vis[src] = true;
          if(src == dest){
               return 0;
          }
          for(int i=0; i<graph[src].size(); i++){
               Edge e = graph[src].get(i);
               int neigh = e.dest;
               if(!vis[neigh]){
                    int dist = countEdges(graph, neigh, dest, vis);
                    if(dist != -1){
                         return dist+1;
                    }
               }
          }
          return -1;
     }


     // Disjoint Graph Traversal (2 or more components)
     //DFS taversal for disjoint graph
     public static void dfs(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          for(int i=0; i<graph.length; i++){
               // i = vertex
               if(!vis[i]){
                    DFStraversal(graph, i, vis);
               }
          }
     }
     // BFS Traversal for Disjoint Graph
     public static void bfs(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          for(int i=0; i<graph.length; i++){
               // i = vertex
               if(!vis[i]){
                    bfsUtil(graph,i,vis);
               }
          }
     }
     // disjoint bfs helper fn
     public static void bfsUtil(ArrayList<Edge> graph[], int src, boolean vis[]){
          Queue<Integer> q = new LinkedList<>();
          q.add(src); //src
          while(!q.isEmpty()){
               int curr = q.remove();
               if(!vis[curr]){
                    System.out.print(curr+" ");
                    vis[curr] = true;
                    //Add neighbours
                    for(int i=0; i<graph[curr].size(); i++){
                         Edge e = graph[curr].get(i);
                         q.add(e.dest);
                    }
               }
          }
     }
     //For each connected component in a Undirected Graph :
     // Number of vertices (nodes) and Number of edges
     public static void findNodesEdges(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          for(int i=0; i<graph.length; i++){
               // i = vertex
               if(!vis[i]){
                    int result[] = findNodesEdgesUtil(graph,i,vis);
                    int vertices = result[0];
                    int edges = result[1];
                    System.out.println("Component → Vertices: " + vertices + ", Edges: " + edges);
               }
          }
     }
     public static int[] findNodesEdgesUtil(ArrayList<Edge> graph[], int src, boolean vis[]){
          Queue<Integer> q = new LinkedList<>();
          q.add(src); //src
          int vertices = 0;
          int edges = 0;
          while(!q.isEmpty()){
               int curr = q.remove();
               if(!vis[curr]){
                    vertices++;
                    vis[curr] = true;
                    //Add neighbours
                    for(int i=0; i<graph[curr].size(); i++){
                         edges++;
                         Edge e = graph[curr].get(i);
                         q.add(e.dest);
                    }
               }
          }
          // Undirected graph → each edge counted twice
          edges = edges/2;
          return new int[]{vertices,edges};
     }


     // Cycle detection in Undirected Graph          TC : O(V+E)
     public static boolean detectCycle(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          for(int i=0; i<graph.length; i++){
               if(!vis[i]){
                    if(detectCycleUtil(graph,vis,i,-1)){
                         return true;
                    }
               }
          }
          return false;
     }
     public static boolean detectCycleUtil(ArrayList<Edge> graph[], boolean vis[], int curr, int par){
          vis[curr] = true;
          for(int i=0; i<graph[curr].size(); i++){
               Edge e = graph[curr].get(i);
               int neighbour = e.dest;
               if(!vis[neighbour]){
                    if(detectCycleUtil(graph, vis, neighbour, curr)){
                         return true;
                    }
               }
               //If neighbor is visited and neighbor ≠ parent → cycle detected
               else if(vis[neighbour] && neighbour != par){
                    return true;
               }
               // else if (neighbour == par) then continue
          }
          return false;
     }

     //Cycle detection in Directed Graph (DFS)          TC - O(V+E)
     public static boolean detectCycleDir(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length]; // node has been visited
          boolean stack[] = new boolean[graph.length]; // nodes in curr DFS path
          for(int i=0; i<graph.length; i++){
               if(!vis[i]){
                    if(detectCycleDirUtil(graph,i,vis,stack)){
                         return true;
                    }
               }
          }
          return false;
     }
     public static boolean detectCycleDirUtil(ArrayList<Edge> graph[], int curr, boolean vis[], boolean stack[]){
          vis[curr] = true;
          stack[curr] = true;
          for(int i=0; i<graph[curr].size(); i++){
               Edge e = graph[curr].get(i);
               int neigh = e.dest;
               if(stack[neigh]){ // Cycle exists
                    return true;
               }
               else if(!vis[neigh] && detectCycleDirUtil(graph, neigh, vis, stack)){
                    return true;
               }
          }
          stack[curr] = false;
          return false;
     }

     // CYCLE LENGTH IN Directed Graph.(Longest length)
     // Method 1:  DFS + Recursion Stack Approach        TC - O(V+E)
     static int cycleLen = 0;
     public static void findCycleLength(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          boolean stack[] = new boolean[graph.length];
          int depth[] = new int[graph.length];
          int max = 0;
          for(int i=0; i<graph.length; i++){
               if(!vis[i]){
                    findCycleLengthUtil(graph,i,vis,stack,depth,0);
                    max = Math.max(max,cycleLen);
                    cycleLen = 0;
               }
          }
          System.out.println("Longest Cycle length is :"+max);
     }
     public static void findCycleLengthUtil(ArrayList<Edge> graph[],int src,boolean vis[], boolean stack[],int depth[],int currDepth){
          vis[src] = true;
          stack[src] = true;
          depth[src] = currDepth;
          for(int i=0; i<graph[src].size(); i++){
               Edge e = graph[src].get(i);
               int neigh = e.dest;
               if(stack[neigh]){
                    cycleLen = Math.max(cycleLen,(currDepth - depth[neigh] +1));
               }else if(!vis[neigh]){
                    findCycleLengthUtil(graph, neigh, vis, stack, depth, currDepth+1);
               }
          }
          stack[src] = false;
     }


     // LENGTH OF CYCLE IN Undirected Graph (Using BFS)
     // Shortest length of cycle using BFS.               TC - O(V+E)
     public static void findCycleUndGraph(ArrayList<Edge> graph[]){
          int n = graph.length;
          boolean vis[] = new boolean[graph.length];
          int min = Integer.MAX_VALUE;
          for(int i=0; i<graph.length; i++){
               if(!vis[i]){
                    min = Math.min(min,findCycleLen(graph,i,vis,n));
               }
          }
          if(min == Integer.MAX_VALUE){
               System.out.println("No cycle found");
          }else{
               System.out.println("Shortest Cycle length is :"+min);
          }
     }
     // BFS util code
     public static int findCycleLen(ArrayList<Edge> graph[],int src,boolean vis[],int n){
        int dist[] = new int[n];
        int parent[] = new int[n];
        Arrays.fill(dist,-1);
        
        Queue<Integer> q = new LinkedList<>();
        dist[src] = 0;
        parent[src] = -1;
        q.add(src);
        while(!q.isEmpty()){
            int curr = q.remove();
            if(!vis[curr]){
                vis[curr] = true;
                for(int i=0; i<graph[curr].size(); i++){
                    Edge e = graph[curr].get(i);
                    int neigh = e.dest;
                    if(dist[neigh]== -1){
                        dist[neigh] = dist[curr]+1;
                        parent[neigh] = curr;
                        q.add(neigh);
                    }else if(dist[neigh] != -1 && parent[curr] != neigh){
                        return dist[neigh]+dist[curr] +1;
                    }
                }
            }
        }
        return Integer.MAX_VALUE;
    }




     // BIPARTITE GRAPH (Bipartite,means if we can divide veritces of graph into two sets where, vertices in each set are independent from each other,means there is no edge b/w them)
     // to check if the graph is Bipartite or not (using BFS) by graph colouring.   TC - O(v+E)
     // -> if graph does't have a cycle (Acyclic),then it is a BIPARTITE
     // -> if graph has Cycle and length(cycle) is even, then it is Bipartite, else not

     public static boolean isBipartite(ArrayList<Edge> graph[]){
          int color[] = new int[graph.length];
          Arrays.fill(color,-1); // no color

          Queue<Integer> q = new LinkedList<>();
          for(int i=0; i< graph.length; i++){
               if(color[i] == -1){ // perform bfs
                    if(!isBipartiteUtil(graph,i,color,q)){
                         return false;
                    }
               }
          }
          return true;
     }
     
     public static boolean isBipartiteUtil(ArrayList<Edge> graph[], int src, int color[],Queue<Integer> q){
          q.add(src);
          color[src] = 0; // Yellow
          while(!q.isEmpty()){
               int curr = q.remove();
               for(int i=0; i<graph[curr].size(); i++){
                    Edge e = graph[curr].get(i);
                    int neighbour = e.dest;
                    if(color[neighbour] == -1){
                         color[neighbour] = (color[curr] == 0)? 1 : 0; // 1 - Blue
                         q.add(neighbour);
                    }else if(color[neighbour] != -1 && color[neighbour] == color[curr]){
                         return false; // not a BiPartite graph
                    }
               }
          }
          return true;
     }

     // TOPOLOGICAL SORT (DFS) (Only for Directed Acyclic Graphs) TC - O(V+E). 
     public static void topologicalSort(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          Stack<Integer> s = new Stack<>();
          for(int i=0; i<graph.length; i++){
               if(!vis[i]){
                    topologicalSortUtil(graph,i,vis,s);
               }
          }
          while(!s.isEmpty()){
               System.out.print(s.pop()+" ");
          }
     }
     public static void topologicalSortUtil(ArrayList<Edge> graph[], int curr, boolean vis[], Stack<Integer> s){
          vis[curr] = true;
          for(int i=0; i<graph[curr].size(); i++){
               Edge e = graph[curr].get(i);
               int neigh = e.dest;
               if(!vis[neigh]){
                    topologicalSortUtil(graph, neigh, vis, s);
               }
          }
          s.push(curr);
     }

     // KAHN'S ALGORITHM for Topological Sort (BFS) TC - O(V+E)            
     public static void kahnTopologicalSort(ArrayList<Edge> graph[]){
          int inDegree[] = new int[graph.length];
          // calculate indegree
          for(int i=0; i<graph.length; i++){
               for(int j=0; j<graph[i].size(); j++){
                    Edge e = graph[i].get(j);
                    inDegree[e.dest]++;
               }
          }
          
          Queue<Integer> q = new LinkedList<>();
          // add nodes with indegree 0
          for(int i=0; i<inDegree.length; i++){
               if(inDegree[i] == 0){
                    q.add(i);
               }
          }

          while(!q.isEmpty()){
               int curr = q.remove();
               System.out.print(curr+" ");
               for(int i =0; i<graph[curr].size(); i++){
                    Edge e = graph[curr].get(i);
                    inDegree[e.dest]--;
                    if(inDegree[e.dest] == 0){
                         q.add(e.dest);
                    }
               }
          }
          System.out.println();
     }

     // topological sort kahn's algorithm by outdegree (Reverse topological sort)
     public static void kahnTopologicalSortOutdegree(ArrayList<Edge> graph[]){
          int outDegree[] = new int[graph.length];
          // calculate outdegree
          for(int i=0; i<graph.length; i++){
               outDegree[i] = graph[i].size();                   
          }
          Queue<Integer> q = new LinkedList<>();
          // add nodes with outdegree 0
          for(int i=0; i<outDegree.length; i++){
               if(outDegree[i] == 0){               
                    q.add(i);
               }                        
          }
          while(!q.isEmpty()){
               int curr = q.remove();
               System.out.print(curr+" ");             
               for(int i =0; i<graph.length; i++){
                    for(int j=0; j<graph[i].size(); j++){
                         Edge e = graph[i].get(j);
                         if(e.dest == curr){
                              outDegree[i]--;
                              if(outDegree[i] == 0){
                                   q.add(i);
                              }
                         }
                    }
               }
          }
          System.out.println();
     }    

     // All paths from source to destination in a directed graph. TC - O(V+E)
     public static void allPaths(ArrayList<Edge> graph[], int src, int dest, boolean vis[], List<Integer> path){
          vis[src] = true;
          path.add(src);
          if(src == dest){
               System.out.println(path);
          }else{
               for(int i=0; i<graph[src].size(); i++){
                    Edge e = graph[src].get(i); 
                    int neigh = e.dest;
                    if(!vis[neigh]){
                         allPaths(graph, neigh, dest, vis, path);
                    }
               }
          }
          // Backtrack
          vis[src] = false;
          path.remove(path.size()-1);
     }
     
     // count all paths from source to destination in a directed graph. TC - O(V+E)
     public static int countAllPaths(ArrayList<Edge> graph[], int src, int dest, boolean vis[]){
          vis[src] = true;
          if(src == dest){
               vis[src] = false;
               return 1;           
          }else{
               int count = 0;
               for(int i=0; i<graph[src].size(); i++){
                    Edge e = graph[src].get(i);
                    int neigh = e.dest; 
                    if(!vis[neigh]){
                         count += countAllPaths(graph, neigh, dest, vis);
                    }
               }
               vis[src] = false;
               return count;
          }
     }


     // DIJKSTRA'S ALGORITHM for Shortest Path in positive Weighted Graph (Directed or Undirected) TC - O((V+E)logV)
     static class Pair{
          int node;
          int dist;
          Pair(int node, int dist){
               this.node = node;
               this.dist = dist;
          }
     }
     
     public static void Dijkstra(ArrayList<Edge> graph[], int src){
          int dist[] = new int[graph.length];  
          Arrays.fill(dist,Integer.MAX_VALUE);
          dist[src] = 0;
          PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.dist-b.dist);
          pq.add(new Pair(src,0));
          while(!pq.isEmpty()){
               Pair curr = pq.remove();
               for(int i=0; i<graph[curr.node].size(); i++){
                    Edge e = graph[curr.node].get(i);
                    int neigh = e.dest; 
                    // dist[u] = curr.dist
                    int newDist = curr.dist + e.wt;
                    if(newDist < dist[neigh]){
                         dist[neigh] = newDist;
                         pq.add(new Pair(neigh,newDist));
                    }
               }
          }
          // Print shortest distances from src to all vertices
          System.out.println("Shortest distances from source vertex " + src + ":");
          for(int i=0; i<dist.length; i++){
               System.out.println("Vertex " + i + ": " + dist[i]); 
          }
     }
     
     // Shortest path in Undirected Graph with unit weights using BFS. TC - O(V+E)
     public static void shortestPathUndGraph(ArrayList<Edge> graph[], int src){ 
          int dist[] = new int[graph.length];
          Arrays.fill(dist,-1);
          dist[src] = 0;
          Queue<Integer> q = new LinkedList<>();
          q.add(src);
          while(!q.isEmpty()){
               int curr = q.remove();
               for(int i=0; i<graph[curr].size(); i++){
                    Edge e = graph[curr].get(i);
                    int neigh = e.dest;
                    if(dist[neigh] == -1){
                         dist[neigh] = dist[curr]+1;
                         q.add(neigh);
                    }
               }
          }

          // Print shortest distances from src to all vertices
          System.out.println("Shortest distances from source vertex " + src + ":");
          for(int i=0; i<dist.length; i++){
               System.out.println("Vertex " + i + ": " + dist[i]);
          }
     }
     
     // Traverse Shortest path in Undirected Graph with positive weights using Dijkstra's Algorithm. TC - O((V+E)logV)
     public static void shortestPathUndGraphDijkstra(ArrayList<Edge> graph[], int src){
          int dist[] = new int[graph.length];
          int parent[] = new int[graph.length];
          Arrays.fill(dist,Integer.MAX_VALUE);
          Arrays.fill(parent,-1);
          dist[src] = 0;
          PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.dist - b.dist);
          pq.add(new Pair(src,0));
          while(!pq.isEmpty()){
               Pair curr = pq.remove();
               for(int i=0; i<graph[curr.node].size(); i++){
                    Edge e = graph[curr.node].get(i);
                    int neigh = e.dest;
                    int newDist = curr.dist + e.wt;
                    if(newDist < dist[neigh]){
                         dist[neigh] = newDist;
                         parent[neigh] = curr.node;
                         pq.add(new Pair(neigh,newDist));
                    }
               }
          }
          // Print shortest distances from src to all vertices
          System.out.println("Shortest distances from source vertex " + src + ":");
          for(int i=0; i<dist.length; i++){
               System.out.println("Vertex " + i + ": " + dist[i]);
          }
          // To print the path from src to a destination vertex dest
          int dest = 5; // example destination vertex
          if(dist[dest] == Integer.MAX_VALUE){
               System.out.println("No path from " + src + " to " + dest);
          }else{
               List<Integer> path = new ArrayList<>();
               for(int v=dest; v!=-1; v=parent[v]){
                    path.add(v);
               }
               Collections.reverse(path);
               System.out.println("Shortest path from " + src + " to " + dest + ": " + path);
          }
     }

     // Shortest path in Directed Acyclic Graph (DAG) using Topological Sort. TC - O(V+E)
     public static void shortestPathDAG(ArrayList<Edge> graph[], int src){
          int dist[] = new int[graph.length];
          Arrays.fill(dist,Integer.MAX_VALUE);
          dist[src] = 0;
          Stack<Integer> s = new Stack<>();
          boolean vis[] = new boolean[graph.length];
          for(int i=0; i<graph.length; i++){
               if(!vis[i]){
                    topologicalSortUtil(graph,i,vis,s);
               }
          }
          while(!s.isEmpty()){
               int curr = s.pop();
               if(dist[curr] != Integer.MAX_VALUE){
                    for(int i=0; i<graph[curr].size(); i++){
                         Edge e = graph[curr].get(i);
                         int neigh = e.dest;
                         int newDist = dist[curr] + e.wt;
                    
                         if(newDist < dist[neigh]){
                              dist[neigh] = newDist;
                         }
                    }
               }
          }
          // Print shortest distances from src to all vertices
          System.out.println("Shortest distances from source vertex " + src + ":");
          for(int i=0; i<dist.length; i++){
               System.out.println("Vertex " + i + ": " + dist[i]);
          }
     } 
   
     //BELLMAN-FORD ALGORITHM for Shortest Path in Weighted Graph (Directed or Undirected) with negative weights (but no negative weight cycles) TC - O(V*E)
     public static void BellmanFord(ArrayList<Edge> graph[],int src){
          int dist[] = new int[graph.length];
          Arrays.fill(dist,Integer.MAX_VALUE);
          dist[src] = 0;
          //relax edges repeatedly |V| - 1   O(V*E)
          for(int i=1; i<graph.length; i++){ // O(V)
               //relax all edges.  O(E)
               for(int j=0; j<graph.length; j++){
                    for(int k=0; k<graph[j].size(); k++){
                         Edge e = graph[j].get(k);
                         int u = e.src;
                         int v = e.dest;
                         int wt = e.wt;
                         // relaxation step
                         if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]){
                              dist[v] = dist[u] + wt;
                         }
                    }
               }
          }
          // Check for negative-weight cycles
          for(int i=0; i<graph.length; i++){
               for(int j=0; j<graph[i].size(); j++){
                    Edge e = graph[i].get(j);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]){
                         System.out.println("Graph contains negative weight cycle");
                         return;
                    }
               }
          }
          // Print shortest distances from src to all vertices
          System.out.println("Shortest distances from source vertex " + src + ":");
          for(int i=0; i<dist.length; i++){
               System.out.println("Vertex " + i + ": " + dist[i]);
          }
     }

     // FLOYD's WARSHALL Algorithm - is an algorithm for finding the shortest distance b/w all the pairs of vertices in a weighted graph
     final static int INF = 99999; // infinity
     public static void FloydWarshall(int graph[][]){
          int n = graph.length;
          int dist[][] = new int[n][n];
          for(int i=0; i<graph.length; i++){
               for(int j=0; j<graph.length; j++){
                    dist[i][j] = graph[i][j];
               }
          }
          for(int k=0; k<n; k++){
               for(int i=0; i<n; i++){
                    for(int j=0; j<n; j++){
                         if(dist[i][k] != INF && dist[k][j] != INF && dist[i][k] + dist[k][j] < dist[i][j]){
                              dist[i][j] = dist[i][k] + dist[k][j];
                         }
                    }
               }
          }
          System.out.println("This Dist matrix shows the shortest distance b/w every pair of vertices ");
          for(int i=0; i<n; i++){
               for(int j=0; j<n; j++){
                    if(dist[i][j] == INF){
                         System.out.print("INF"+" ");
                    }else{
                         System.out.print(dist[i][j]+" ");
                    }
               }
               System.out.println();
          }
          // Detect Negative Cycle
          for(int i=0; i<n; i++){
               for(int j=0; j<n; j++){
                    if(dist[i][j]<0){
                         System.out.println("Negative Cycle!");
                         break;
                    }
               }
          }
     }

     // MINIMUM SPANNING TREE (MST) - Prim's Algorithm (using Priority Queue) TC - O(ElogV)
     public static void primMST(ArrayList<Edge> graph[]){
          int parent[] = new int[graph.length]; // To store the MST
          int key[] = new int[graph.length]; // To store the minimum weight edge for each vertex
          boolean mstSet[] = new boolean[graph.length]; // To track vertices included in MST

          Arrays.fill(key,Integer.MAX_VALUE);

          key[0] = 0; // start from vertex 0
          parent[0] = -1; // First node is always root of MST

          PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.dist - b.dist);
          pq.add(new Pair(0,0)); // (node, key)
          while(!pq.isEmpty()){
               Pair curr = pq.remove();
               int u = curr.node;
               mstSet[u] = true;
               for(int i=0; i<graph[u].size(); i++){
                    Edge e = graph[u].get(i);
                    int v = e.dest;
                    int wt = e.wt;
                    if(!mstSet[v] && wt < key[v]){
                         parent[v] = u;
                         key[v] = wt;
                         pq.add(new Pair(v,key[v]));
                    }
               }
          }
          // Print the edges of the MST
          System.out.println("Edges in the Minimum Spanning Tree:");
          for(int i=1; i<graph.length; i++){
               System.out.println(parent[i] + " - " + i + " (weight: " + key[i] + ")");
          }
          // Print the total weight of the MST
          int totalWeight = 0;
          for(int i=1; i<graph.length; i++){
               totalWeight += key[i];   
          }
          System.out.println("Total weight of the Minimum Spanning Tree: " + totalWeight);
     }    

 
     // Connecting cities with Minimum cost (Prim's Algorithm) TC - O(ElogV)

     public static void connectCities(int n, int connections[][]){
          // Create graph from connections
          ArrayList<Edge> graph[] = new ArrayList[n];
          for(int i=0; i<n; i++){
               graph[i] = new ArrayList<>();
          }
          for(int i=0; i<connections.length; i++){
               int u = connections[i][0];
               int v = connections[i][1];
               int wt = connections[i][2];
               graph[u].add(new Edge(u,v,wt));
               graph[v].add(new Edge(v,u,wt)); // Undirected graph
          }
          // Prim's Algorithm
          int cost = 0;
          PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.dist - b.dist);
          boolean vis[] = new boolean[n];
          pq.add(new Pair(0,0));
          while(!pq.isEmpty()){
               Pair curr = pq.remove();
               int u = curr.node;
               vis[u] = true;
               cost += curr.dist;
               for(Edge e : graph[u]){
                    int v = e.dest;
                    int wt = e.wt;
                    if(!vis[v]){
                         pq.add(new Pair(v,wt));
                    }
               }
          }
          // Check if all cities are connected
          for(int i=0; i<n; i++){
               if(!vis[i]){
                    System.out.println("Not all cities are connected.");
                    return;
               }
          }
          System.out.println("All cities are connected.");
          System.out.println("Minimum cost to connect all cities: " + cost);
     }

     // Disjoint Set Union (DSU) or Union-Find Data Structure
     static class DSU{
          int parent[];
          int rank[];
          DSU(int n){
               parent = new int[n];
               rank = new int[n];
               for(int i=0; i<n; i++){
                    parent[i] = i;
                    rank[i] = 0;
               }
          }
          public int find(int x){
               if(parent[x] == x){
                    return x;
               }
               return parent[x] = find(parent[x]); // Path compression
          }
          public void union(int u, int v){
               int pu = find(u);
               int pv = find(v);
               if(pu == pv){
                    return ; // Already in the same set
               }
               // Union by rank
               if(rank[pu] < rank[pv]){
                    parent[pu] = pv;
               } else if(rank[pu] > rank[pv]){
                    parent[pv] = pu;
               } else {
                    parent[pv] = pu;
                    rank[pu]++;
               }
          }
     }
     // Disjoint Set Union (DSU) or Union-Find Data Structure with path compression and union by size.
     static class DSU_Size{
          int parent[];
          int size[];         
          DSU_Size(int n){
               parent = new int[n];
               size = new int[n];
               for(int i=0; i<n; i++){
                    parent[i] = i;
                    size[i] = 1;
               }
          }

          public int find(int x){
               if(parent[x] == x){
                    return x;
               }
               return parent[x] = find(parent[x]); // Path compression
          }

          public void union(int u, int v){
               int pu = find(u);
               int pv = find(v);
               if(pu == pv){
                    return ; // Already in the same set
               }
               // Union by size
               if(size[pu] < size[pv]){
                    parent[pu] = pv;
                    size[pv] += size[pu];
               } else {
                    parent[pv] = pu;
                    size[pu] += size[pv];
               }
          }
     }
     // detect cycle in undirected graph using DSU TC - O(E*α(V)) where α is the Inverse Ackermann function (very slow
     public static boolean detectCycleDSU(ArrayList<Edge> graph[]){
          DSU dsu = new DSU(graph.length);
          for(int i=0; i<graph.length; i++){
               for(Edge e : graph[i]){
                    int u = e.src;
                    int v = e.dest;
                    if(dsu.find(u) == dsu.find(v)){
                         return true; // Cycle detected
                    }
                    dsu.union(u,v);
               }
          }
          return false; // No cycle found
     }
     // find connected components in undirected graph using DSU TC - O(E*α(V))
     public static void findConnectedComponentsDSU(ArrayList<Edge> graph[]){
          DSU dsu = new DSU(graph.length);
          for(int i=0; i<graph.length; i++){
               for(Edge e : graph[i]){
                    int u = e.src;
                    int v = e.dest;
                    dsu.union(u,v);
               }
          }
          HashMap<Integer, List<Integer>> components = new HashMap<>();
          for(int i=0; i<graph.length; i++){
               int parent = dsu.find(i);     
               components.putIfAbsent(parent, new ArrayList<>());
               components.get(parent).add(i);
          }
          System.out.println("Connected Components:");
          for(List<Integer> comp : components.values()){
               System.out.println(comp);
          }
     }

     // KRUSKAL'S ALGORITHM for Minimum Spanning Tree (MST) TC - O(ElogE)
     public static void kruskalMST(ArrayList<Edge> graph[]){
          ArrayList<Edge> edges = new ArrayList<>();
          for(int i=0; i<graph.length; i++){
               for(Edge e : graph[i]){
                    edges.add(e);
               }
          }
          
          // Sort edges based on weight
          Collections.sort(edges, (a, b) -> a.wt - b.wt);
          DSU dsu = new DSU(graph.length);
          int mstWeight = 0;
          System.out.println("Edges in the Minimum Spanning Tree:");
          for(Edge e : edges){
               int u = e.src;
               int v = e.dest;
               if(dsu.find(u) != dsu.find(v)){
                    dsu.union(u,v);
                    mstWeight += e.wt;
                    System.out.println(u + " - " + v + " (weight: " + e.wt + ")");
               }
          }
          System.out.println("Total weight of the Minimum Spanning Tree: " + mstWeight);
     }    

     // Kosaraju's Algorithm for Strongly Connected Components (SCC) in Directed Graph TC - O(V+E)
     public static void kosarajuSCC(ArrayList<Edge> graph[]){
          int n = graph.length;
          boolean vis[] = new boolean[n];
          Stack<Integer> s = new Stack<>();
          // Step 1: Perform DFS and fill stack according to finish times
          for(int i=0; i<n; i++){
               if(!vis[i]){
                    kosarajuDFS(graph, i, vis, s);
               }
          }
          // Step 2: Reverse the graph
          ArrayList<Edge> revGraph[] = new ArrayList[n];
          for(int i=0; i<n; i++){
               revGraph[i] = new ArrayList<>();
          }
          for(int i=0; i<n; i++){
               for(Edge e : graph[i]){
                    revGraph[e.dest].add(new Edge(e.dest, e.src, e.wt));
               }
          }
          // Step 3: Perform DFS on reversed graph in order of finish times
          Arrays.fill(vis,false);
          System.out.println("Strongly Connected Components:");
          while(!s.isEmpty()){
               int curr = s.pop();
               if(!vis[curr]){
                    List<Integer> scc = new ArrayList<>();
                    kosarajuDFSUtil(revGraph, curr, vis, scc);
                    System.out.println(scc);
               }
          }
     }
     
     public static void kosarajuDFS(ArrayList<Edge> graph[], int curr, boolean vis[], Stack<Integer> s){
          vis[curr] = true;
          for(Edge e : graph[curr]){
               int neigh = e.dest;
               if(!vis[neigh]){
                    kosarajuDFS(graph, neigh, vis, s);
               } 
          }
          s.push(curr);
     }
     public static void kosarajuDFSUtil(ArrayList<Edge> graph[], int curr, boolean vis[], List<Integer> scc){
          vis[curr] = true;
          scc.add(curr);
          for(Edge e : graph[curr]){
               int neigh = e.dest;      
               if(!vis[neigh]){
                    kosarajuDFSUtil(graph, neigh, vis, scc);
               }
          }
     }    
     // BFS & DFS Traversal of Graph in Matrix
     /*
        Each cell (i, j) is treated as a node.
        Neighbors are usually the 4 directions:
        Up (-1,0)
        Down (1,0)
        Left (0,-1)
        Right (0,1)
        
        Universal Matrix Graph Template
        int[] dr = {-1,1,0,0};
        int[] dc = {0,0,-1,1};

        for(int i=0;i<n;i++) {
         for(int j=0;j<m;j++) {
             if(condition && !vis[i][j]) {
               Call - DFS or BFS function
             }
         }
     }
      */

     // Directions -> up down left right
     int dr[] = {-1,1,0,0};
     int dc[] = {0,0,-1,1};

     // DFS Traversal of Graph in Matrix
     public void dfsMatrix(int grid[][], int r, int c, boolean vis[][]){
          vis[r][c] = true;
          for(int i=0; i<4; i++){
               // neighbor row and column
               int nr = r + dr[i];
               int nc = c + dc[i];
               if(nr >=0 && nr < grid.length && nc >= 0 && nc < grid.length && !vis[nr][nc]){
                    dfsMatrix(grid,nr,nc,vis);
               }
          }
     }

     // BFS Traversal of Graph in Matrix
     public void bfsMatrix(int grid[][], int r, int c, boolean vis[][]){
          Queue<int[]> q = new LinkedList<>();
          
          q.add(new int[]{r,c});

          while(!q.isEmpty()){
               int curr[] = q.remove();
               int cr = curr[0];
               int cc = curr[1];
               vis[cr][cc] = true;

               for(int i=0; i<4; i++){
                    // neighbor row and column
                    int nr = cr + dr[i];
                    int nc = cc + dc[i];
                    if(nr >=0 && nr < grid.length && nc >= 0 && nc < grid.length && !vis[nr][nc]){
                         q.add(new int[]{nr,nc});
                    }
               }
          }
     }
     // Bridges in a Graph (Articulation Edges) using DFS. TC - O(V+E)
     // Tarjan's Algorithm for finding bridges in a graph. A bridge is an edge whose removal increases the number of connected components in the graph.
     static int time = 0;
     public static void findBridges(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          int disc[] = new int[graph.length]; // discovery time of each vertex
          int low[] = new int[graph.length]; // lowest discovery time reachable from the vertex
          for(int i=0; i<graph.length; i++){
               if(!vis[i]){
                    findBridgesUtil(graph,i,-1,vis,disc,low);
               }
          }
     }
     public static void findBridgesUtil(ArrayList<Edge> graph[], int u, int parent, boolean vis[], int disc[], int low[]){
          vis[u] = true;
          disc[u] = low[u] = ++time;
          for(Edge e : graph[u]){
               int v = e.dest;
               if(!vis[v]){
                    findBridgesUtil(graph,v,u,vis,disc,low);
                    low[u] = Math.min(low[u],low[v]);
                    if(disc[u] < low[v]){ // if the lowest vertex reachable from subtree under v is below u in DFS tree, then u-v is a bridge
                         System.out.println("Bridge found: " + u + " - " + v);
                    }
               }else if(v != parent){
                    low[u] = Math.min(low[u],disc[v]);
               }
          }    
     }    
     // Artriculation Points in a Graph using DFS. TC - O(V+E)
     // Tarjan's Algorithm for finding articulation points in a graph. An articulation point is a vertex whose removal increases the number of connected components in the graph.
     // 3 cases for articulation point:
     // 1. u is root of DFS tree and has two or more disconnected children.
     // 2. u is not root and low value of one of its child is equal to discovery time of u.
     // 3. u is not root and low value of one of its child is more than discovery time of u.
     // for any u ,if it is a start of cycle, discovery time of u will be equal to low value of its child, so it will be an articulation point.
     public static void findArticulationPoints(ArrayList<Edge> graph[]){
          boolean vis[] = new boolean[graph.length];
          int disc[] = new int[graph.length]; // discovery time of each vertex
          int low[] = new int[graph.length]; // lowest discovery time reachable from the vertex
          boolean ap[] = new boolean[graph.length]; // articulation points
          for(int i=0; i<graph.length; i++){
               if(!vis[i]){
                    findArticulationPointsUtil(graph,i,-1,vis,disc,low,ap);
               }
          }
          System.out.println("Articulation Points:");
          for(int i=0; i<ap.length; i++){
               if(ap[i]){
                    System.out.print(i + " ");
               }
          }
          System.out.println();
     }
     
     
     public static void findArticulationPointsUtil(ArrayList<Edge> graph[], int u, int parent, boolean vis[], int disc[], int low[], boolean ap[]){
          vis[u] = true;
          disc[u] = low[u] = ++time;
          int children = 0; // count of children in DFS tree
          for(Edge e : graph[u]){
               int neigh = e.dest;
               if(neigh == parent){
                    continue; // ignore the edge to parent
               }else if(!vis[neigh]){
                    children++;
                    findArticulationPointsUtil(graph,neigh,u,vis,disc,low,ap);
                    low[u] = Math.min(low[u],low[neigh]);
                    // if u is not root and low value of one of its child is equal to discovery time of u.
                    if(parent != -1 && disc[u] <= low[neigh]){
                         ap[u] = true;
                    }
               }else{ // back edge neigh already visited and is not parent of u, then update low value of u for parent function calls.
                    low[u] = Math.min(low[u],disc[neigh]);  
               }
          }
          // if u is root of DFS tree and has two or more disconnected children.
          if(parent == -1 && children > 1){
               ap[u] = true;
          } 
     }
     
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);

          int v = 7;
          ArrayList<Edge> UDgraph[] = new ArrayList[v];
          /*
              1 -- 3
             /     | \
            0      |  5 -- 6
             \     | /
              2 -- 4
          
          */
          //createGraph(UDgraph);

          // Directed Graph
          int V = 6;
          ArrayList<Edge> Dgraph[] = new ArrayList[V];
          /*
                 0 → 1
                 ↓   ↓
                 2 → 3
                 ↓   ↓
                 4 → 5
           */
          createDirGraph(Dgraph); 

          // Directed Acyclic Graph
          // int v = 6;
          // ArrayList<Edge> graph[] = new ArrayList[v];
          /*
                 0 ← 4 → 1
                 ↑       ↑
                 5 → 2 → 3   
           */
          //createDirAcyclicGraph(graph);

          System.out.println();
          System.out.print("BFS :");
          bfs(Dgraph);
          //BFStraversal(graph);
          System.out.println();
          System.out.print("DFS :");
          dfs(Dgraph);
          //DFStraversal(graph, 0,new boolean[v]);
          System.out.println();
          //findNodesEdges(graph);
          // detectCycleDir(graph);
          // findCycleLength(graph);
          // findCycleUndGraph(graph);
          // topologicalSort(graph);
          // kahnTopologicalSortOutdegree(graph);
          // allPaths(Dgraph, 0, 4, new boolean[v], new ArrayList<>());
          // DFStraversalStack(graph);
          // int src = 0;
          // Dijkstra(Dgraph, src);
          // BellmanFord(Dgraph, src);

          // create graph for floyd's Warshall Algo
          //int graph[][] = { { 0, 5, INF, 10 },{ INF, 0, 3, INF },{ INF, INF, 0, 1 },{ INF, INF, INF, 0 } };
          //FloydWarshall(graph);

          //MST
          // primMST(Dgraph);
          // // connect cities with minimum cost
          // int connections[][] = {{0,1,4},{0,2,3},{1,2,1},{1,3,2},{2,3,4}};
          // connectCities(4, connections);

          // DSU dsu = new DSU(5);
          // dsu.union(0,1);
          // dsu.union(1,2);
          // System.out.println("Find(0) : "+dsu.find(0)); // 0
          // System.out.println("Find(1) : "+dsu.find(1)); // 0
          // System.out.println("Find(2) : "+dsu.find(2   )); // 0
          // System.out.println("Find(3) : "+dsu.find(3)); // 3
          // System.out.println("Find(4) : "+dsu.find(4)); // 4     
          // Kruskal's Algorithm for MST
          kruskalMST(Dgraph);   
     }
}
