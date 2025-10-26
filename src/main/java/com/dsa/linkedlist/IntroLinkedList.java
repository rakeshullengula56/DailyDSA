package com.dsa.linkedlist;
class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class IntroLinkedList {
    public static void main(String[] args) {
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        head=insertBegin(head,5);
        head=insertEnd(head,50);
        head=insertPosition(head,45,6);
        head=DeleteBegin(head);
        head=DeleteEnd(head);
        head=DeletePos(head,5);
        printList(head);
    }

    public static void printList(Node head){
        while(head!=null){
            System.out.println(head.data+" ");
            head=head.next;
        }
    }

    public static Node insertBegin(Node head, int x){
        Node temp=new Node(x);
        if(head==null){
            return temp;
        }
        temp.next=head;
        return temp;
    }
    public static Node DeleteBegin(Node head){

        if(head==null){
            return null;
        }
        return head.next;
    }

    public static Node DeleteEnd(Node head){

        if(head==null){
            return null;
        }
        Node curr=head;
        while(curr.next.next!=null){
            curr=curr.next;
        }
        curr.next=null;
        return head;
    }
    public static Node DeletePos(Node head,int pos){
        if(pos==1){
            return null;
        }
        int i=1;
        Node prev=null;
        Node curr=head;
        while(i<=pos-1&&curr!=null){
            prev=curr;
            curr=curr.next;
            i++;
        }
        if(curr==null){
            return head;
        }
        prev.next=curr.next;
        return head;
    }

    public static Node insertEnd(Node head, int x){
        Node temp=new Node(x);
        if(head==null){
            return temp;
        }
        Node curr=head;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.next=temp;
        return head;
    }

    public static Node insertPosition(Node head, int x, int pos){
        Node temp=new Node(x);
        if(pos<1){
            System.out.println("Invalid position");
        }
        if(pos==1){
            temp.next=head;
            return temp;
        }
        Node curr=head;
        int i=1;
        while(i<=pos-2&&curr!=null){
            curr=curr.next;
            i++;
        }
        if(curr==null){
            System.out.println("Position out of scope");
            return head;
        }
        temp.next=curr.next;
        curr.next=temp;
        return head;
    }

}

