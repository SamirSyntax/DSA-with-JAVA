//                              ARRAYS

// MERGE TWO ARRAY IN 1 ARRAY
// import java.util.*;
// public  class Practice{
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           int arr1[] = {0,1,2,3,4};
//           int arr2[] ={5,6,7,8,9};
//           int merged[] = new int[arr1.length+arr2.length];

//           System.arraycopy(arr1, 0 ,merged, 0, arr1.length);
//           System.arraycopy(arr2, 0 ,merged, arr1.length, arr2.length);
//           for(int i=0; i<merged.length; i++){
//                System.out.print(merged[i]+" ");
//           }
     
//      }
// }


// import java.util.*;

// public class Arrays {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter size:");
//         int size = sc.nextInt();
        
//         //length in array
//         int marks[] = new int[size];
//         System.out.println("length is:"+marks.length);

//         int number[] = {1,2,3};
//         float moreNum[] = {4.23f,5.45f,6.89f};
//         String fruits[] = {"Apple", "Mango", "Banana"};

//     }
// }



// //Input output and update 
// import java.util.*;
// public class Practice{
//     public static void main(String args[]){
//         int marks[] = new int[10];
//         Scanner sc = new Scanner(System.in);

//         //Array length
//         System.out.println("Array length:"+marks.length);

//         //Input marks
//         System.out.print("Enter phy marks:");
//         marks[0] = sc.nextInt();

//         System.out.print("Enter Math marks:");
//         marks[1] = sc.nextInt();

//         System.out.print("Enter Chem marks:");
//         marks[2] = sc.nextInt();

//         //output Marks
//         System.out.println("Phy marks:"+marks[0]);
//         System.out.println("Math marks:"+marks[1]);
//         System.out.println("Chem marks:"+marks[2]);

//         //Updated marks
//         System.out.print("Update Chem marks:");
//         marks[2] = sc.nextInt();
//         System.out.println("Chem marks:"+marks[2]);

//         int percentage = (marks[0]+marks[1]+marks[2])/3;
//         System.out.println("Percantage is:"+percentage+"%");

//     }
// }




//Eg. Using array as function argument, array are always passed by reference
// import java.util.*;

// public class Practice{
//     public static void updateMarks(int marks[]){
//         //increase all marks by 1
//         for(int i=0; i<marks.length; i++){
//             marks[i] = marks[i] +1;
//         }
//     }
//     public static void main (String args[]){
//         int marks[] = {91,88,96};
//         updateMarks(marks);
//         // Updated marks
//         for(int i=0; i<marks.length; i++){
//             System.out.println("Marks["+i+"] is:"+marks[i]);
//         }
//     }
// }




// //find the index of the element of the given array
// import java.util.*;

// public class Practice{
//     public static int linearSearch(int arr[], int key){
//         // to find index of the key
//         for(int i=0; i<arr.length; i++){
//             if(arr[i]==key){
//                 return i;
//             }
//         }
//         return -1;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size of an array:");
//         int size = sc.nextInt();

//         System.out.println("Enter Elements of array->");

//         int arr[] = new int[size];//array created
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index :");
//             arr[i] = sc.nextInt();
//         }

//         System.out.print("Enter key nededs to be searched:");
//         int key = sc.nextInt();

//         int index = linearSearch(arr, key);

//         if(index == -1){
//             System.out.println("Key does't exist!");
//         }else{
//             System.out.println("index of key is:"+index);
//         }
//     }
// }




//Check Maximum and Minimum element in an array
// import java.util.*;

// public class Practice{
//     //Function for Max value
//     public static int checkMax(int arr[]){
//         int Max = Integer.MIN_VALUE; //-infinity
//         for(int i=0; i<arr.length; i++){
//             if(arr[i] > Max){
//                 Max = arr[i];
//             }
//         }
//         return Max;
//     }
//     //Function for Min value
//     public static int checkMin(int arr[]){
//         int Min = Integer.MAX_VALUE; //+infinity
//         for(int i=0; i<arr.length; i++){
//             if(arr[i]< Min){
//                 Min = arr[i];
//             }
//         }
//         return Min;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("Enter Size of an array:");
//         int size = sc.nextInt();
        
