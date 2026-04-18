package LinkedList;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}
class Linkedlist{
    Node head;
    Node tail;
    int size=0;
    int search(int val){
        if(head==null) return -1;
        Node temp=head;
        int idx=0;
        while(temp != null){
            if (temp.val==val) {
                return idx;
            }
                temp = temp.next;
                idx++;

        }
        return -1;
    }
    void AddAtHead(int val){
        Node temp=new Node(val);
        if(head==null) head=tail=temp;
        else {
            temp.next = head;
            head = temp;
            size++;
        }
    }
    void display(){
        if (head==null) return;
        Node temp= head;
        while(temp!=null) {
            System.out.print(temp.val + " ");
             temp=temp.next;
        }
        System.out.println();
    }
    void AddAtTail(int val){
        Node temp= new Node(val);
        if(tail==null) head=tail=temp;
        else {
            tail.next=temp;
            tail=temp;
            size++;
        }
    }
    void get(int idx){
        Node temp=head;
     for(int i=0;i<idx;i++) {
         temp=temp.next;
     }
         System.out.println(temp.val);

    }
    void deleteAtHead(){
        if (head==null) {
            System.out.println("List Empty");
            return;
        }
        else {
            head=head.next;
            size--;
        }
        if (head.next== null){
            tail=head;
        }
    }
    void insert(int val,int idx){
        if (idx<0|| idx>size) System.out.println("Invalid Index!");
        else if (idx==0) AddAtHead(val);
        else if (idx==size)  AddAtTail(val);
        else {
            Node temp=head;
            for(int i=1;i<idx;i++){
                temp = temp.next;
            }
            Node t=new Node(val);
            t.next=temp.next;
            temp.next=t;
            size++;
        }
    }
    void print(){
        System.out.println(size);
    }
    void delete(int idx){
        if(idx < 0 || idx >= size){
            System.out.println("Invalid Index!");
            return;
        }
        if(idx==0){
            deleteAtHead();
            return;
        }
        Node temp=head;
        for (int i=1;i<idx;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        if (idx==size-1) tail=temp;
        size--;
    }
}

public class basic {
    public static void main(String[] args) {
      Linkedlist ll = new Linkedlist();
      ll.AddAtHead(10);
      ll.AddAtHead(20);
      ll.AddAtHead(30);
      ll.AddAtTail(50);
      ll.AddAtTail(70);
      ll.display();
      ll.get(2);
      ll.get(1);
      ll.deleteAtHead();
      ll.display();
      System.out.println(ll.search(10));
      ll.insert(60,2);
      ll.display();
      ll.print();
      ll.delete(1);
      ll.display();
    }
}
