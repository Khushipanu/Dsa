import java.util.*;
public class BellmanFord {
     public static class Edge{
        int source;
        int dest;
        int weight;
        public Edge(int s,int d,int w){
            this.source=s;
            this.dest=d;
            this.weight=w;
        }
    }
    public static void createGraph(ArrayList<Edge> graph[]){
          for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
          }

         graph[0].add(new Edge(0,1,2)); 
         graph[0].add(new Edge(0,2,4));  
        
         graph[1].add(new Edge(1,2,-4));

         graph[2].add(new Edge(2,3,2));
     
         graph[3].add(new Edge(3,4,4));

         graph[4].add(new Edge(4,1,-1));

          }

          public static void bellmaFord(ArrayList<Edge> graph[],int src){
            //0(v*E)
              int dist[]=new int[graph.length];
              for(int i=0;i<dist.length;i++){
                if(i!=src){
                    dist[i]=Integer.MAX_VALUE;
                }
                }
                  int V=graph.length;
                //algo-o(V)
                for(int i=0;i<V-1;i++){  //if V=5 then 0 1 2 3 is total of 4 i.e. V-1
                    //o(E)
                    for(int j=0;j<graph.length;j++){
                        for(int k=0;k<graph[j].size();k++){
                            Edge e=graph[j].get(k);
                            // u v and wt ab nikaal skte hai e se
                            int u=e.source;
                            int v=e.dest;
                            int wt=e.weight;

                            if(dist[u]!=Integer.MAX_VALUE &&  dist[u] + wt< dist[v]){  //infinity ke case mai updatation nhi krna already bhut badi hai
                                dist[v]=dist[u] +wt; 
                            }


                        }
                    }
                    
              }
              for(int i=0;i<dist.length;i++){
                System.out.print(dist[i]);
              }
              System.out.println();
          }
        
    public static void main(String args[]){
        int V=5;
        ArrayList<Edge> graph[]=new ArrayList[V];
        createGraph(graph);
       
        bellmaFord(graph, 0);
    }
    
    
}
