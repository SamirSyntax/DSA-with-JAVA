// //                         SORTING
/* 

| Sorting Algorithm  | Swaps in Worst Case                     | Notes                                                                                                             |
| ------------------ | --------------------------------------- | ----------------------------------------------------------------------------------------------------------------- |
| **Bubble Sort**    | ~ (O(n^2))                              | Every time two elements are out of order, they’re swapped. Lots of swaps.                                         |
| **Selection Sort** | **(O(n))**                              | Always exactly (n-1) swaps (one per iteration), which is the **minimum among all comparison-based sorts**.        |
| **Insertion Sort** | ~ (O(n^2))                              | Uses shifting instead of swapping, but if you count moves, it can be large.                                       |
| **Merge Sort**     | 0                                       | Doesn’t use swaps at all—only copies/merges.                                                                      |
| **Quick Sort**     | ~ (O(n \log n)) average, (O(n^2)) worst | Depends on pivoting and partitioning.                                                                             |
| **Heap Sort**      | ~ (O(n \log n))                         | Each heapify involves swaps.                                                                                      |
| **Counting Sort**  | 0                                       | No swaps, just counts and writes.                                                                                 |
| **Radix Sort**     | 0                                       | No swaps, works by distributing into buckets.                                                                     |
| **Bucket Sort**    | 0 (mostly)                              | Elements are distributed into buckets and then sorted inside each bucket (may involve swaps depending on method). |


// //BUBBLE SORT (TC-O(n²))
import java.util.*;

public class Sorting{
    public static void BubbleSortASC(int arr[]){
        for(int turn=0; turn<(arr.length)-1; turn++){
        boolean swapped = false;
            for(int j=0; j<(arr.length)-1-turn; j++){
                if(arr[j] > arr[j+1]){
                    swapped = true;    
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            if(swapped==false){
                break;
            }         
        }
        printArray(arr);//function call
        
    }
    public static void BubbleSortDSC(int arr[]){
        for(int turn=0; turn< arr.length-1; turn++){
            for(int j=0; j<=arr.length-2-turn; j++){
                if(arr[j]<arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1]= temp;
                }
            }
        }
        printArray(arr);        
    }
    public static void printArray(int arr[]){
        System.out.print("Sorted Array is:[");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("]");
    }
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter Size:");
        int size = sc.nextInt();
        
        int arr[] = new int[size];
        System.out.println("Enter Array elements->");
        for(int i=0; i<arr.length; i++){
            System.out.print("["+i+"] index:");
            arr[i] = sc.nextInt();
        }
        System.out.print("Array is:[");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("]");
        
        BubbleSortASC(arr);
        BubbleSortDSC(arr);
    }
}
*/


//SELECTION SORT (TC= O(n²))
// import java.util.*;

// public class Practice{
//     public static void SelectionSortASC(int arr[]){
//         for(int i=0 ; i<arr.length-1; i++){
//             int minPos = i;
//             for(int j= i+1; j<arr.length; j++){
//                 if(arr[minPos] > arr[j]){
//                     minPos = j;
//                 }
//             }
//             //swapping
//             int temp = arr[minPos];
//             arr[minPos] = arr[i];
//             arr[i] = temp;
//         }
//         printArray(arr); //Function call
//     }
//     //For descending order
//     public static void SelectionSortDES(int arr[]){
//         for(int i=0 ; i<=arr.length-2; i++){
//             int maxPos = i;
//             for(int j= i+1; j<arr.length; j++){
//                 if(arr[maxPos] < arr[j]){
//                     maxPos = j;
//                 }
//             }
//             //swapping
//             int temp = arr[maxPos];
//             arr[maxPos] = arr[i];
//             arr[i] = temp;
//         }
//         printArray(arr); //Function call
//     }       
//     public static void printArray(int arr[]){
//         System.out.print("Sorted Array is:[");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         int arr[] = new int[size];
//         System.out.println("Enter Array elemnets->");
//         for(int i= 0; i<size; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         //output array
//         System.out.print("Array is:[");
//         for(int i=0; i<size; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");
//         System.out.println();

//         SelectionSortASC(arr);//Function call
//         SelectionSortDES(arr);
//     }
// }




//function of ascending and desceding order using selection sort.
// import java.util.*;

