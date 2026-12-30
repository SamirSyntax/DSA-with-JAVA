//                               QUEUE Data Sturcture

/*
// Implementation of Queue using Array

import java.util.*;
public class QueueDS{
     static class Queue{
          static int arr[];
          static int size;
          static int rear;
          
          Queue(int n){
               arr = new int[n];
               size = n;
               rear = -1;
          }
          
          //is Empty() method
          public static boolean isEmpty(){
               return rear == -1;
          }
          
          // Add Method
          public static void Add(int val){
               if(rear == size-1){
                    System.out.println("Queue is full!");
                    return;
               }
               rear++;
               arr[rear] = val;
          }
          
          // Remove Method. O(n)
          public static int remove(){
               if(isEmpty()){
                    System.out.println("Queue is Empty!");
                    return -1;
               }
               int front = arr[0];
               // to delete val at 0th index
               for(int i=0; i<rear; i++){
                    arr[i] = arr[i+1];
               }
               rear--;
               return front;
          }
          
          // Peek Method. O(1)
          public static int peek(){
               if(isEmpty()){
                    System.out.println("Empty Queue!");
                    return -1;
               }
               return arr[0];
          }
          
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          
          Queue q = new Queue(5);
          q.Add(1);
          q.Add(2);
          q.Add(3);
          q.Add(4);
          q.Add(5);
          while(!q.isEmpty()){
               System.out.print(q.remove()+" ");
          }
          
     }
}
      
// Implementation of Circular Queue using array

import java.util.*;
public class QueueDS{
     static class Queue{
          static int arr[];
          static int size;
          static int rear;
          static int front;
          Queue(int n){
               arr = new int[n];
               size = n;
               rear = -1;
               front = -1;
          }
          // is Empty function O(1)
          public static boolean isEmpty(){
               return rear == -1 && front == -1;
          }
          // is Full function. O(1)
          public static boolean isFull(){
               return (rear+1)%size == front;
          }
          //enque.  O(1)
          public static void Add(int val){
               if(isFull()){
                    System.out.println("Queue is Full!");
                    return;
               }
               if(rear == -1){
                    front = 0;
               }
               rear = (rear+1)%size;
               arr[rear] = val;
          }
          // dequeue.  O(1)
          public static int remove(){
               if(isEmpty()){
                    System.out.println("Empty Queue");
                    return -1;
               }
               int result = arr[front];
               if(rear == front){
                    rear = front = -1;
               }else{
                    front = (front + 1)%size;
               }
               return result;
          } 
          // peek.   O(1)
          public static int peek(){
               if(isEmpty()){
                    System.out.println("Empty Queue!");
                    return -1;
               }
               return arr[front];
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Queue q = new Queue(4);
          q.Add(1);
          q.Add(2);
          q.Add(3);
          q.Add(4);
          while(!q.isEmpty()){
               System.out.print(q.peek()+" ");
               q.remove();
          }
     }
}

// Implementation of Queue using LinkedList

import java.util.*;
public class QueueDS{
     static class Node{
          int data;
          Node next;
          Node(int data){
               this.data = data;
               this.next = null;
          }
     }
     static class Queue{
          static Node head = null;
          static Node tail = null;

          // is Empty() O(1)
          public static boolean isEmpty(){
               return head == null && tail == null;
          }
          // Enque.  O(1)
          public static void Add(int val){
               Node newNode = new Node(val);
               if(head == null){
                    head = tail = newNode;
                    return;
               }
               tail.next = newNode;
               tail = newNode;
          }
          // Dequeue.   O(1)
          public static int Remove(){
               if(isEmpty()){
                    System.out.println("Empty Queue!");
                    return -1;
               }
               int front = head.data;
               if(head == tail){
                    head = tail = null;
               }else{
                    head = head.next;
               }
               return front;
          }
          // peek method.   O(1)
          public static int peek(){
               if(isEmpty()){
                    System.out.println("Empty Queue!");
                    return -1;
               }
               return head.data;
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Queue q = new Queue();
          q.Add(1);
          q.Add(2);
          q.Add(3);
          q.Add(4);
          while(!q.isEmpty()){
               System.out.print(q.peek()+" ");
               q.Remove();
          }
     }
}

//Implementation of Queue using Java Collection Framework

import java.util.*;
import java.util.LinkedList;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Queue<Integer> q = new LinkedList<>();
          q.add(1);
          q.add(2);
          q.add(3);
          while(!q.isEmpty()){
               System.out.println(q.peek());
               q.remove();
          }

          Queue<Integer> q1 = new LinkedList<>();
          q1.offer(1);
          q1.offer(33);
          q1.offer(767);
          while(!q1.isEmpty()){
               System.out.println(q1.poll());
          }
               
     }
}




//Implementation of Queue using two stacks
import java.util.*;
import java.util.Stack;
public class QueueDS{
     static class Queue{
          static Stack<Integer> s1 = new Stack<>();
          static Stack<Integer> s2 = new Stack<>();
          
          // is Empty 
          public static boolean isEmpty(){
               return s1.isEmpty();
          }
          
          // Add O(n)
          public static void add(int val){
               while(!s1.isEmpty()){
                    s2.push(s1.pop());
               }
               s1.push(val);
               while(!s2.isEmpty()){
                    s1.push(s2.pop());
               }
          }
          
          // remove O(1)
          public static int remove(){
               if(isEmpty()){
                    System.out.println("Queue is EMpty !");
                    return -1;
               }
               return s1.pop();
          }
          
          // peek O(1)
          public static int peek(){
               if(s1.isEmpty()){
                    System.out.println("Queue is EMpty !");
                    return -1;
               }
               return s1.peek();
          }
          
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Queue q = new Queue();
          q.add(1);
          q.add(2);
          q.add(3);
          q.add(4);
          while(!q.isEmpty()){
               System.out.println(q.remove());
          }
     }
}

// Implementation of Stack using two Queues
import java.util.*;
import java.util.LinkedList;
public class QueueDS{
     static class Stack{
          static Queue<Integer> q1 = new LinkedList<>();
          static Queue<Integer> q2 = new LinkedList<>();
          
          // isEMpty
          public static boolean isEmpty(){
               return q1.isEmpty() && q2.isEmpty();
          }
          
          // push O(1)
          public static void push(int val){
               if(!q1.isEmpty()){
                    q1.add(val);
               }else{
                    q2.add(val);
               }
          }
          
          // pop O(n)
          public static int pop(){
               if(isEmpty()){
                    System.out.println("Empty Stack!");
                    return -1;
               }
               int top = -1;
               if(!q1.isEmpty()){
                    while(!q1.isEmpty()){
                         top = q1.remove();
                         if(q1.isEmpty()){
                              break;
                         }
                         q2.add(top);
                    }
               }else{
                    while(!q2.isEmpty()){
                         top = q2.remove();
                         if(q2.isEmpty()){
                              break;
                         }
                         q1.add(top);
                    }
               }
               return top;
          }
          
          // peek O(n)
          public static int peek(){
               if(isEmpty()){
                    System.out.println("Empty Stack!");
                    return -1;
               }
               int top = -1;
               if(!q1.isEmpty()){
                    while(!q1.isEmpty()){
                         top = q1.remove();
                         q2.add(top);
                    }
               }else{
                    while(!q2.isEmpty()){
                         top = q2.remove();
                         q1.add(top);
                    }
               }
               return top;
          }
          
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Stack s = new Stack();
          s.push(1);
          s.push(2);
          s.push(3);
          s.push(4);
          while(!s.isEmpty()){
               System.out.println(s.pop());
          }
     }
}


//   QUESTIONS
// note: when it is written strream of characters then in most of the cases Queue will be used
// First non-repeating character in a stream (GFG). O(n)

import java.util.*;
import java.util.LinkedList;
public class Practice{
     public static void nonRepeating(String str){
          Queue<Character> q = new LinkedList<>();
          int freq[] = new int[26];

          StringBuilder sb = new StringBuilder("");
          for(int i=0; i<str.length(); i++){
               q.add(str.charAt(i));
               freq[str.charAt(i)-'a']++;
               while(!q.isEmpty()){
                    if(freq[q.peek()-'a']==1){
                         sb.append(q.peek()+" ");
                         break;
                    }else if(freq[q.peek()-'a']>1){
                         q.remove();
                    }
               }
               if(q.isEmpty()){
                    sb.append("-1 ");
               }
          }
          System.out.println(sb.toString());
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter str:");
          String str = sc.next();
          nonRepeating(str);
     }
}

// InterLeave two halves of a Queue  

import java.util.*;
import java.util.Arrays;
import java.util.LinkedList;
public class Practice{
     public static void InterLeaveQueue(Queue<Integer> qorg){
          Queue<Integer> q1 = new LinkedList<>();
          int size = qorg.size();
          while(qorg.size()!= size/2){
               q1.add(qorg.remove());
          }
          while(!q1.isEmpty()){
               qorg.add(q1.remove());
               qorg.add(qorg.remove());
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Queue<Integer> qorg = new LinkedList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
          InterLeaveQueue(qorg);
          System.out.print("InterLeave Queue : ");
          while(!qorg.isEmpty()){
               System.out.print(qorg.remove()+" ");
          }
     }
}


// QUeue Reversal 

import java.util.*;
import java.util.LinkedList;
import java.util.Stack;
public class Practice{
     public static void reverseQueue(Queue<Integer> q){
          Stack<Integer> s = new Stack<>();
          while(!q.isEmpty()){
               s.push(q.remove());
          }
          while(!s.isEmpty()){
               q.add(s.pop());
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Queue<Integer> qorg = new LinkedList<>();
          qorg.add(1);
          qorg.add(2);
          qorg.add(3);
          qorg.add(4);
          qorg.add(5);
          reverseQueue(qorg);
          while(!qorg.isEmpty()){
               System.out.println(qorg.remove());
          }
     }
}



// DEQUE DATA STRUCTURE.  double ended queue
import java.util.*;
import java.util.LinkedList;

public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          deque is interface in jcf which is implement by linkedlist
          Deque<Integer> deque = new LinkedList<>();
          deque.addFirst(1);
          deque.addLast(2);
          deque.addFirst(3);
          deque.addLast(4);
          System.out.println(deque);
          deque.removeFirst();
          deque.removeLast();
          System.out.println(deque);
          System.out.println(deque.getFirst());
          System.out.println(deque.getLast());

     }
}

// VECTOR ds
import java.util.*;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Vector<Integer> num = new Vector<>();
          num.add(1);
          num.addLast(2);
          System.out.println(num.get(0));
          System.out.println(num);
          num.remove(0);
          System.out.println(num);
     }
}

implement Stack using dequeimport java.util.*;
import java.util.LinkedList;
public class Practice{
     static class Stack{
          Deque<Integer> deque = new LinkedList<>();

          public void push(int val){
               deque.addLast(val);
          }
          public int pop(){
               return deque.removeLast();
          }
          public int peek(){
               return deque.getLast();
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Stack s = new Stack();
          s.push(1);
          s.push(2);
          s.push(3);
          System.out.println(s.peek());
     }
}

//IMplement Queue from Deque
import java.util.*;
import java.util.LinkedList;
public class Practice{
     static class Queue{
          Deque<Integer> deque = new LinkedList<>();

          public void add(int val){
               deque.addLast(val);
          }
          public int remove(){
               return deque.removeFirst();
          }
          public int peek(){
               return deque.getFirst();
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Queue s = new Queue();
          s.add(1);
          s.add(2);
          s.add(3);
          System.out.println(s.remove());
     }
}
HashMap<Integer, Integer> map = new HashMap<>();
int nums[] = {1,2,2,3,3,3,4,4,4,4,5,5,5,5,5};

for(int num : nums){
     map.put(num , map.getOrDefault(num,0)+ 1);
}
System.out.println(map);

HashMap<Character, Integer> FreqMap = new HashMap<>();
char alpha[] = {'a','b','b','c','c','c'};
for(char ch : alpha){
     FreqMap.put(ch, FreqMap.getOrDefault(ch,0)+1);
}
System.out.println(FreqMap);
*/