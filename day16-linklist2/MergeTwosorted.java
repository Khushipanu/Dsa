import java.util.*;//correct main function of this code
public class MergeTwosorted {
    public static class linklist{
        public static class Node{
            int data;
            Node next;
            Node(int data){
                this.data=data;
                this.next=null;
            }
        }
        public static Node head=null;
        public static Node tail=null;

        public static void addFirst(int data){
            Node newnode=new Node(data);
            if(head==null){
                head=tail=newnode;
                return;
            }
            newnode.next=head;
            head=newnode;
    }
    public static void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public static Node mergerTwolist(Node headA,Node headB){
        Node tempA=headA;
        Node tempB=headB;
        Node head=new Node(100);
        Node temp=head;

        while(tempA!=null && tempB!=null){
            if(tempA.data < tempB.data){
                Node a=new Node(tempA.data);
                temp.next=a;
                temp=a;
                tempA=tempA.next;

            }
            else{
                Node a=new Node(tempB.data);
                temp.next=a;
                temp=a;
                tempB=tempB.next;

            }  
        }
        if(tempA==null){
            temp.next=tempB;
        }
        else{
            temp.next=tempA;
        }
        return head.next;
    }
    
    }
    public static void main(String args[]){
        linklist listA=new linklist();
        linklist listB=new linklist();
        listA.addFirst(4);
        listA.addFirst(5);
        listA.addFirst(9);
        listA.addFirst(8);

        listB.addFirst(25);
        listB.addFirst(54);
        listB.addFirst(35);
        listB.addFirst(75);

        linklist.Node mergedHead = listA.mergerTwolist(listA.head, listB.head);
        listA.display(mergedHead);
      
       
    }

}
