import java.util.*;

public class AllPaths {
    public static class Edge{
        int source;
        int dest;
        public Edge(int s,int d){
            this.source=s;
            this.dest=d;
     }
  }
  public static void createGraph(ArrayList<Edge> graph[]){
     for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
          }

         graph[5].add(new Edge(5,0)); 
         graph[5].add(new Edge(5,2));  
        
        graph[0].add(new Edge(0,3));
     
        graph[2].add(new Edge(2,3));

         graph[3].add(new Edge(3,1));

          graph[4].add(new Edge(4,3));
           graph[4].add(new Edge(4,0));
       
       
       
    
  }
  public static void printAllPath(ArrayList<Edge> graph[],int source,int dest,String s){
    if(source==dest){
        System.out.println(s+dest);
        return;
    }
    for(int i=0;i<graph[source].size();i++){
        Edge e=graph[source].get(i);
        printAllPath(graph, e.dest, dest, s+source);

    }
  }
    public static void main(String args[]){
          int V=6;
        ArrayList<Edge> graph[]=new ArrayList[V];
        createGraph(graph);
        int source=5,dest=1;
        printAllPath(graph, source, dest, "");

    }
    
}
