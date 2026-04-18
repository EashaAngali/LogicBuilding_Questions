package Stack;
 class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}
class MyStack{
     Node head;
     int len=0;
     int peek() throws Exception{
         if(head==null) {
             throw new Exception("Stack Underflow Error");
         }

         return head.data;
     }
     int pop() throws Exception{
         if(head==null) {
             throw new Exception("Stack Underflow Error");
         }
         int x=head.data;
         head=head.next;
         len--;
         return x;
     }
     void push(int data){
         Node temp= new Node(data);
         if(head==null) head=temp;
         else{
             temp.next=head;
             head=temp;

         }
         len++;
     }
     void display(){
         Node temp = head;
         System.out.print("[");
         while(temp!=null) {
             System.out.print(temp.data + " ");
             temp = temp.next;
         }
         System.out.print("]");
         System.out.println();
     }
     int size(){
         return len;
     }
}
public class StackFunctions {
    public static void main(String[] args) throws Exception {
     MyStack st=new MyStack();
     st.pop();
     st.push(10);
     st.push(20);
     st.push(30);
     st.display();
        System.out.println(st.pop());
     st.display();
        System.out.println( st.peek());
        System.out.println(st.size());

    }
}
