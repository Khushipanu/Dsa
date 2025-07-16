import java.util.*;
public class TopView {
    public static class Node{  //Node class
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
        }
    }
    static class Info{    //Info class
        Node node;
        int hd;
        public Info(Node node,int hd){
            this.node=node;
            this.hd=hd;
        }
    }
    public static void topView(Node root){
        //level order traversal
        Queue<Info> q=new LinkedList<>();

        HashMap<Integer,Node> mp=new HashMap<>();
        int min=0,max=0;

        q.add(new Info(root,0));  //root ka horizontal distance by default 0 hai
        q.add(null);
        while(!q.isEmpty()){
            Info curr=q.remove();
            if(curr==null){
                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null);
                }
            }
            else{
                if(!mp.containsKey(curr.hd)){ //map mai hd contain nhi krta
                    mp.put(curr.hd,curr.node);  //key //value
                }

                if(curr.node.left!=null){
                    q.add(new Info(curr.node.left,curr.hd-1));
                    min=Math.min(min,curr.hd-1);
                }
                if(curr.node.right!=null){
                    q.add(new Info(curr.node.right,curr.hd+1));
                    max=Math.max(max,curr.hd+1);
                }
            }
         
          
        }
        for(int i=min;i<=max;i++){
            System.out.print(mp.get(i).data+" ");
        }
        System.out.println();

    }
    //      1
    //   2        3 
    //4     5 6     7
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node (2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        topView(root);
        
    }
    
}
