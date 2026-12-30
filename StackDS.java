/*
//                         STACK DATA STRUCTURE

// Implementation of Stack using Array

import java.util.*;
public class StackDS{
     int top;
     int size;
     int arr[];
     public StackDS(int size){
          this.size = size;
          top = -1;
          arr = new int[size];
     }

     // isEmpty method
     public boolean isEmpty(){
          if(top<0){
               return true;
          }
          return false;
     }

     // push method
     public  boolean push(int val){
          if(top >= size-1){
               System.out.println("Stack Overflow!");
               return false;
          }
          arr[++top] = val;
          return true;
     }

     // pop method
     public int pop(){
          if(top<0){
               System.out.println("Stack Underflow!");
               return -1;
          }
          return arr[top--];
     }
     
     // peek method
     public int peek(){
          if(isEmpty()){
               System.out.println("Stack Underflow!");
               return -1;
          }
          return arr[top];
     }

     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          StackDS  s = new StackDS(5);
          s.push(0);
          s.push(1);
          s.push(2);
          s.push(3);
          s.pop();
          while(!s.isEmpty()){
               System.out.println(s.peek());
               s.pop();
          }
     }
}


// Implementation of Stack using ArrayList

import java.util.*;
import java.util.ArrayList;

public class StackDS {
     public static class Stack{
          static ArrayList<Integer> list = new ArrayList<>();
          
          // isEmpty() method
          public static boolean isEmpty(){
               return list.size()==0;
          }
          
          // push method
          public static void push(int data){
               list.add(data);
          }
          
          //pop method
          public static int pop(){
               if(isEmpty()){
                    return -1;
               }
               int top = list.get(list.size()-1);
               list.remove(list.size()-1);
               return top;
          }
          
          //peek method
          public static int peek(){
               if(isEmpty()){
                    return -1;
               }
               return list.get(list.size()-1);
          }
     }
     
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Stack s = new Stack();
          s.push(1);
          s.push(2);
          s.push(3);
          
          while(!s.isEmpty()){
               System.out.println(s.peek());
               s.pop();
          }
     }
}


//Implementaion of Stack using LinkedList
import java.util.*;
public class StackDS{
     public static class Node{
          int data;
          Node next;
          public Node(int data){
               this.data = data;
               this.next = null;
          }
     }
     public static class Stack{
          
     //is Empty method 
     static Node head = null;
     public static boolean isEmpty(){
          return head == null;
     }
     // push method
     public static void push(int data){
          Node newNode  = new Node(data);
          
          if(head == null){
               return;
               head = newNode;
          }
          newNode.next = head;
          head = newNode;
     }
     
     //pop method
     public static int pop(){
          if(isEmpty()){
               return -1;
          }
          int top = head.data;
          head = head.next;
          return top;
     }
     
     // peek method
     public static int peek(){
          if(isEmpty()){
               return -1;
          }
          return head.data;
     }
}
public static void main(String args[]){
     Scanner sc = new Scanner(System.in);
     
     Stack s = new Stack();
     s.push(1);
     s.push(2);
     s.push(3);
     
     while(!s.isEmpty()){
          System.out.println(s.peek());
          s.pop();
     }
}
}

//Implementation of Stack using JCF (devta)
import java.util.*;
import java.util.Stack;

public class StackDS{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          
          Stack<Integer> s = new Stack<>();
          s.push(1);
          s.push(2);
          s.push(3);
          
          while(!s.isEmpty()){
               System.out.println(s.peek());
               s.pop();
          }
          
     }
}


// Push at bottom of the Stack (recursive Approach)

import java.util.*;
import java.util.Stack;
public class Practice{
     public static void pushAtBottom(Stack<Integer> s, int data){
          if(s.isEmpty()){
               s.push(data);
               return;
          }
          int top = s.pop();
          pushAtBottom(s, data);
          s.push(top);
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);

          Stack<Integer> s = new Stack<>();
          s.push(1);
          s.push(2);
          s.push(3);

          pushAtBottom(s, 4);
          while(!s.isEmpty()){
               System.out.println(s.pop());
          }
     }
}

//REVERSE A STACK

import java.util.*;
import java.util.Stack;
public class Practice{
     public static void pushAtBottom(Stack<Integer> s, int data){
          if(s.isEmpty()){
               s.push(data);
               return;
          }
          int top = s.pop();
          pushAtBottom(s, data);
          s.push(top);
     }
     public static void reverseStack(Stack<Integer> s){
          if(s.isEmpty()){
               return;
          }
          int top = s.pop();
          reverseStack(s);
          pushAtBottom(s, top);
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          Stack<Integer> s = new Stack<>();
          s.push(1);
          s.push(2);
          s.push(3);

          reverseStack(s);

          while(!s.isEmpty()){
               System.out.println(s.pop());
          }

     }
}

// MONOTONIC STACK
//Stock Span Problem

import java.util.*;
import java.util.Stack;
public class Practice{
     public static void StockSpan(int stocks[], int span[]){
          
          Stack<Integer> s = new Stack<>(); //stores indexes of prevHeight 
          span[0] = 1;
          s.push(0);
          for(int i=1; i<stocks.length; i++){
               int currPrice = stocks[i];
               while(!s.isEmpty() && currPrice > stocks[s.peek()]){
                    s.pop();
               }
               if(s.isEmpty()){
                    span[i] = i+1;
               }else{
                    int prevHeight = s.peek();
                    span[i] = i - prevHeight;
               }
               s.push(i);
          }
     }

     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int stocks[] = {100,80,60,70,60,85,100};
          int span[] = new int[stocks.length];
          StockSpan(stocks,span);

          for(int i=0; i<span.length; i++){
               System.out.print(span[i]+" ");
          }
     }
}


// next Greater Element. TC-O(n)

 if asked next Greater left ,then loop from(0,n)
 next smaller left loop(0,n), and next smaller right loop(n-1,0) (curr < s.peek)

import java.util.*;
import java.util.Stack;
public class Practice{
     public static void nextGreater(int nums[], int nextG[]){
          Stack<Integer> s = new Stack<>();
          for(int i = nums.length-1; i>=0; i--){
               int curr = nums[i];
               while(!s.isEmpty() && curr > s.peek()){
                    s.pop();
               }
               nextG[i] = (s.isEmpty())? -1 : s.peek();     
               s.push(nums[i]);
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int arr[] = {6,8,0,1,3};
          for(int i=0; i<arr.length; i++){
               System.out.print(arr[i]+" ");
          }
          System.out.println();
          int nextG[] = new int[arr.length];
          nextGreater(arr, nextG);
          for(int i=0; i<arr.length; i++){
               System.out.print(nextG[i]+" ");
          }
     }
}


// make a copy of stack
Create a new stack with the same elements (i.e., a copy):
Stack<Integer> s = (Stack<Integer>) stack.clone();


// Valid Parenthesis

import java.util.*;
import java.util.Stack;
public class Practice{
     public static boolean validParenthesis(String str){
          Stack<Character> s = new Stack<>();
          for(int i=0; i<str.length(); i++){
               if(!s.isEmpty() && str.charAt(i)==')' && s.peek()=='('){
                    s.pop();
               }else if(!s.isEmpty() && str.charAt(i)=='}' && s.peek()=='{'){
                    s.pop();
               }else if(!s.isEmpty() && str.charAt(i)==']' && s.peek()=='['){
                    s.pop();
               }else{
                    s.push(str.charAt(i));
               }
          }
          if(s.isEmpty()){
               return true;
          }
          return false;
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter String:");
          String str = sc.nextLine();
          System.out.println(validParenthesis(str));
     }
}

//Duplicate Parenthesis (Goggle,Microsoft) TC-O(n)

import java.util.*;
import java.util.Stack;
public class Practice{
     public static boolean duplicateParenthesis(String str){
          Stack<Character> s = new Stack<>();
          for(int i=0; i<str.length(); i++){
               if(str.charAt(i)==')'){
                    int count =0;
                    while(!s.isEmpty() && s.peek()!='('){
                         count++;
                         s.pop();
                    }
                    if(!s.isEmpty()){
                         s.pop(); //pop (
                    }
                    if(count==0){
                         return true;
                    }
               }else{
                    s.push(str.charAt(i));
               }
          }
          return false;
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter String:");
          String str = sc.nextLine();
          System.out.println(duplicateParenthesis(str));
     }
}



// Maximum rectangular area in Histogram TC-O(n) SC-O(n)

import java.util.*;
import java.util.Stack;
public class Practice{
     public static int maxRectangleArea(int height[]){ 
          // next Smaller right- O(n)
          int nextSR[] = new int[height.length];
          Stack<Integer> sr = new Stack<>();

          for(int i=height.length-1; i>=0; i--){
               int curr = height[i];
               while(!sr.isEmpty() && curr <= height[sr.peek()]){
                    sr.pop();
               }
               nextSR[i] = (sr.isEmpty())? height.length: sr.peek();
               sr.push(i);
          }
          // next smaller left - O(n)
          int nextSL[] = new int[height.length];
          Stack<Integer> sl = new Stack<>();

          for(int i=0; i<height.length; i++){
               int curr = height[i];
               while(!sl.isEmpty() && curr <= height[sl.peek()]){
                    sl.pop();
               }
               nextSL[i] = (sl.isEmpty())? -1: sl.peek();
               sl.push(i);
          }
          //Calcultion of maxArea
          int maxArea = Integer.MIN_VALUE;
          for(int i=0; i<height.length; i++){
               int h = height[i];
               int w = nextSR[i] - nextSL[i] -1;
               int area = h * w;
               maxArea = (int)Math.max(area,maxArea);
          }
          return maxArea;
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int height[] = {2,1,5,6,2,3};
          int maxArea = maxRectangleArea(height);
          System.out.println("Area is:"+maxArea);
     }
}

//Simplify PAth
import java.util.*;
import java.util.Stack
public class Practice {
    public static String simplifyString(String path) {
        String[] strs = path.split("/");
        Stack<String> s = new Stack<>();

        for (String part : strs) {
            if (part.equals("") || part.equals(".")) {
                continue;
            } else if (part.equals("..")) {
                if (!s.isEmpty()) {
                    s.pop();
                }
            } else {
                s.push(part);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (String str : s) {
            sb.append("/").append(str);
        }

        return sb.length() > 0 ? sb.toString() : "/";
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String ans = simplifyString(str);
        System.out.println(ans);
    }
}

*/
