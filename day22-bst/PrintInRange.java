public class PrintInRange {
        public static class Node{
            int data;
            Node left;
            Node right;
            Node(int data){
                this.data=data;
            }
        }
        public static Node insert(Node root,int data){
            if(root==null){
                root=new Node(data);
                return root;
            }
            if(root.data>data){
                root.left=insert(root.left,data);
            }
            else{
                root.right=insert(root.right,data);
            }
            return root;
        }

        public static void printInrange(Node root,int k1,int k2){
            if(root.data>=k1 && root.data<=k2){
                printInrange(root.left,k1,k2);
                System.out.print(root.data +" ");
                printInrange(root.right,k1,k2);
            }
            else if(root.data<k1){
                printInrange(root.left,k1,k2);
            }
            else{
                printInrange(root.right,k1,k2);
            }
        }
      
      
        public static void inorder(Node root){
            if(root==null){
                return;
            }
            inorder(root.left);
            System.out.println(root.data +" ");
            inorder(root.right);
        }
    
      
        public static void main(String args[]){
            int values[]={8,5,3,1,4,6,10,11,14};
            Node root=null;
            for(int i=0;i<values.length;i++){
                root=insert(root,values[i]);
            }
           inorder(root);
           printInrange(root,5,11);
      
        }
        
    }
    
    
