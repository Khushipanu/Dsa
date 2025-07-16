public class Mirror {

    public static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;      
        }
    }
        public static Node createBst(Node root,int val){
            if(root==null){
                root=new Node(val);
                return root;
            }
            if(root.data>val){
               root.left= createBst(root.left,val);
            }
            else{
                root.right=createBst(root.right,val);
            }
            return root;
        }
        
    public static Node createMirror(Node root){
        if(root==null){
            return null;
        }
       Node leftS=createMirror(root.left);
       Node rightS=createMirror(root.right);
       root.left=rightS;
       root.right=leftS;
       return root;
    }

    public static void preOrder(Node root){
        if(root==null){
            return ;
        }
        System.out.print(root.data +" ");
        preOrder(root.left);
        preOrder(root.right);
    }

     public static void main(String args[]){

        int values[]={8,10,5,11,6,3};
        Node root=null;
        for(int i=0;i<values.length;i++){
            root=createBst(root,values[i]);
        }
        root=createMirror(root);
        preOrder(root);
       
       
}
}