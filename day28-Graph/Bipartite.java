import java.util.*;
public class Bipartite{
    public static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s,int d){
            this.src=s;
            this.dest=d;
          
        }
      }
        public static void createGraph(ArrayList<Edge> graph[]){
          for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
          }

         graph[0].add(new Edge(0,1));
         graph[0].add(new Edge(0,2));  

         graph[1].add(new Edge(01,0));
         graph[1].add(new Edge(1,3));  
        

         graph[2].add(new Edge(2,0));
         graph[2].add(new Edge(2,4));  
        

        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,4));  
        

        graph[4].add(new Edge(4,2));
        graph[4].add(new Edge(4,3));  

          }
          public static boolean bipartite(ArrayList<Edge> [] graph){
            //if graph doesnt have cycle that is barpartite graph
            int color[]=new int[graph.length];
            for(int i=0;i<color.length;i++){
                color[i]=-1;

            }
            Queue<Integer> q=new LinkedList<>();
            for(int i=0;i<graph.length;i++){
                if(color[i]==-1){   //BFS
                    q.add(i);
                    color[i]=0; //yellow
                    while(!q.isEmpty()){
                        int curr=q.remove();
                        for(int j=0;j<graph[curr].size();j++){
                            Edge e=graph[curr].get(j);
                            //no color
                            if(color[e.dest]==-1){
                                int nextColor=color[curr]==0? 1:0;  //opposite color dena hai
                                color[e.dest]=nextColor;
                                q.add(e.dest);
                            } else if(color[e.dest]==color[curr]){
                                return false;  // not bipartite
                            }

                        }
                    }

                }
            }
            return true;
          }
    
    public static void main(String args[]){
        int V=5;
        ArrayList<Edge> graph[]=new ArrayList[V];
        createGraph(graph);
        System.out.println(bipartite(graph));
    }
}