// public class Practice{
//     //For descending order
//     public static void SelectionSortDES(int arr[]){
//         for(int i=0 ; i<=arr.length-2; i++){
//             int maxPos = i;
//             for(int j= i+1; j<arr.length; j++){
//                 if(arr[maxPos] < arr[j]){
//                     maxPos = j;
//                 }
//             }
//             //swapping
//             int temp = arr[maxPos];
//             arr[maxPos] = arr[i];
//             arr[i] = temp;
//         }
//         printArray(arr); //Function call
//     }
//     public static void SelectionSortASC(int arr[]){
//         for(int i=0 ; i<=arr.length-2; i++){
//             int minPos = i;
//             for(int j= i+1; j<arr.length; j++){
//                 if(arr[minPos] > arr[j]){
//                     minPos = j;
//                 }
//             }
//             //swapping
//             int temp = arr[minPos];
//             arr[minPos] = arr[i];
//             arr[i] = temp;
//         }
//         printArray(arr); //Function call
//     }
//     public static void printArray(int arr[]){
//         System.out.print("Sorted Array is:[");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");
//     }
//     public static void Exit(boolean operator){
//         if(operator==false){
//             System.out.println("Exit from the loop");
//         }
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         int arr[] = new int[size];
//         System.out.println("Enter Array elemnets->");
//         for(int i= 0; i<size; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         //output array
//         System.out.print("Array is:[");
//         for(int i=0; i<size; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");
//         System.out.println("Wants to work-> enter true");
//         System.out.println("No work-> enter false");
//         System.out.print("Enter Operator:");
//         boolean operator = sc.nextBoolean();
//         if(operator==false){
//             System.out.println("Exit from the loop");
//         }
        
//         while(operator){
//             System.out.println("\tSorted Array Machine");
//             System.out.println("=============================================");
//             System.out.println("1-> Sort in Ascending Order");
//             System.out.println("2-> Sort in Descending Order");
//             System.out.println("3-> Exit");
//             System.out.print("Enter Choice:");
//             int choice = sc.nextInt();
//             switch(choice){
//                 case 1: SelectionSortASC(arr);
//                         break;
//                 case 2: SelectionSortDES(arr);
//                         break;
//                 case 3 :Exit(false);
//                         break;      
//             }
//         }
        
//     }
// }



// //INSERTION SORTING (TC-O(n^2))
// import java.util.*;

// public class Practice{
//     public static void InsertionSortASC(int arr[]){
//         for(int i=1; i<arr.length; i++){
//             int curr = arr[i];
//             int prev = i-1;
//             while((prev>=0)&& arr[prev]>curr){
//                 arr[prev+1]= arr[prev];
//                 prev--;
//             }
//             arr[prev+1] = curr;
//         }
//         printArray(arr);//Function call
//     }
//     public static void printArray(int arr[]){
//         System.out.print("Sorted Array is:[");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");
//     }
//     public static void InsertionSortDES(int arr[]){
//         for(int i=1; i<arr.length; i++){
//             int curr = arr[i];
//             int prev = i-1;
//             while((prev>=0)&& arr[prev]<curr){
//                 arr[prev+1]= arr[prev];
//                 prev--;
//             }
//             arr[prev+1] = curr;
//         }
//         printArray(arr);//Function call
//     }

//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         int arr[] = new int[size];
//         System.out.println("Enter Array elemnets->");
//         for(int i= 0; i<size; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         //output array
//         System.out.print("Array is:[");
//         for(int i=0; i<size; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");

//         InsertionSortASC(arr);//Function call
//         InsertionSortDES(arr);
//     }
// }




//INBUILT SORTING
// import java.util.Arrays;
// import java.util.Scanner;

// public class Sorting{
//     public static void printArray(int arr[]){
//         System.out.print("Sorted Array is:[");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");
//     }

//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter Size:");
//         int size = sc.nextInt();

//         int arr[] = new int[size];
//         System.out.println("Enter Array elemnets->");
//         for(int i= 0; i<size; i++){
//             System.out.print("["+i+"] index:");
//             arr[i] = sc.nextInt();
//         }
//         //output array
//         System.out.print("Array is:[");
//         for(int i=0; i<size; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");

        //Array sorting function for ascending order
        // Arrays.sort(arr);
        // printArray(arr);
        //                      OR
        // Arrays.sort(arr,0,4);
        // printArray(arr);
//     }
// }  



//USing Inbuilt Sorting function for descending order
// import java.util.Collections;
// import java.util.Arrays;

// public class Practice{
//     public static void printArray(Integer arr[]){
//         System.out.print("Sorted Array is:[");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");
//     }

//     public static void main(String args[]){
//         Integer arr[] = {1,2,3,4,5};
//         // Arrays.sort(arr,Collections.reverseOrder());
//         // printArray(arr);

//         Arrays.sort(arr,0,3,Collections.reverseOrder());
//         printArray(arr);
        
//     }
// } 



//COUNTING SORTING
// import java.util.*;

