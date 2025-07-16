public class deleting {
    static class Node{
        int data;
        Node left;
        Node right;
        Node (int data){
            this.data=data;
        }
    }
    public static Node createBst(Node root,int val){
        if(root==null){
            root=new Node(val);
            return root;  //result of current recursive call
        }

        if(root.data>val){
            root.left=createBst(root.left,val);
        }
        else{
            root.right=createBst(root.right,val);
        }
        return root;
    }


    public static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }

    public static void delete(Node root,int target){  
        if(root==null){
            return;
        }
        if(root.data>target){  //go left
            if(root.left==null) return;
            if(root.left.data==target) { 
                 Node l=root.left;  //l is the node which is being deleted
                if(l.left==null  && l.right==null){  //0 child
                    root.left=null;
                } 
                else if(l.left==null || l.right==null){  //1 child 
                    if(l.left!=null) root.left=l.left;
                    else root.left=l.right;
                }
            
                else{//2 child
                    Node curr=l;
                    Node pred=curr.left;
                    while(pred.right!=null)  pred=pred.right;
                    delete(root,pred.data);
                    pred.left=curr.left;
                    pred.right= curr.right;
                    root.left=pred;
                }
            }

            else delete(root.left,target); 
        }
        else{ //go right
            if(root.right==null) return ;
            if(root.right.data==target){
                Node r=root.right;
                if(r.left==null && r.right==null)  root.right=null;
                else if(r.left==null|| r.right==null){
                    if(r.left!=null) root.right=r.left;
                    else root.right=r.right;
                }
                else{
                    Node curr=r;
                    Node pred=curr.left;
                    while(pred.right!=null)  pred=pred.right;
                    delete(root,pred.data);
                    pred.left=curr.left;
                    pred.right= curr.right;
                    root.right=pred;

                }
            }
            else delete(root.right,target);
        }
        }
    
        public static Node deleteNode(Node root,int target){
            Node temp=new Node(Integer.MAX_VALUE);
            temp.left=root;
            delete(temp,target);
            root=temp.left;
            return root;
        }

        public static void main(String[] args) {
            int values[] = {1, 4, 3, 2, 6, 7, 28, 9};
          
            Node root = null;
            for (int i = 0; i < values.length; i++) {
                root = createBst(root, values[i]);
            }
    
            System.out.println("Before deletion:");
            inorder(root);
            System.out.println();
    
            // Delete node with value 28
            root = deleteNode(root, 28);
    
            System.out.println("After deletion:");
            inorder(root);
            System.out.println();
        }
    }

