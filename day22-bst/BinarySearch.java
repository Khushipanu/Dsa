public class BinarySearch {
    public static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
        }
    }
    public static boolean binarySearch(Node root,int key){
        if(root==null){
            return false;
        }
        if(root.data==key){
            return true;
        }
        if(root.data>key){
           return binarySearch(root.left, key);
        }
        else{
            return binarySearch(root.right,key);
            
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
    public static Node delete(Node root,int val){
        if(root.data<val){
            root.right=delete(root.right,val);
        }
        if(root.data>val){
            root.left=delete(root.left,val);
        }
        else{ //root hi del krna hai
            //case 1 //leaf node
            if(root.left==null && root.right==null){
                return null;
            }
            //case 2 single child
            if(root.left==null){
                return root.right;
            }
            else if(root.right==null){
                return root.left;
            }
            //case 3-both children
            Node IS=findInorderSuccessor(root.right);
            root.data=IS.data;
            root.right=delete(root.right,IS.data);
        }
        return root;
    }
    public static Node findInorderSuccessor(Node root){
        while(root.left!=null){
            root=root.left;
        }
        return root;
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
        int values[]={5,2,4,3,7,1};
        Node root=null;
        for(int i=0;i<values.length;i++){
            root=insert(root,values[i]);
        }
    //    inorder(root);
    //    System.out.println();
    //    if(binarySearch(root, 4)){
    //     System.out.println("found");
    //    }
    //    else{
    //     System.out.println("not found");
    //    }
    root=delete(root,1);
    inorder(root);
    }
    
}
