// PRINT NUMBERS IN DECREASING ORDER

// import java.util.*;
//public class Practice{
//      public static void print(int num){
//           if(num == 1){
//                System.out.println(num);
//                return;
//           }else{
//                System.out.print(num+" ");
//                print(num-1);
//           }
//      }
//           public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           System.out.print("Enter Num:");
//           int num = sc.nextInt();
//           print(num);
         
//      }
// }


//PRINT N0. IN INCREASING ORDER

// import java.util.*;
// public class Practice{
//      public static void printInc(int num){
//           if(num == 1){
//                System.out.print(num+" ");
//                return;
//           }else{
//                printInc(num-1);
//                System.out.print(num+" ");
//           }
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner(System.in);
//           System.out.print("Enter num:");
//           int num = sc.nextInt();
//           printInc(num);
//      }
// }


// find factorial of n, T.C = O(n), S.C= O(n)
// import java.util.*;
// public class Practice{
//      public static int factorial(int num){
//           if(num == 0){
//                return 1;
//           }else{
//                int fact = num*factorial(num-1);
//                return fact;
//           }
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           System.out.print("Enter num:");
//           int num = sc.nextInt();
//           System.out.println("Fact of "+num+" is:"+factorial(num));
//      }
// }


// find the sum of first natural no.
// import java.util.*;
// public class Practice{
//      public static int Sum(int num){
//           if(num == 1){
//                return 1;
//           }else{
//                int sum = Sum(num-1) + num;
//                return sum;
//           }
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           System.out.print("Enter num:");
//           int num = sc.nextInt();
//           System.out.println("Sum  of first "+num+" natural no. is:"+Sum(num));
//      }
// }


// Fibonacci of Nth term SC= O(n), TC= O(2^n) very slow code

// import java.util.*;
// public class Practice{
//      public static int Fibonacci(int num){
//           if(num == 0|| num ==1){
//                return num;
//           }else{
//                int fibb = Fibonacci(num-1)+Fibonacci(num-2);
//                return fibb;
//           }
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           System.out.print("Enter num:");
//           int num = sc.nextInt();
//           System.out.println(num+" Fibonacci no. is: "+Fibonacci(num));
//      }
// }



// Check if the array is sorted or not TC = O(n),SC= O(n)

// import java.util.*;
// public class Practice{
//      public static boolean Sorted(int arr[], int i){
//           if(i == arr.length-1){
//                return true;
//           }
//           if(arr[i] > arr[i+1]){
//                return false;
//           }
//           return Sorted(arr, i+1);
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner(System.in);
//           int arr[] = {1,2,3,4,5};
//           boolean result = Sorted(arr, 0);
//           System.out.println(result);
//      }
// }



// Find first Occurence of the element in an array
// import java.util.*;
// public class Practice{
//      public static int Occurence(int arr[], int i, int key){
          
//           if(i == arr.length-1 && arr[i] != key){
//                return -1;
//           }
//           if(arr[i] == key){
//                return i;
//           }
//           return Occurence(arr, i+1, key);
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           System.out.print("Enter Size:");
//           int size = sc.nextInt();


//           int arr[] = new int[size];
//           for(int i=0; i<arr.length; i++){
//                System.out.print("arr["+i+"]:");
//                arr[i] = sc.nextInt();
//           }
//           System.out.print("Enter key:");
//           int key = sc.nextInt();
//           int result = Occurence(arr,0,key);
//           System.out.println(result);
//      }
// }



// Find the last Occurence of the element in an array 

// import java.util.*;
// public class Practice{
//      public static int Occurence(int arr[], int i, int key){
          
//           if(i == 0 && arr[i] != key){
//                return -1;
//           }
//           if(arr[i] == key){
//                return i;
//           }
//           return Occurence(arr, i-1, key);
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           System.out.print("Enter Size:");
//           int size = sc.nextInt();


//           int arr[] = new int[size];
//           for(int i=0; i<arr.length; i++){
//                System.out.print("arr["+i+"]:");
//                arr[i] = sc.nextInt();
//           }
//           System.out.print("Enter key:");
//           int key = sc.nextInt();
//           int result = Occurence(arr,arr.length-1,key);
//           System.out.println(result);
//      }
// }


