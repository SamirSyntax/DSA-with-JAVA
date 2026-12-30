import java.util.*;

public class CircularLL {
     public static class Node{
          int data;
          Node next;
          public Node(int data){
               this.data = data;
               this.next = null;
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
          head = newNode;
          tail.next = head;

     }
     public void addLast(int data){
          Node newNode = new Node(data);
          size++;
          if(head == null){
               head = tail = newNode;
               return;
          }
          tail.next = newNode;
          tail  = newNode;
          tail.next = head;
     }
     public void removeFirst(){
          if(size==0){
               System.out.println("Circular ll is empty");
               return;
          }
          if(size == 1){
               head = tail = null;
               size = 0;
               return;
          }
          Node temp = head;
          head = head.next;
          tail.next = head;
          temp.next = null;
     }
     public void removeLast(){
          if(head == null){
               System.out.println("Circular ll is Empty!");
               return;
          }
          if(size == 1){
               head = tail = null;
               size = 0;
               return;
          }
          Node temp = head;
          while(temp.next.next != head){
               temp = temp.next;
          }
          temp.next = head;
     }
     public void printCLL(){
          if(head == null){
               System.out.println("Circular linked List is Empty");
               return;
          }
          Node temp = head;
          while(temp.next != head){
               System.out.print(temp.data+"->");
               temp = temp.next;
          }
          System.out.println(temp.data+"->"+head.data);
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          CircularLL cll = new CircularLL();
          cll.addLast(1);
          cll.addLast(2);
          cll.addLast(3);
          cll.addLast(4);
          cll.addLast(5);
          cll.removeFirst();
          cll.removeLast();
          cll.printCLL();
          System.out.println();
     }
}