//         System.out.println("Enter Elements of array->");
//         System.out.println("------------------------------------");
        
//         int arr[] = new int[size]; //array created
//         //input array
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index :");
//             arr[i] = sc.nextInt();
//         }
//         //output array
//         System.out.print("Elements are:");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+",");
//         }
//         System.out.println();

//         int Max = checkMax(arr);//Function call
//         System.out.println("Maximum element in an array is:"+Max);

//         int Min = checkMin(arr);
//         System.out.println("Minimum element in an array is:"+Min);

//     }
// }




//find index of the key using binary search(applied on sorted array only)
// import java.util.*;

// public class Arrays{
//     public static int binarySearch(int arr[], int key){
//         int start =0; 
//         int end = (arr.length)-1;

//         while(start <= end){
//             int mid = (start + end)/2;
//             //comparison
//             if(arr[mid] == key){
//                 return mid;

//             }if(arr[mid]> key){
//                 end = mid-1; //left half
//             }else{
//                 start = mid +1; //right half
//             }
//         }
//         return -1;//if key does not exist
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         System.out.println("Enter elements of array->");
//         int arr[] = new int[size];
//         //input array
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index :");
//             arr[i] = sc.nextInt();
//         }
//         System.out.print("Enter key:");
//         int key = sc.nextInt();

//         int index = binarySearch(arr, key);

//         if(index == -1){
//             System.out.println("Key does not exist");
//         }else{
//             System.out.print("index of te key is:"+index);
//         }

//     }
// }


//to reverse an Array
// import java.util.*;

// public class Practice{
//     public static void arrReverse(int arr[]){
//         for(int i=0 ; i<(arr.length)/2; i++){
//             int temp = arr[i];
//             arr[i] = arr[(arr.length)-1-i];
//             arr[(arr.length)-1-i] = temp;
//         }
//         System.out.print("Reversed array:");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         System.out.println("Enter elements of array->");
//         int arr[] = new int[size];
//         //input array
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index :");
//             arr[i] = sc.nextInt();
//         }
        
//         System.out.print("Array before reversing:");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//         //Function call
//         arrReverse(arr);

//     }
// }



//To reverse an array most optimised way (TC =O(n), SC =O(1))
// import java.util.*;

// public class Practice{
//     //Function define
//     public static void arrReverse(int arr[]){
//         int start = 0;
//         int end = (arr.length)-1;

//         while(start < end){
//             int temp = arr[start];
//             arr[start] = arr[end];
//             arr[end] = temp;
//             //update
//             start++;
//             end--;
//         }
//         System.out.print("Reversed Array :");
//         for(int i= 0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//     }
//         public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         System.out.println("Enter elements of array->");
//         int arr[] = new int[size];
//         //input array
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index :");
//             arr[i] = sc.nextInt();
//         }
//         System.out.print("Array before reversing:");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//         //Function call
//         arrReverse(arr);
//     }
// }




// //Pairs in Array
// import java.util.*;

// public class Practice{
//     //Function define
//     public static void pairArr(int arr[]){
//         System.out.println("Print pairs of Array!");
//         int Tp = 0;
//         for(int i=0; i<arr.length; i++){
//             for(int j=i+1; j<arr.length; j++){
//                 System.out.print("("+arr[i]+","+arr[j]+")");
//                 Tp++;
//             }
//             System.out.println();
//         }
//         System.out.println("Total pairs:"+Tp);
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         System.out.println("Enter elements of array->");
//         int arr[] = new int[size];
//         //input array
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index :");
//             arr[i] = sc.nextInt();
//         }
//         pairArr(arr); //Function call    
//     }
// }




