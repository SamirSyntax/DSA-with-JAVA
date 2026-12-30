/*
//                         ARRAY LIST
import java.util.*;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          //Creating an ArrayList
          ArrayList<Integer> list = new ArrayList<>();
          
          //Adding Elements TC-O(1)
          list.add(1);list.add(2);//add values
          list.add(3);list.add(4);
          //TC-O(n)
          list.add(4,5); //index at which element is to be inserted
          
          System.out.println(list);
          
          //Get Operation TC-O(1)
          int indx = list.get(1);
          System.out.println(indx);
          for(int i=0; i<list.size(); i++){
               System.out.print(list.get(i)+" ");
          }
          System.out.println();
          
          //remove Element TC-O(n)
          list.remove(1); // removes value at that index
          System.out.println(list);
          ArrayList<String> list1 = new ArrayList<>();
          list1.add("Samir");
          list1.add("Singh");
          list1.add("Chauhan");
          list1.remove(1); // removes value at that index
          list1.remove("Singh"); // removes that value
          System.out.println(list1);
          
          //set element at index-> TC-O(n)
          list1.set(1,"Singh");
          System.out.println(list1);
          
          //Contains element TC-O(n)
          System.out.println(list.contains(3));
          // returns true , if contains ,else false
          
     }
}


// reverse and maximum functions
import java.util.*;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          ArrayList<Integer> list = new ArrayList<>();
          list.add(1);
          list.add(2);
          list.add(3);
          list.add(4);
          list.add(5);
          System.out.println(list);
          //reverse a list TC-O(n)
          for(int i= list.size()-1; i>=0; i--){
               System.out.print(list.get(i)+" ");
          }
          System.out.println();
          //find maximum in List TC-O(n)
          int max = Integer.MIN_VALUE;
          for(int i=0; i<list.size(); i++){
               if(list.get(i)>max){
                    max = list.get(i);
               }
          }
          System.out.println("Maximum is:"+max);
     }
}
     
// SWAPPING with 2 numbers
import java.util.*;
public class Practice{
     public static void Swapping(ArrayList<Integer> list, int ind1, int ind2){
          int temp = list.get(ind1);
          list.set(ind1, list.get(ind2));
          list.set(ind2, temp);
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          ArrayList<Integer> list = new ArrayList<>();
          list.add(1);
          list.add(2);
          list.add(3);
          list.add(4);
          list.add(5);
          System.out.println(list);
          System.out.print("Enter 1 ind:");
          int ind1 = sc.nextInt();
          System.out.print("Enter 2 ind:");
          int ind2 = sc.nextInt();
          //Swapping
          Swapping(list, ind1, ind2);
          System.out.println(list);
          
     }
}
//SORTING in Array List

import java.util.*;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);

          ArrayList<Integer> list = new ArrayList<>();
          list.add(1);
          list.add(2);
          list.add(5);
          list.add(0);
          list.add(-1);
          System.out.println(list);
          // sort in ascending
          Collections.sort(list); 
          System.out.println(list);
          // sort in descending
          Collections.sort(list,Collections.reverseOrder());
          // comparator - fnx that define logic for sorting
          System.out.println(list);
     }
}

//Multi dimensional ArrayList

import java.util.*;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          ArrayList <ArrayList<Integer>> mainList = new ArrayList<>();
          ArrayList<Integer> list1 = new ArrayList<>();
          ArrayList<Integer> list2 = new ArrayList<>();
          ArrayList<Integer> list3 = new ArrayList<>();

          for(int i=1; i<=5; i++){
               list1.add(i);
               list2.add(i*2);
               list3.add(i*3);
          }
          mainList.add(list1);
          mainList.add(list2);
          mainList.add(list3);

          System.out.println(mainList);
          //nested loops
          for(int i=0; i<mainList.size(); i++){
               ArrayList<Integer> currList = mainList.get(i);
               for(int j=0; j<currList.size(); j++){
                    System.out.print(currList.get(j)+" ");
               }
               System.out.println();
          }
          // Iterating Through a 2D ArrayList
          for(int i=0; i<mainList.size(); i++){
               for(int j=0; j<mainList.get(i).size(); j++){
                    System.out.print(mainList.get(i).get(j)+" ");
               }
               System.out.println();
          }

     }
}

//Container with most water (Brute Force Approach) TC-O(n^2)

import java.util.*;
public class Practice{
     public static int storedWater(ArrayList<Integer> height){
          int max = Integer.MIN_VALUE;
          for(int i=0; i<height.size(); i++){
               for(int j=i+1; j<height.size(); j++){
                    int h = (int)Math.min(height.get(i),height.get(j));
                    int w = j-i;
                    int area = h * w;
                    if(area>max){
                         max = area;
                    }
               }
          }
          return max;
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          ArrayList<Integer> list = new ArrayList<>();
          System.out.print("Enter Size:");
          int size = sc.nextInt();
          for(int i=0; i<size; i++){
               int val = sc.nextInt();
               list.add(val);
          }
          System.out.println("area of max water is:"+storedWater(list));
     }
}

// 2 POINTER APPROACH (TC-> O(N)) for container with most water
import java.util.*;
public class Practice{
     public static int storedWater(ArrayList<Integer> height){
          int maxWater = Integer.MIN_VALUE;
          int si = 0;
          int ei = height.size()-1;
          while(si<ei){
               int ht = Math.min(height.get(si), height.get(ei));
               int w = ei -si;
               int currWater = ht * w;
               maxWater = Math.max(currWater,maxWater);
               if(height.get(si)<height.get(ei)){
                    si++;
               }else{
                    ei--;
               }
          }
          return maxWater;
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          ArrayList<Integer> list = new ArrayList<>();
          System.out.print("Enter Size:");
          int size = sc.nextInt();
          for(int i=0; i<size; i++){
               int val = sc.nextInt();
               list.add(val);
          }
          System.out.println("area of max water is:"+storedWater(list));
     }
}

//Pair Sum -1 BRUTE FORCE approach (TC-> O(n^2))

import java.util.*;
public class Practice{
     public static void PairSum(ArrayList<Integer> list, int target){
          ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
          for(int i=0; i<list.size(); i++){
               for(int j =i+1; j<list.size(); j++){
                    if(list.get(i)+list.get(j) == target){
                         ArrayList <Integer> indList = new ArrayList<>();
                         indList.add(i);
                         indList.add(j);
                         mainList.add(indList);
                    }
               }
          }
          System.out.println(mainList);
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          ArrayList <Integer> list = new ArrayList<>();
          System.out.print("Enter Size:");
          int size= sc.nextInt();
          for(int i=0; i<size; i++){
               int val = sc.nextInt();
               list.add(val);
          }
          System.out.println(list);
          System.out.print("Enter target:");
          int target = sc.nextInt();
          PairSum(list, target);
     }
}

//Two Pointer Approach (PAIR SUM 1) TC -> O(N)

import java.util.*;
public class Practice{
     public static boolean PairSum(ArrayList<Integer> list, int target){
          int si = 0;
          int ei = list.size()-1;
          while(si<ei){
               if(list.get(si)+list.get(ei)==target){
                    return true;
               }else if(list.get(si)+list.get(ei)<target){
                    si++;
               }else{
                    ei--;
               }
          }
          return false;
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          ArrayList <Integer> list = new ArrayList<>();
          System.out.print("Enter Size:");
          int size= sc.nextInt();
          for(int i=0; i<size; i++){
               int val = sc.nextInt();
               list.add(val);
          }
          System.out.println(list);
          System.out.print("Enter target:");
          int target = sc.nextInt();
          System.out.println(PairSum(list, target));
     }
}


PAIR SUM -2 (sorted and rotated linked list) TC->O(n)
2 pointer Approach

import java.util.*;
public class Practice{
     public static boolean PairSum(ArrayList<Integer> list, int target){
          int breaking = Break(list); // breaking point
          int si = breaking+1;        // lp
          int ei = breaking;          // rp
          while(si!=ei){
               if(list.get(si)+list.get(ei)==target){
                    return true;
               }else if(list.get(si)+ list.get(ei) <target){
                    si = (si+1)% list.size(); // lp = (lp+1)%n
               }else{
                    ei = (list.size()+ei-1)%list.size(); // rp = (n+rp-1)%n
               }
          }
          return false;
     }
     public static int Break(ArrayList<Integer> list){
          for(int i=0; i<list.size()-1; i++){
               if(list.get(i)>list.get(i+1)){
                    return i;
               }
          }
          return -1;
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          ArrayList <Integer> list = new ArrayList<>();
          System.out.print("Enter Size:");
          int size= sc.nextInt();
          for(int i=0; i<size; i++){
               int val = sc.nextInt();
               list.add(val);
          }
          System.out.println(list);
          System.out.print("Enter target:");
          int target = sc.nextInt();
          System.out.println(PairSum(list, target));
     }
}

// Monotonic ArrayList
import java.util.*;
public class Practice{
     public static boolean Increasing(ArrayList<Integer> list){
          for(int i=0; i<list.size()-1; i++){
               if(list.get(i)>list.get(i+1)){
                    return false;
               }
          }
          return true;
     }
     public static boolean Decreasing(ArrayList<Integer> list){
          for(int i=0; i<list.size()-1; i++){
               if(list.get(i)<list.get(i+1)){
                    return false;
               }
          }
          return true;
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          ArrayList<Integer> list = new ArrayList<>();
          int size = sc.nextInt();
          for(int i=0; i<size; i++){
               int val = sc.nextInt();
               list.add(val);
          }
          if(Increasing(list)||Decreasing(list)){
               System.out.println(true);
          }else{
               System.out.println(false);
          }
     }
}
*/