// Find x to the power n TC=O(n)
// import java.util.*;
// public class Practice{
//      public static int Power(int x, int n){
//           if(n==1){
//                return x;
//           }
//           return x * (Power(x,n-1));
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           System.out.print("Enter x:");
//           int x = sc.nextInt();
//           System.out.print("Enter n:");
//           int n = sc.nextInt();
//           System.out.println(Power(x, n));
//      }
// }



// Optimized code for x to power n TC= O(logn)

// import java.util.*;
// public class Practice{
//      public static int Power(int x, int n){
//           if(n == 1){
//                return  x;
//           }
//           if(n % 2 == 0){
//                return Power(x, n/2)* Power(x,n/2);
//           }else{
//                return x * Power(x, n/2)* Power(x,n/2);
//           }
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);

//           System.out.print("Enter x:");
//           int x = sc.nextInt();
//           System.out.print("Enter n:");
//           int n = sc.nextInt();
//           System.out.println(x+" to the power "+n+"is:"+Power(x, n));
//      }
// }


// TILING PROBLEM asked in (AMAZON)
// import java.util.*;
// public class Practice{
//      public static int Tiling(int n){ // 2 x n (floor size)
//           //Base Case
//           if(n==0 || n==1){
//                return 1;
//           }
//           //Vertical choice
//           int fnm1 = Tiling(n-1);
//           //Horizontal choice
//           int fnm2 = Tiling(n-2);
//           //Total ways H+V
//           int fn = fnm1 + fnm2;
//           return fn;
//      }
//      public static void main (String args[]){
//           Scanner sc = new Scanner(System.in);
//           System.out.print("Enter length of the floor:");
//           int n = sc.nextInt();
//           int result = Tiling(n);
//           System.out.println("Total no.ways: "+result);
//      }
// }




// remove Duplicates from a String (GOOGLE,MICROSOFT)

// import java.util.*;
// public class Practice{
//      public static void removeDuplicate(String s, int ind, StringBuilder sb, boolean map[] ){
//           String st = s.toLowerCase();
//           String str = st.replaceAll("[^a-zA-Z0-9]","");
//           if(ind == str.length()){
//                System.out.println("Unique String is:"+sb);
//                return;
//           }
//           char currChar = str.charAt(ind);
//           if(map[currChar-'a']==true){ //Duplicate
//                removeDuplicate(str, ind+1, sb, map);
//           }else{
//                map[currChar-'a']= true; // unique char
//                removeDuplicate(str, ind+1, sb.append(currChar), map);
//           }
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);

//           System.out.print("Enter string:");
//           String str = sc.nextLine();
//           int index = 0;
//           StringBuilder sb = new StringBuilder("");
//           boolean map[] = new boolean[26];
//           removeDuplicate(str, index, sb, map);
//      }
// }




// Friends Pairing Problem - (GOLDMANN SACS)

// import java.util.*;
// public class Practice{
//      public static int PairingFriends(int n){
//           //Base case
//           if(n==1 || n==2){
//                return n;
//           }
//           int SingleWay= 1* PairingFriends(n-1);
//           int TPairs = n-1;// Total pairs which can be made if n friends (pair choices)
//           int PairWay = TPairs * PairingFriends(n-2); // if any one pair is selcted ,then remaining n-2 friends
//           int TotalWays = SingleWay + PairWay;
//           return TotalWays;
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           System.out.print("Eter no. of friends:");
//           int n = sc.nextInt();
//           int result = PairingFriends(n);
//           System.out.println("Total ways:"+result);
//      }
// }



// Bimary String Problem - (PAYTM)

// import java.util.*;
// public class Practice{
//      public static void BinaryString(int n, int lastPlace, String str){
//           if(n==0){
//                System.out.println(str);
//                return;
//           }
//           // if(lastPlace==0){
//           //      BinaryString(n-1,0,str+"0");
//           //      BinaryString(n-1, 1, str+"1");
//           // }else{
//           //      BinaryString(n-1, 0, str+"0");
//           // }
//           BinaryString(n-1, 0, str+"0");
//           if(lastPlace==0){
//                BinaryString(n-1, 1, str+"1");
//           }
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner(System.in);
//           int n, lp;
//           System.out.print("Enter Length:");
//           n = sc.nextInt();
//           System.out.print("Enter lastPlace:");
//           lp = sc.nextInt();
//           BinaryString(n, lp, "");

//      }
// }