//print all possible SubArrays and the sum of every sub array
// import java.util.*;

// public class Practice{
//     //Function define
//     public static void SubArr(int arr[]){
//         System.out.println("Sub Arrays with their sum->");
//         int Tsub_arr = 0;
//         for(int i=0; i<arr.length; i++){
//             //System.out.print("["+arr[i]+"]"); (if j=i+1)
//             for(int j=i; j<arr.length; j++){
//                 System.out.print("[");
//                 int sum  = 0;
//                 for(int k=i; k<=j; k++){
//                     System.out.print(arr[k]+" ");
//                     sum = sum + arr[k];
//                 }
//                 Tsub_arr++;
//                 System.out.print("] ");
//                 System.out.println("Sum is:"+sum);
//             }
//             System.out.println();
//         }
//         System.out.println("Total sub Arrays are:"+Tsub_arr);
//     }

//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         System.out.println("Enter elements of array->");
//         int arr[] = new int[size];
//         //input array
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index :");
//             arr[i] = sc.nextInt();
//         }
//         //print array
//         System.out.print("Array is:{");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("}");
//         System.out.println();

//         SubArr(arr); //Function call
//     }
// }



//Maximum Sub Array Sum-1(Brute Force) (TC= O(n^3))Basic solution,poor TC
// import java.util.*;

// public class Practice{
//     //Function define
//     public static void MaxSubArrSum(int arr[]){
//         System.out.println("Sub Arrays sum->");
//         int MaxSum = Integer.MIN_VALUE;
//         for(int i=0; i<arr.length; i++){
//             for(int j=i; j<arr.length; j++){
//                 int sum  = 0;
//                 for(int k=i; k<=j; k++){
//                     sum = sum + arr[k];
//                 }
//                 System.out.println("Sum is:"+sum);
//                 // checking max sum
//                 int currentSum = sum;
//                 if(currentSum > MaxSum){
//                     MaxSum = currentSum;
//                 }
//             }
//             System.out.println();
//         }
//         System.out.println("Maximum Sum (brute force)is:"+MaxSum);
//     }

//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         System.out.println("Enter elements of array->");
//         int arr[] = new int[size];
//         //input array
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index :");
//             arr[i] = sc.nextInt();
//         }
//         //print array
//         System.out.print("Array is:{");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("}");
//         System.out.println();

//         MaxSubArrSum(arr); //Function call      
//     }
// }




//Maximum Subarray sum -II (prefix Sum)(TC= O(n^2))more optimised than brute force,better complexity
// import java.util.*;

// public class Practice{
//     public static void MaxSubArrSum(int arr[]){
//         int MaxSum = Integer.MIN_VALUE;
//         //new prefix array declaration that's do prefix sum
//         int prefix[] = new int[arr.length];
//         for(int i=0; i<prefix.length; i++){
//             if(i==0){
//                 prefix[i] = arr[i];
//             }else{
//                 prefix[i] = prefix[i-1] + arr[i];
//             }
//         }
//         System.out.println("\tPrefix Sum method!");
//         System.out.print("Prefix array is:{");
//         for(int i=0; i<prefix.length; i++){
//             System.out.print(prefix[i]+" ");
//         }
//         System.out.println("}");
//         //loop for calculating sum
//         for(int i=0; i<prefix.length; i++){
//             for(int j=i; j<prefix.length; j++){
//                 int start = i;
//                 int end = j;
//                 int sum;
//                 if(start==0){
//                     sum = prefix[end];
//                 }else{
//                     sum = prefix[end] - prefix[start-1];
//                 }
//                 // sum = start ==0? prefix[end] : prefix[end] - prefix[start-1]; //ternary operator
//                 System.out.println("Sum is:"+sum);
//                 //check for maximum Sum
//                 if(sum > MaxSum){
//                     MaxSum = sum;
//                 }
//             }
//         }
//         System.out.println("Maximum Subarray sum is:"+MaxSum);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         int arr[] = new int[size]; //Array declared

