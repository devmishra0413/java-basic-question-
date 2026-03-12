import java.util.*;
public class Main{
    public static class node{
        int data;
         node next;
        public node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static node head;
    public static node tail;

    public void addFirst(int data){
        node newnode=new node(data);
                if(head==null) {
                    head = tail = newnode;
                }
                newnode.next=head;
                head=newnode;
    }

    public void add(int idx,int data){
        node newnode=new node();
        node temp=head;
        int i=0;
        while(i<=idx-1){
            temp=temp.next;
            i++;
        }
        newnode.next=temp.next;
        temp.next=newnode;
    }



    public void print(int daya) {
        node temp = head;
        while(temp != null){
            System.out.print(temp.data+"-->");
            temp=temp.next;
        }
    }

    public static void main(String args[]){
        LinkedList ll=new LinkedList();
        ll.addFirst(8);
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.add(6);

        ll.print();
    }
}
