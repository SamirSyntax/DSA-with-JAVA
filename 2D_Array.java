//                             2D ARRAY
// //code to search a key in 2d array with TC-O(n^2)
// import java.util.*;

// public class Practice{
//     public static boolean BruteSearch(int arr[][],int key){
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 if (arr[i][j] == key){
//                     System.out.print("index is:["+(i+1)+"]["+(j+1)+"]");
//                     return true;
//                 }
//             }
//         }
//         System.out.println("key does not exist!");
//         return false;
//     }
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter rows:");
//         int rows = sc.nextInt();

//         System.out.print("Enter columns:");
//         int col = sc.nextInt();
//         //2D array declared
//         int arr[][] = new int[rows][col];
//         System.out.println("Enter Matrix elements->");
//         //Input matrix
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<col; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 arr[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }
//         //output matrix
//         System.out.println("Matrix is:");
//         for(int i=0; i<arr.length; i++){ //rows =arr.length
//             for(int j=0; j<arr[0].length; j++){ // col= arr[0].length
//                 System.out.print(arr[i][j]+" ");
//             }
//             System.out.println();
//         }
//         System.out.print("Enter key needs to be searched:");
//         int key = sc.nextInt();
//         BruteSearch(arr, key);    
//     }
// }




// find minimu and maximium no. in 2d array
// import java.util.*;

// public class Practice{
//     public static void printMax(int arr[][]){
//         int max = Integer.MIN_VALUE;
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 if(arr[i][j]> max){
//                     max = arr[i][j];
//                 }
//             }
//         }
//         System.out.println("Maximum is:"+max);
//     }
//     public static void printMin(int arr[][]){
//         int min =Integer.MAX_VALUE;
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 if(arr[i][j]<min){
//                     min = arr[i][j];
//                 }
//             }
//         }
//         System.out.println("Minimum is :"+min);
//     }
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter rows:");
//         int rows = sc.nextInt();

//         System.out.print("Enter columns:");
//         int col = sc.nextInt();
//         //2D array declared
//         int arr[][] = new int[rows][col];
//         System.out.println("Enter Matrix elements->");
//         //Input matrix
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<col; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 arr[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }
//         //output matrix
//         System.out.println("Matrix is:");
//         for(int i=0; i<arr.length; i++){ //rows =arr.length
//             for(int j=0; j<arr[0].length; j++){ // col= arr[0].length
//                 System.out.print(arr[i][j]+" ");
//             }
//             System.out.println();
//         }
//         printMax(arr);//function call
//         printMin(arr);
        
//     }
// }





//Sum of Matrix
// import java.util.*;

// public class Practice{
//     public static void SumMatrix(int mat1[][],int mat2[][],int n,int m){
//         int mat3[][] = new int[n][m];

//         for(int i =0; i< mat3.length; i++){
//             for(int j=0; j< mat3[0].length; j++){
//                 mat3[i][j] = mat1[i][j] + mat2[i][j];
//             }
//         }
//         //output
//         System.out.println("---------------------------------");
//         System.out.println("Sum of Matrix 1 and 2 is->");
//         for(int i=0; i<mat3.length; i++){
//             for(int j=0; j<mat3[0].length; j++){
//                 System.out.print(mat3[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }
    
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter rows:");
//         int rows = sc.nextInt();

//         System.out.print("Enter columns:");
//         int col = sc.nextInt();
//         //2D array declared
//         int mat1[][] = new int[rows][col];
//         System.out.println("Enter Matrix I elements->");
//         //Input matrix 1
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<col; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 mat1[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }

//         int mat2[][] = new int[rows][col];
//         System.out.println("Enter Matrix II elements->");
//         //Input matrix 2
//         for(int i=0; i<mat2.length; i++){
//             for(int j=0; j< mat2[0].length; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 mat2[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }
//         SumMatrix(mat1, mat2, rows, col);
//     }
// }



//transpose of Matrix
// import java.util.*;

// public class Practice{
//     public static void Taranspose(int mat[][],int n, int m){
//         int arr[][]= new int[n][m];
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 arr[i][j] = mat[j][i];
//             }
//         }
//         System.out.println("Transpose Matrix is:");
//         for(int i=0; i<arr.length; i++){
//             for(int j=0; j<arr[0].length; j++){
//                 System.out.print(arr[i][j]+"  ");
//             }
//             System.out.println();
//         }

//     }
    
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter rows:");
//         int rows = sc.nextInt();

//         System.out.print("Enter columns:");
//         int col = sc.nextInt();
//         //2D array declared
//         int mat[][] = new int[rows][col];
//         System.out.println("Enter Matrix elements->");
//         //Input matrix 
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<col; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 mat[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }
//         System.out.println("Matrix is:");
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 System.out.print(mat[i][j]+"  ");
//             }
//             System.out.println();
//         }
//         Taranspose(mat, rows, col);

//     }
// }




// // SPIRAL MATRIX
// import java.util.*;

// public class Practice{
//     public static void SpiralMatrix(int mat[][]){
//         int startRow = 0;
//         int startCol = 0;
//         int endRow = mat.length-1;
//         int endCol = mat[0].length-1;

//         while((startRow<=endRow) && (startCol<=endCol)){
//             //top part sr-fix
//             for(int j =startCol; j<=endCol; j++){
//                 System.out.print(mat[startRow][j]+" ");
//             }
//             //right part ec-fix
//             for(int i= startRow+1; i<=endRow; i++){
//                 System.out.print(mat[i][endCol]+" ");
//             }
//             //bottom part er-fix
//             for(int j= endCol-1; j>=startCol; j--){
//                 if(startRow==endRow){
//                     break;
//                 }
//                 System.out.print(mat[endRow][j]+" ");
//             }
//             //left part sc-fix
//             for(int i=endRow-1; i>=startRow+1; i--){
//                 if(startCol==endCol){
//                     break;
//                 }
//                 System.out.print(mat[i][startCol]+" ");
//             }
//             startRow++;
//             startCol++;
//             endRow--;
//             endCol--;
//         }
//     }
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter rows:");
//         int rows = sc.nextInt();

//         System.out.print("Enter columns:");
//         int col = sc.nextInt();
//         //2D array declared
//         int mat[][] = new int[rows][col];
//         System.out.println("Enter Matrix elements->");
//         //Input matrix 
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<col; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 mat[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }
//         System.out.println("Matrix is:");
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 System.out.print(mat[i][j]+"\t");
//             }
//             System.out.println();
//         }
//         SpiralMatrix(mat);
//     }
// }




// //Diagonal Sum
// import java.util.*;

// public class Practice{
//     // brute force method (TC= O(n^2))
//     public static void DiagonalSum(int mat[][]){
//         int sum =0;
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 if(i==j){
//                     sum += mat[i][j];
//                 }else if(i+j == mat.length-1){
//                     sum += mat[i][j];
//                 }
//             }
//         }
//         System.out.println("Sum is :"+sum);
//     }
//     // optimised soln (TC= O(n))
//     public static void Diagonalsum(int mat[][]){ 
//         int sum =0;
//         for(int i=0; i<mat.length; i++){
//             // primary diagonal
//             sum = sum + mat[i][i]; //i==j

//             //secondary diagonal
//             if( i != mat.length-1-i){
//                 sum = sum + mat[i][mat.length-1-i]; //i+j == n-1
//             }
//         }
//         System.out.println("Sum is :"+sum);
//     }
    
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter rows:");
//         int rows = sc.nextInt();

//         System.out.print("Enter columns:");
//         int col = sc.nextInt();
//         //2D array declared
//         int mat[][] = new int[rows][col];
//         System.out.println("Enter Matrix elements->");
//         //Input matrix 
//         for(int i=0; i<rows; i++){
//             for(int j=0; j<col; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 mat[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }
//         System.out.println("Matrix is:");
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 System.out.print(mat[i][j]+"\t");
//             }
//             System.out.println();
//         }
//         DiagonalSum(mat);// basic call
//         Diagonalsum(mat);// optimised call
//     }
// }




// // Search index in Sorted 2D Matrix Staircase Approach(TC-O(n+m))
// import java.util.Scanner;

// public class Practice{
//     // considering (0,m-1)as starting cell
//     public static boolean StaircaseSearch(int mat[][], int key){
//         int row = 0;
//         int col = mat[0].length-1;
//         while(row <=mat.length-1 && col>=0){
//             if(mat[row][col]==key){
//                 System.out.println("Index is :["+(row+1)+"]["+(col+1)+"]");
//                 return true;
//             }
//             if(mat[row][col]>key){
//                 col--;
//             }
//             else if(mat[row][col]<key){
//                 row++;
//             }
//         }
//         System.out.println("Key does'n exist!");
//         return false;
//     }
//     //considering (n-1,0)as starting cell
//     public static boolean Staircase(int mat[][],int key){
//         int row = mat.length-1;
//         int col = 0;
//         while(row>=0 && col<=mat[0].length-1){
//             if(mat[row][col]==key){
//                 System.out.println("Index is :["+(row+1)+"]["+(col+1)+"]");
//                 return true;
//             }
//             if(mat[row][col]>key){
//                 row--;
//             }
//             else if(mat[row][col]<key){
//                 col++;
//             }
//         }
//         System.out.println("Key does't Exist!");
//         return false;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter rows:");
//         int row = sc.nextInt();

//         System.out.print("Enter columns:");
//         int col = sc.nextInt();

//         int mat[][] = new int[row][col];
//         System.out.println("Enter elemnets of Matrix->");
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 mat[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }
//         System.out.println("Matrix is=>");
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 System.out.print(mat[i][j]+"   ");
//             }
//             System.out.println();
//         }
//         System.out.print("Enter key:");
//         int key = sc.nextInt();
//         //StaircaseSearch(mat, key);
//         Staircase(mat, key);
//     }
// }



// //print the no. of frequency in 2d array
// import java.util.*;

// public class Practice{
//     public static void Frequency(int mat[][],int key){
//         int freq = 0;
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 if(mat[i][j]==key){
//                     freq++;
//                 }
//             }
//         }
//         System.out.println("Frequency of "+key+" is:"+freq);
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter rows:");
//         int row = sc.nextInt();

//         System.out.print("Enter columns:");
//         int col = sc.nextInt();

//         int mat[][] = new int[row][col];
//         System.out.println("Enter elemnets of Matrix->");
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 mat[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }
//         System.out.println("Matrix is=>");
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 System.out.print(mat[i][j]+"   ");
//             }
//             System.out.println();
//         }
//         System.out.print("Enter key no:");
//         int key = sc.nextInt();

//         Frequency(mat, key);
        
//     }
// }




//Print out the sum of the numbers of any row of the “mat” array.
// import java.util.*;

// public class Practice{
//     public static void RowSum(int mat[][],int row){
//         int rowSum = 0;
//         for(int j=0; j<mat[0].length; j++){
//             rowSum = rowSum +mat[row-1][j];
//         }
//         System.out.println("Sum of "+row+" is:"+rowSum);
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter rows:");
//         int row = sc.nextInt();

//         System.out.print("Enter columns:");
//         int col = sc.nextInt();

//         int mat[][] = new int[row][col];
//         System.out.println("Enter elemnets of Matrix->");
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 System.out.print("["+i+"]["+j+"] index:");
//                 mat[i][j] = sc.nextInt();
//             }
//             System.out.println();
//         }
//         System.out.println("Matrix is=>");
//         for(int i=0; i<mat.length; i++){
//             for(int j=0; j<mat[0].length; j++){
//                 System.out.print(mat[i][j]+"   ");
//             }
//             System.out.println();
//         }
//         System.out.print("Enter row no:");
//         int key = sc.nextInt();

//         RowSum(mat,key);
        
//     }
// }