//         System.out.println("\tEnter elements of array->");
//         System.out.println("-------------------------------------");

//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         System.out.println();
//         System.out.print("Array is:{");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("}");
//         MaxSubArrSum(arr);//Function call
//     }
// }




// finding maximum Subarray sum using(Kadane's Algorithm)(TC= O(n))
// import java.util.*;

// public class Practice{
//     public static void MaxSubArrSum(int arr[]){
//         int MaxSum = Integer.MIN_VALUE;
//         int sum =0;
//         for (int i=0; i<arr.length; i++){
//             sum = sum + arr[i];
            
//             if(sum < 0){
//                 sum = 0;
//             }
//             if(sum > MaxSum){
//                 MaxSum = sum;
//             }
//             // MaxSum = Math.max(sum,MaxSum);
//         }
//         System.out.println("Maximum Sum is:"+MaxSum);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         int arr[] = new int[size]; //Array declared

//         System.out.println("\tEnter elements of array->");
//         System.out.println("-------------------------------------");

//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         System.out.println();

//         System.out.print("Array is:{");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("}");

//         MaxSubArrSum(arr);//Function call

//     }
// }




//Trapped Rainwater (TC = O(n))most optimised soln
// import java.util.*;

// public class Practice{
//     public static int TrappedRainwater(int height[]){
//         int n = height.length;
//         //calculate left max boundary-array
//         int leftMax[] = new int[n];
//         leftMax[0] = height[0];
//         for(int i=1; i<n; i++){
//             leftMax[i] = Math.max(height[i],leftMax[i-1]);
//         }
//         //calculate right max boundary-array
//         int rightMax[] = new int[n];
//         rightMax[n-1]= height[n-1];
//         for(int i=n-2; i>=0; i--){
//             rightMax[i] = Math.max(height[i],rightMax[i+1]);
//         }
//         int width = 1;//width of bar =1
//         int TotalTW = 0;
//         for(int i=0; i<n; i++){
//             //waterLevel = min(left max boundary, right max boundary)
//             int waterLevel = Math.min(leftMax[i],rightMax[i]);

//             //trapped water = (waterLevel - height)*width(1)
//             int trappedWater = (waterLevel - height[i])*width;
//             TotalTW = TotalTW + trappedWater;
//         }
//         return TotalTW;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter no. of bars:");
//         int size = sc.nextInt();

//         int arr[] = new int[size]; //Array declared

//         System.out.println("\tEnter heights of bars->");
//         System.out.println("-------------------------------------");

//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         System.out.println();

//         System.out.print("Heights are:{");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("}");

//         int TotalTW = TrappedRainwater(arr);
//         System.out.println("Total trapped water is:"+TotalTW);
//     }
// }




//Best time to buy and sell Stock (TC = O(n))
// import java.util.*;

// public class Arrays{
//     public static int BuySellStock(int price[]){
//         int buyPrice = Integer.MAX_VALUE;
//         int maxProfit = Integer.MIN_VALUE;

//         for(int i=0; i<price.length; i++){
//             if(buyPrice < price[i]){
//                 int profit = price[i] - buyPrice;
//                 if(profit> maxProfit){
//                     maxProfit = profit;
//                 }
//             }else{
//                 buyPrice = price[i];
//             }
//         }
//         if(maxProfit < 0){
//             return 0;
//         }
//         return maxProfit;
// }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter no. of Days:");
//         int size = sc.nextInt();

//         int arr[] = new int[size]; //Array declared

//         System.out.println("\tEnter price of Stock->");
//         System.out.println("-------------------------------------");

//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         System.out.println();

//         System.out.print("Price are:{");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("}");
//         System.out.println("Max Profit is:"+BuySellStock(arr));

//     }
// }




//Given an integer array nums, return true if any value appears at least twice in the array,
// and return false if every element is distinct.
// import java.util.*;

