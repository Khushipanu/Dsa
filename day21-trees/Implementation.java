import java.util.*;
public class Implementation {

    public static class Node{  //Node class
        int data;
        Node left;
        Node right;
        Node (int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    
    static class BinaryTree{
        static int idx=-1;//hr level main update hoga
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newNode=new Node(nodes[idx]);
            newNode.left=buildTree(nodes);
            newNode.right=buildTree(nodes);
            return newNode;

        }
        public static void preorder(Node root){ //pre-order traversal
            if(root==null){ //yaa to hum leaf pe hai ya fir poora ka poora khali hai
                return;

            }
            System.out.println(root.data); //printing root
            preorder(root.left); //printing left subtree
            preorder(root.right); //printing right subtree
            
        }
        public static void inorder(Node root){ //in-order-traversal
            if(root==null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data +" ");
            inorder(root.right);
        }
        public static int height(Node root){
            if(root==null){
                return 0;
            }
            int lh=height(root.left);
            int rh=height(root.right);
            return Math.max(lh,rh) +1;
        }
        public static void levelorder(Node root){ //level order traversal
            if(root==null)
            return;
            Queue<Node> q=new LinkedList<>();
            q.add(root);
            q.add(null);

            while(!q.isEmpty()){
                Node currNode=q.remove();
                if(currNode==null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }
                    q.add(null);
                }
                else{
                    System.out.println(currNode.data+" ");
                    if(currNode.left!=null){
                        q.add(currNode.left);
                    }
                    if(currNode.right!=null){
                        q.add(currNode.right);
                    }
                }
            }

        }
        public static int count(Node root){
            if(root==null){
                return 0;
            }
            int leftCount=count(root.left);
            int rightCount=count(root.right);
            return leftCount + rightCount +1;
        }
        public static int sum(Node root){
            if(root==null){
                return 0;
            }
            int leftSum=sum(root.left);
            int rightSum=sum(root.right);
            return leftSum + rightSum + root.data;
        }
    }

    public static void main(String args[]){ //main function
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree=new BinaryTree();
        Node root=tree.buildTree(nodes);
    //    System.out.print(root.data);
        // tree.preorder(root);
        tree.levelorder(root);
        System.out.println(tree.height(root));
        System.out.println(tree.count(root));
        System.out.println(tree.sum(root));

    }
    
}
