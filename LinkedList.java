import java.util.*;
public class LinkedList {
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
     // methods👇🏻

     // addFirst method.  TC - O(1)
     public void addFirst(int data){
          Node newNode = new Node(data);
          size++;
          if(head==null){
               head = tail = newNode;
               return;
          }
          newNode.next = head;
          head = newNode;
     }

     //addLast method.      TC - O(1)
     public void addLast(int data){
          Node newNode = new Node(data);
          size++;
          if(head==null){
               head = tail = newNode;
               return;
          }
          tail.next = newNode;
          tail = newNode;
     }

     // add in the mid.      TC - O(n)
     public void addMid(int index, int data){
          Node newNode = new Node(data);
          size++;
          if(head==null){
               head = tail = newNode;
               return;
          }
          if(index==0){
               addFirst(data);
               return;
          }
          if(index < 0){
               System.out.println("Invalid Position->");
               return;
          }
          Node temp = head;
          for(int i=0; i<index-1; i++){
               temp = temp.next;
          }
          newNode.next = temp.next;
          temp.next = newNode;
     }

     // Remove First.        TC - O(1)
     //garbage collector automatically deletes the removed node
     public void removeFirst(){
          if(size == 0){
               System.out.println("Linked list is already empty..");
               return;
          }else if(size==1){
               head = tail = null;
               size =0;
               return;
          }
          head = head.next;
          size--;
     }

     //Remove Last.            TC - O(n)
     //garbage collector automatically deletes the removed node
     public void removeLast(){
          if(size ==0){
               System.out.println("Linked list is Empty..");
               return;
          }
          if(size ==1){
               head = tail = null;
               size = 0;
               return;
          }
          Node temp = head;
          while(temp.next!=tail){
               temp= temp.next;
          }
          temp.next = null;
          tail = temp;
          size--;
     }

     // Iterative Search.    TC - O(n)
     public int IterativeSearch(int key){
          Node temp = head;
          int indx = 0;
          while(temp != null){
               if(temp.data == key){ //key found
                    return indx;
               }
               temp = temp.next;
               indx++;
          }
          return -1;// key not found
     }

     // Recursive Search
     public int RecursiveSearch(int key){
          return helper(head,key);
     }
     //helper fn for Search
     public int helper(Node head, int key){
          if(head == null){
               return -1;
          }
          if(head.data == key){
               return 0;
          }
          int indx = helper(head.next, key);
          if(indx == -1){
               return -1;
          }
          return indx+1;
     }

     //Reverse a Linked List (Iterative Approach)
     public void IterReverse(){
          if(head == null){
               System.out.println("Linked list is Empty->");
               return;
          }
          while(head != tail){
               System.out.print(tail.data+"->");
               removeLast();
          }
          System.out.print(tail.data);
     }

     // Reverse a Linked List TC-O(n) 
     // by changing the direction of the next pointers
     public void Reverse(){
          Node prev = null;
          Node curr = head;
          Node next;
          while(curr != null){
               next = curr.next;
               curr.next = prev;
               prev = curr;
               curr = next;
          }
          head = prev;
     }
     //Given the head of a singly linked list, reverse the list, and return the reversed list.
     public Node ReverseList(Node head){
          Node newHead = null;
          while(head !=null){
               Node newNode = new Node(head.data);
               newNode.next = newHead;
               newHead = newNode;
               head = head.next;
          }
          return newHead;
     }

     //print a linked list
     public void printLL(){
          if(head == null){
               System.out.println("Linked List is Empty..");
               return;
          }
          Node temp = head;
          while(temp!=null){
               System.out.print(temp.data+"->");
               temp = temp.next;
          }
          System.out.println("null");
     }

     // find and Remove the Nth node from end. TC - O(n)
     public void removeNode(int n){
          int index = size-n;
          if(index==0){
               removeFirst();
               return;
          }
          if(index<0){
               System.out.println("Invalid Position..");
               return;
          }
          Node temp = head;
          for(int i=0; i<index-1; i++){
               temp = temp.next;
          }
          temp.next = temp.next.next;
          return;
     }

