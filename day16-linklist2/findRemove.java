import java.util.*;
public class findRemove {
    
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

public static int getEle(int idx){
    Node temp=head;
    for(int i=1;i<=idx;i++){
        temp=temp.next;
    }
    return temp.data;
}
public static void removeN(int n){
    Node temp=head;
    int size=0;
    while(temp!=null){
        temp=temp.next;
        size++;
    }
    if(n==size){
        head=head.next;
        return;
    }
    int i=1;
    int k=size-n;
    Node prev=head;
   while(i<k){
    prev=prev.next;
    i++;
   }
   prev.next=prev.next.next;
   return;
}


// public static Node removeN(int k){            //pw
//     Node slow=head;
//     Node fast=head;
//     for(int i=1; i<=k; i++){
//         fast=fast.next;
//     }
//     if(fast==null){
//         head=head.next;
//         return head;

//     }
//     while(fast.next!=null){
//         slow=slow.next;
//         fast=fast.next;
//     }
//     slow.next=slow.next.next;
//     return head;
// }

public static void intersection(Node headA,Node headB){
    Node tempA=headA;
    Node tempB=headB;
    int lenA=0;
    int lenB=0;
    while(tempA!=null){
        tempA=tempA.next;
        lenA++;
    }
    while(tempB!=null){
       tempB=tempB.next;
       lenB++;
    }
    tempA=headA;
    tempB=headB;
    if(lenA>lenB){
       int steps=lenA-lenB;
       for(int i=1; i<=steps;i++){
        tempA=tempA.next;
       }
    }
    else{
        int steps=lenB-lenA;
        for(int i=1; i<=steps;i++){
            tempB=tempB.next;
        }
        while(tempA!=tempB){
            tempA=tempA.next;
            tempB=tempB.next;
        }

    }
    

}
public static void display(){
    Node temp=head;
    while(temp!=null){
        System.out.println(temp.data);
        temp=temp.next;
    }
}
    }

    public static void main(String args[]){
        linklist ll=new linklist();
        ll.addFirst(1);
        ll.addFirst(12);
        ll.addFirst(5);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        // ll.removeN(3);
        ll.display();
        int r= ll.getEle(4);
        System.out.println(r);

    }
}
