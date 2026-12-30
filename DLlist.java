import java.util.*;
public class DLlist {
     public static class Node{
          int data;
          Node next;
          Node prev;
          public Node(int data){
               this.data = data;
               this.next = null;
               this.prev = null;
          }
     }
     public static Node head;
     public static Node tail;
     public static int size;

     public void addFirst(int data){
          Node newNode = new Node(data);
          size++;
          if(head == null){
               head = tail = newNode;
               return;
          }
          newNode.next = head;
          head.prev = newNode;
          head = newNode;
     }
     public void addLast(int data){
          Node newNode = new Node(data);
          size++;
          if(head == null){
               head = tail = newNode;
               return;
          }
          tail.next = newNode;
          newNode.prev = tail;
          tail = newNode;
     }
     public void removeFirst(){
          if(size== 0 ){
               System.out.println("Doubly Linked List is Empty!");
               return;
          }
          if(size ==1){
               head = tail = null;
               size =0;
               return;
          }
          Node temp = head;
          head = head.next;
          head.prev = null;
          temp.next = null;
     }
     public void removeLast(){
          if(size == 0){
               System.out.println("Doubly Linked List !");
               return;
          }
          if(size ==1){
               head = tail = null;
               size = 0;
               return;
          }
          Node temp = tail;
          tail = tail.prev;
          tail.next = null;
          temp.prev = null;
     }
     public void reverseDll(){
          Node prev = null;
          Node curr = head;
          Node next;
          while(curr != null){
               next = curr.next;
               curr.next = prev;
               curr.prev = next; //extra step
               prev = curr;
               curr = next;
          }
          head = prev;
     }
     public void printDLL(){
          if(head == null){
               System.out.println("Doubly Linked List is Empty!");
               return;
          }
          Node temp = head;
          while(temp != null){
               System.out.print(temp.data+"<->");
               temp = temp.next;
          }
          System.out.println("null");
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          DLlist dll = new DLlist();
          dll.addLast(0);
          dll.addLast(1);
          dll.addLast(2);
          dll.addLast(3);
          dll.addLast(4);
          dll.addFirst(-1);
          dll.removeFirst();
          dll.printDLL();
          dll.reverseDll();
          dll.printDLL();
     }
     
}