// public class Practice{
//     // (brute force method)-TC=O(n^2)
//     public static boolean checkArray(int nums[]){
//         for(int i=0; i<nums.length; i++){
//             for(int j=i+1; j<nums.length; j++){
//                 if(nums[i]==nums[j]){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         int arr[] = new int[size];//array declared

//         System.out.println("\tEnter elements of array->");
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index :");
//             arr[i] = sc.nextInt();
//         }

//         System.out.print("Array is:{");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("}");
//         if (checkArray(arr)){
//             System.out.println("Some elements are same");
//         }else{
//             System.out.println("All elements are distinct");
//         }
//     }
// }



// //To insert an element in an array at specified position 
// import java.util.*;

// public class Practice{
//     public static void InsertNo(int arr[],int pos, int num){
//         // Check if the position is valid
//         if( pos<=0 || pos>arr.length){
//             System.out.println("Enter position between 1 to "+(arr.length));
//             return;
//         }
//         // a new array with an additional slot
//         int Narr[] = new int[arr.length+1];

//         // Copy elements before the specified position
//         for(int i=0; i<pos-1; i++){
//             Narr[i] = arr[i];
//         }
//         // Insert the new element at the specified position
//         Narr[pos-1] = num;
        
//         // Copy the remaining elements after the specified position
//         for(int i=pos-1; i<arr.length; i++){
//             Narr[i+1] = arr[i];
//         }
//         System.out.print("New Array is:[");
//         for(int i=0; i<Narr.length; i++){
//             System.out.print(Narr[i]+" ");
//         }
//         System.out.println("]");
        
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         int arr[] = new int[size];
//         System.out.println("Enter Array elements->");
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         System.out.print("Array is:[");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");

//         System.out.print("Enter position:");
//         int pos = sc.nextInt();
//         System.out.print("Enter num:");
//         int num = sc .nextInt();
        
//         InsertNo(arr, pos, num);
//     }
// }




// // To delete an element from an array at specified position
// import java.util.*;

// public class Practice{
//     public static void DeletePos(int arr[],int pos){
//         // Check if the position is valid
//         if( pos<=0 || pos>arr.length){
//             System.out.println("Enter position between 1 to "+(arr.length));
//             return;
//         }
//         // a new array with an deletion slot
//         int Narr[] = new int[arr.length-1];

//         // Copy elements before the specified position
//         for(int i=0; i<pos-1; i++){
//             Narr[i] = arr[i];
//         }
        
//         // Copy the remaining elements after the specified position
//         for(int i=pos-1; i<arr.length-1; i++){
//             Narr[i] = arr[i+1];
//         }
//         System.out.println("------------------------------------");
//         System.out.print("New Array is:[");
//         for(int i=0; i<Narr.length; i++){
//             System.out.print(Narr[i]+" ");
//         }
//         System.out.println("]");
        
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         int arr[] = new int[size];
//         System.out.println("Enter Array elements->");
//         for(int i=0; i<arr.length; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         System.out.print("Array is:[");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");

//         System.out.print("Enter position:");
//         int pos = sc.nextInt();
        
//         DeletePos(arr, pos);
//     }
// }

//Fuction to check if the nums array ids Palindrome or not
// public static boolean isPalindrome(int arr[]){
//      for(int i=0; i<arr.length/2; i++){
//           if(arr[i] == arr[arr.length-1-i]){
//                return true;
//           }
//      }
//      return false;
// }

// to find lcm and gcd and hcf

import java.util.*;
public class Arrays{
     public static int lcm(int a, int b) {
          return (a * b) / gcd(a, b);
     }
     //Euclidean Algorithm🙆🏻
     public static int gcd(int a, int b) {
          if(b==0){
               return a;
          }
          return gcd(b,a%b);
     }
     public static int hcf(int a, int b){
          return (a * b) / lcm(a, b);
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          System.out.println(gcd(10,15));
     }
}