// public class Practice{
//     public static void CountingSortASC(int arr[]){
//         int largest = Integer.MIN_VALUE;
//         for(int i=0; i<arr.length; i++){
//             largest = Math.max(largest,arr[i]);
//         }
//         //Declaring Count array
//         int count[] =new int[largest+1];
//         for(int i=0; i<arr.length; i++){
//             count[arr[i]]++;
//         }
//         //sorting
//         int j=0;
//         for(int i=0; i<count.length; i++){
//             while(count[i]>0){
//                 arr[j] = i;
//                 j++;
//                 count[i]--;
//             }
//         }
//         System.out.print("Sorted Array is:[");
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("]");
//     }
//     public static void CountingSortDSC(int arr[]){
//         int largest = Integer.MIN_VALUE;
//         for(int i=0 ; i<arr.length; i++){
//             largest = Math.max(largest,arr[i]);
//         }
//         //declare count array
//         int count[] = new int[largest+1];
//         for(int i=0; i<arr.length; i++){
//             count[arr[i]]++;
//         }
//         //sorting
//         int j=0;
//         for(int i = count.length-1; i>=0; i--){
//             while(count[i]>0){
//                 arr[j] = i;
//                 j++;
//                 count[i]--;
//             }
//         }
//         printArray(arr);
//     }

//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter size:");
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

//         //Function Call
//         CountingSortASC(arr);
//         CountingSortDSC(arr);
//     }
// }




// // Basic Sorting Question
// // You can use this array as an example :[3,6,2,1,8,7,4,5,3,1]
// // sort an array in DESCENDING order 
// public class Practice{
//         public static void BubbleSort(int arr[]){
//             for(int turn=0; turn< arr.length-1; turn++){
//                 for(int j=0; j<=arr.length-2-turn; j++){
//                     if(arr[j]<arr[j+1]){
//                         int temp = arr[j];
//                         arr[j] = arr[j+1];
//                         arr[j+1]= temp;
//                     }
//                 }
//             }
//             printArray(arr);        
//         }
//         public static void SelectionSort(int arr[]){
//             for(int i=0; i<arr.length-1; i++){
//                 int maxPos = i;
//                 for(int j=i+1; j<arr.length; j++){
//                     if(arr[maxPos]<arr[j]){
//                         maxPos =j;
//                     }
//                 }
//                 int temp = arr[maxPos];
//                 arr[maxPos] = arr[i];
//                 arr[i] = temp;
//             }
//             printArray(arr);
//         }
//         public static void InsertionSort(int arr[]){
//             for(int i=1; i<arr.length; i++){
//                 int curr = arr[i];
//                 int prev = i-1;
//                 while(prev>=0 && arr[prev]<curr){
//                     arr[prev+1] = arr[prev];
//                     prev--;
//                 }
//                 arr[prev+1] = curr;
//             }
//             printArray(arr);
//         }
//         public static void printArray(int arr[]){
//             System.out.print("Sorted Array is:[");
//             for(int i=0; i<arr.length; i++){
//                 System.out.print(arr[i]+" ");
//             }
//             System.out.println("]");
//         }
    
//         public static void main(String args[]){
//             int arr[] = {3,6,2,1,8,7,4,5,3,1};
//             BubbleSort(arr);
//             SelectionSort(arr);
//             InsertionSort(arr);
//         }
//     }    

/*

// interpolation Search
import java.util.*;
public class Practice{
    public static int interpolationSearch(int arr[],int key){
        int si = 0;
        int ei = arr.length-1;
        while(si<=ei && key >= arr[si] && key<=arr[ei]){
            int mid  = (si + ((key - arr[si])* (ei-si))/(arr[ei]-arr[si]));
            if(arr[mid]==key){
                return mid;
            }else if(arr[mid]>key){
                ei = mid-1;
            }else{
                si = mid+1;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int arr[] = {2,4,6,8,10};
        int ans = binarySearch(arr,10);
        System.out.println(ans);
    }
}


// Cycle Sort

import java.util.*;

public class CycleSort {
    public static void cycleSort(int[] arr) {
        int n = arr.length;
        int swaps = 0;

        // Traverse array elements
        for (int cycleStart = 0; cycleStart <= n - 2; cycleStart++) {
            int item = arr[cycleStart];

            // Find position where we put the item
            int pos = cycleStart;
            for (int i = cycleStart + 1; i < n; i++) {
                if (arr[i] < item) {
                    pos++;
                }
            }

            // If item already in correct position, continue
            if (pos == cycleStart) continue;

            // Skip duplicates
            while (item == arr[pos]) {
                pos++;
            }

            // Put item to its right position
            if (pos != cycleStart) {
                int temp = item;
                item = arr[pos];
                arr[pos] = temp;
                swaps++;
            }

            // Rotate rest of the cycle
            while (pos != cycleStart) {
                pos = cycleStart;

                for (int i = cycleStart + 1; i < n; i++) {
                    if (arr[i] < item) {
                        pos++;
                    }
                }

                while (item == arr[pos]) {
                    pos++;
                }

                if (item != arr[pos]) {
                    int temp = item;
                    item = arr[pos];
                    arr[pos] = temp;
                    swaps++;
                }
            }
        }

        System.out.println("Sorted array: " + Arrays.toString(arr));
        System.out.println("Minimum swaps: " + swaps);
    }

    public static void main(String[] args) {
        int[] arr = {7, 6, 5, 4};
        cycleSort(arr);
    }
}

 */