import java.util.*;

public class DijkstraAlgo {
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
        
        graph[1].add(new Edge(1,3,7));
        graph[1].add(new Edge(1,2,1));

        graph[2].add(new Edge(2,4,3));
     
        graph[3].add(new Edge(3,5,1));

        graph[4].add(new Edge(4,3,2));
        graph[4].add(new Edge(4,5,5));
        


          }
          static class Pair implements Comparable<Pair>{
            int n;
            int path;
            public Pair(int n,int path){
                this.n=n;
                this.path=path;
            }
            @Override
            public int compareTo(Pair p2){
               return this.path - p2.path;  //path based sorting for pairs
            }
          }

          public static void dijkstra(ArrayList<Edge> graph[],int source){
            int dist[]=new int[graph.length];   //dist[i]=> src to i
            for(int i=0;i<graph.length;i++){
                if(i!=source){
                    dist[i]=Integer.MAX_VALUE;
                }
            }
            boolean isVisited[]=new boolean[graph.length];
            PriorityQueue<Pair> pq=new PriorityQueue<>();
            
            pq.add(new Pair(source,0));
            while(!pq.isEmpty()){
                Pair curr=pq.remove();
                if(!isVisited[curr.n]){
                    isVisited[curr.n]=true;
                    for(int i=0;i<graph[curr.n].size();i++){
                        Edge e=graph[curr.n].get(i);
                        int u=e.source;
                        int v=e.dest;
                        int w=e.weight;
                        if(dist[u]+ w < dist[v]){
                            dist[v]=dist[u] + w;  //updated short path
                            pq.add(new Pair(v,dist[v]));
                        }
                    }
                }
            }
              //print 
              for(int i=0;i<dist.length;i++){
                System.out.print(dist[i] +" ");
              }
              System.out.println();

          }
    public static void main(String args[]){
        int V=6;
        ArrayList<Edge> graph[]=new ArrayList[V];
        createGraph(graph);
        int source=0;
        dijkstra(graph,0);

    }
    
}