     // Check if LL is a Palindrome 
     // step -1 -> find mid node (Slow Fast Concept)
     public Node findMid(Node head){ // midNode is Second Half first node
          Node slow = head;
          Node fast = head;
          while(fast != null && fast.next != null){
               slow = slow.next;
               fast = fast.next.next;
          }
          return slow;
     }
     public boolean checkPalindrome(){
          if(head==null || head.next ==null){
               return true;
          }
          Node midNode = findMid(head);

          // Step-2 Reverse the 2nd half
          Node prev = null;
          Node curr = midNode;
          Node next;
          while(curr!=null){
               next = curr.next;
               curr.next = prev;
               prev = curr;
               curr = next;
          }
          Node right = prev; // right half head
          Node left = head;

          // Check left half & right half
          while(right != null){
               if(left.data != right.data){   
                    return false;
               }
               left = left.next;
               right = right.next;
          }
          return true;
     }
     // Detect Cycle in a Linked List
     public boolean isCylcle(){
          Node slow = head;
          Node fast = head;
          while(fast != null && fast.next != null){
               slow = slow.next;
               fast = fast.next.next;
               if(slow == fast){
                    return true; // cycle detected
               }
          }
          return false; // no Cycle
     }
     // Find start of the cycle
     public Node detectCycle(Node head){
          Node slow = head;
          Node fast = head;
          while(fast != null && fast.next != null){
               slow = slow.next;
               fast = fast.next.next;
               if(slow == fast){
                    slow = head;
                    while(slow != fast){
                         slow = slow.next;
                         fast = fast.next;
                    }
                    return slow;
               }
          }
          return null;
     }
     // Remove a loop or Cycle in LL
     public void removeCycle(Node head){
          Node slow = head;
          Node fast = head;
          while(fast != null && fast.next != null){
               slow = slow.next;
               fast = fast.next.next;
               if(slow == fast){ //detect cycle
                    slow = head;
                    Node prev = null;
                    while(slow != fast){
                         slow = slow.next;
                         prev = fast;
                         fast = fast.next;
                    }
                    prev.next = null; // lastNode.next = null
               }
          }
     }
     //function to remove loop or cycle
public static void removeLoop(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            // Loop detected
            if (fast == slow) {
                slow = head;

                // Case when the loop starts at the head
                if (slow == fast) {
                    while (fast.next != slow) {
                        fast = fast.next;
                    }
                    fast.next = null;
                } else {
                    Node prev = null;
                    while (slow != fast) {
                        prev = fast;
                        slow = slow.next;
                        fast = fast.next;
                    }
                    // `fast` is now at the start of the loop
                    prev.next = null;
                }
                return; // Once loop is removed, exit
            }
        }
    }
    
     // Merge Sort on LinkedList.  TC - O(nLog(n))
     // here midNode is firstHalf last Node
     public Node findMidNode(Node head){
          Node slow = head;
          Node fast = head.next;
          while(fast != null && fast.next != null){
               slow = slow.next;
               fast = fast.next.next;
          }
          return slow;
     }
     public Node mergeSort(Node head){
          // if LL is empty || ll has 1 Node
          if(head == null || head.next == null){ 
               return head; // already sorted
          }
          Node mid = findMidNode(head);
          Node right = mid.next; // right half 1st Node
          mid.next = null; // divide LL into 2 halfs
          Node newLeft = mergeSort(head);
          Node newRight = mergeSort(right);
          return merge(newLeft, newRight);
     }
     public Node merge(Node head1, Node head2){
          Node mergeLL = new Node(-1); // helper Node
          Node temp = mergeLL;

          while(head1 != null && head2 != null){
               if(head1.data <= head2.data){
                    temp.next = head1;
                    head1 = head1.next;
               }else{
                    temp.next = head2;
                    head2 = head2.next;
               }
               temp = temp.next;
          }
          while(head1 != null){
               temp.next = head1;
               head1 = head1.next;
               temp = temp.next;
          }
          while(head2 != null){
               temp.next = head2;
               head2 = head2.next;
               temp = temp.next;
          }
          return mergeLL.next; // skipped hepler Node by mergeLL.next
     }

     // ZIG-ZAG Linked List
     // approach - find mid, reverse second half, the merge alternatively
     public void ZigZag(){
          //find midNode
          Node slow = head;
          Node fast = head.next;
          while(fast != null && fast.next != null){
               slow = slow.next;
               fast = fast.next.next;
          }
          Node midNode = slow;
          //reverse 2nd half
          Node prev = null;
          Node curr = midNode.next;
          midNode.next = null;
          Node next;
          while(curr != null){
               next = curr.next;
               curr.next = prev;
               prev = curr;
               curr = next;
          }
          // merging list alternatively
          Node left = head;
          Node right = prev;
          Node nextL; Node nextR;
          while(left != null && right != null){
               nextL = left.next;
               left.next = right;
               nextR = right.next;
               right.next = nextL;

               left = nextL;
               right = nextR;
          }
     }

     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          LinkedList ll = new LinkedList();
          ll.addLast(1);
          ll.addLast(2);
          ll.addLast(3);
          ll.addLast(4);
          ll.addLast(5);
          ll.printLL();
          ll.ZigZag();;
          ll.printLL();

     }
}


/*
//Inbuilt Java Collection Framework
LinkedList all methods

import java.util.*;
import java.util.LinkedList;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);

          // Create
          LinkedList<Integer> ll = new LinkedList<>();
          
          //add
          ll.add(0);
          ll.add(1,1);
          ll.addLast(2);
          ll.addFirst(-1);
          System.out.println(ll);

          Collections.reverse(ll); //reverse LL
          System.out.println(ll);
          Collections.sort(ll); // sorts LL in asc
          Collections.sort(ll,Collections.reverseOrder()); // sorts LL in des
          System.out.println(ll);

          if(ll.contains(2)){
               System.out.println(true);
          }else{
               System.out.println(false);
          }
          // get fns returns element at that specified position
          System.out.println(ll.get(3));
          System.out.println(ll.getFirst());
          System.out.println(ll.getLast());

          //this method returns the index of first occu. of the specified ele. 
          System.out.println(ll.indexOf(0));
          //this method returns the index of last occu. of that specified ele.
          System.out.println(ll.lastIndexOf(2));
          //remove
          ll.remove(); //removes head of the list
          ll.remove(0); // or ll.remove(obj)
          ll.removeLast();
          ll.removeFirst();
          ll.removeFirstOccurrence(1);
          ll.removeLastOccurrence(1);
          ll.set(0, 23);
          System.out.println(ll);
          for(int val: ll){
               System.out.print(val+" ");
          }
          Syso
          System.out.println(ll.size());
          ll.clear(); // removes all elements
          System.out.println(ll);

          ll.toArray();//This method returns an array containing all of the elements in this list in proper sequence
          ll.toString();//This method returns a string containing all of the elements in this list in proper sequence (from first to the last element)
     }
}
 */