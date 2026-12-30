/* 
// MERGE SORT   TC -> O(nlog(n)) & SC -> O(n)
import java.util.*;
public class DivCon {
     public static void mergeSort(int arr[] , int si, int ei){
          if(si>=ei){
               return;
          }
          int mid = si +(ei-si)/2;
          mergeSort(arr, si, mid);
          mergeSort(arr, mid+1, ei);
          merge(arr,si,mid,ei);
     }
     public static void merge(int arr[], int si, int mid, int ei){
          int temp[] = new int[ei-si+1];
          int i = si;
          int j = mid+1;
          int k = 0;
          while(i<=mid && j<=ei){
               if(arr[i]<arr[j]){
                    temp[k] = arr[i];
                    k++; i++;
               }else{
                    temp[k] = arr[j];
                    k++; j++;
               }
          }
          while(i<=mid){
               temp[k++] = arr[i++];
          }
          while(j<=ei){
               temp[k++] = arr[j++];
          }
          for(k=0,i=si; k<temp.length; k++,i++){
               arr[i] = temp[k];
          }
     }
     public static void printArray(int arr[]){
          System.out.print("Sorted array is:{");
          for(int i=0; i<arr.length; i++){
               System.out.print(arr[i]+" ");
          }
          System.out.println("}");
     }
     public static void main(String args[]){
          Scanner sc = new Scanner (System.in);
          System.out.print("Enter Size:");
          int size = sc.nextInt();

          int arr[] = new int[size];
          System.out.println("Enter Values->");
          for(int i=0; i<arr.length; i++){
               System.out.print("arr["+i+"]:");
               arr[i] = sc.nextInt();
          }
          mergeSort(arr, 0, arr.length-1);
          printArray(arr);
     }
}




// QUICK SORT  TC -> O(nlog(n)) avg case, but O(n^2) in worst case & SC -> O(1) constant space
// Pivot and Partition Approach

import java.util.*;
public class Practice{
     public static void QuickSort(int arr[], int si,int ei){
          if(si>=ei){
               return;
          }
          // partition fn has done partition of array
          int pivIndex = partition(arr, si, ei);
          QuickSort(arr, si, pivIndex-1); // left Part
          QuickSort(arr, pivIndex+1, ei); // right Part
     }
     public static int partition(int arr[] , int si, int ei){
          // last element
          int pivot = arr[ei];
          // Iterator to make space for elements smaller than pivot
          int i= si-1;
          for(int j=si; j<ei; j++){
               if(arr[j]<=pivot){
                    i++;
                    //Swap
                    int temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
               }
          }
          int temp = arr[i+1];
          arr[i+1] = arr[ei];
          arr[ei] = temp;
          return i+1;
     }
     public static void printArray(int arr[]){
          System.out.print("Sorted Array is:{");
          for(int i=0; i<arr.length; i++){
               System.out.print(arr[i]+" ");
          }
          System.out.println("}");
     }
     
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          
          System.out.print("Enter Size:");
          int size = sc.nextInt();
          
          int arr[] = new int[size];
          for(int i=0; i<arr.length; i++){
               System.out.print("arr["+i+"]:");
               arr[i] = sc.nextInt();
          }
          QuickSort(arr, 0, arr.length-1);
          printArray(arr);
     }

}
t


// SEARCH IN SORTED AND ROTATED ARRAY TC->O(nlog(n)) SC->O(1) solved recursively

import java.util.*;
public class Practice{
     public static int Search(int arr[],int target, int si, int ei){
          if(si>ei){
               return -1;
          }
          // kaam
          int mid = si +(ei-si)/2;

          //case Found
          if(arr[mid]==target){
               return mid;
          }
          // lies on L1
          if(arr[si] <= arr[mid]){
               //case 1: left
               if(arr[si]<= target && target <= arr[mid]){
                    return Search(arr, target, si, mid-1);
               }else{
               //case 2: right     
                    return Search(arr, target, mid+1, ei);
               }
          }
          //lies on L2
          else{
               //case 3: Right
               if(arr[mid]<= target && target <= arr[ei]){
                    return Search(arr, target, mid+1, ei);
               }else{
               //case 4: left     
                    return Search(arr, target, si, mid-1);
               }
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner (System.in);

          System.out.print("Enter Size:");
          int size = sc.nextInt();
          int arr[] = new int[size];
          for(int i=0; i<arr.length; i++){
               System.out.print("arr["+i+"]:");
               arr[i] = sc.nextInt();
          }
          System.out.print("Enter target:");
          int target = sc.nextInt();
          int index = Search(arr, target, 0, arr.length-1);
          System.out.println("Index is :"+index);
     }
}
*/
