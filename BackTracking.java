/*

// BACKTRACKING ON ARRAYS
import java.util.*;
public class Practice{
     public static void changeArr(int arr[] ,int i, int val){
          // base case
          if(i==arr.length){
               print(arr);
               return;
          }
          //recursion
          arr[i] = val;
          changeArr(arr, i+1, val+1);// fnx call step
          arr[i] = arr[i] - 2; //fnx bactrack step
     }
     private static void print(int arr[]){
          for(int i=0; i<arr.length; i++){
               System.out.print(arr[i]+" ");
          }
          System.out.println();
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int arr[] = new int[5];
          changeArr(arr, 0, 1);
          print(arr);
     }
}


//Find Subsets    TC- O(n * 2^n)

import java.util.*;
public class Practice{
     public static void Subsets(String str, String ans, int i){
          // Base case
          if(i==str.length()){
               if(ans.length()==0){
                    System.out.println("null");
               }else{
                    System.out.println(ans);
               }
               return;
          }
          //Yes choice
          Subsets(str, ans+str.charAt(i), i+1);
          // No
          Subsets(str, ans, i+1);
     }
     public static void main (String args[]){
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter String:");
          String str = sc.next();
          Subsets(str, "", 0);
     }
}


//Find Permutations  TC-> O(n * !n)
import java.util.*;
public class Practice{
     public static void findPermutation(String str, String ans){
          //base case
          if(str.length()==0){
               System.out.println(ans);
               return;
          }
          for(int i=0; i<str.length(); i++){
               char curr = str.charAt(i);
               // "abcde" => "ab" + "de" = "abde"
               String newStr = str.substring(0,i) + str.substring(i+1);
               findPermutation(newStr, ans+curr);
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter String:");
          String str = sc.next();
          findPermutation(str, "");
     }
}

// N- QUEENS All Solutions (TC-> O(!n))

import java.util.*;
public class Practice{
     public static void nQueens(char board[][] ,int row){
          //base case
          if(row == board.length){
               printBoard(board);
               count++;
               return;
          }
          for(int j=0; j<board.length; j++){
               if(isSafe(board, row, j)){
                    board[row][j] = 'Q';
                    nQueens(board, row+1);// function call
                    board[row][j] = 'X'; //  backtracking step
               }
          }
     }
     public static boolean isSafe(char board[][], int row, int col){
          // for vertical
          for(int i= row-1; i>=0; i--){
               if(board[i][col]=='Q'){
                    return false;
               }
          }
          //left Diagonal
          for(int i=row-1,j=col-1; i>=0 && j>=0 ; i--,j--){
               if(board[i][j]=='Q'){
                    return false;
               }
          }
          //Right Diagonal
          for(int i=row-1 ,j = col+1; i>=0 && j<board.length; i--, j++){
               if(board[i][j] =='Q'){
                    return false;
               }
          }
          return true;
     }
     public static void printBoard(char board[][]){
          for(int i=0; i<board.length; i++){
               for(int j=0; j<board[0].length; j++){
                    System.out.print(board[i][j]+" ");
               }
               System.out.println();
          }
          System.out.println();
     }
     static int count =0;
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);

          System.out.print("Enter Size:");
          int n = sc.nextInt();
          //initialize
          char board[][] = new char[n][n];
          for(int i=0; i<n; i++){
               for(int j=0; j<n; j++){
                    board[i][j] = 'X';
               }
          }
          nQueens(board, 0);
     }
}


// Check if the Solution exist or not and ,print one Solution of N-QUEEN
import java.util.*;
public class Practice{
     public static boolean nQueens(char board[][], int row){
          if(row == board.length){
               return true;
          }
          for(int j=0; j<board.length; j++){
               if(isSafe(board,row, j)){
                    board[row][j] = 'Q';
                    if(nQueens(board, row+1)){
                         return true;
                    }
                    board[row][j] = 'X';
               }
          }
          return false;
     }
     public static boolean isSafe(char board[][], int row, int col){
          // vertical
          for(int i= row-1; i>=0; i--){
               if(board[i][col]=='Q'){
                    return false;
               }
          }
          //left Diagonal
          for(int i= row-1, j = col-1; i>=0 && j>=0; i--,j--){
               if(board[i][j]=='Q'){
                    return false;
               }
          }
          //right Diagonal
          for(int i=row-1,j= col+1; i>=0 && j<board.length; i--,j++){
               if(board[i][j]=='Q'){
                    return false;
               }
          }
          return true;
     }
     public static void printBoard(char board[][]){
          
          System.out.println("----------------board----------------");
          for(int i=0; i<board.length; i++){
               for(int j=0; j<board[0].length; j++){
                    System.out.print(board[i][j]+" ");
               }
               System.out.println();
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter no. of Queens:");
          int n = sc.nextInt();
          char board[][] = new char[n][n];
          //initialize
          for(int i=0; i<n; i++){
               for(int j=0; j<n; j++){
                    board[i][j] = 'X';
               }
          }
          if(nQueens(board, 0)){
               System.out.println("Solution is Possible!");
               printBoard(board);
          }else{
               System.out.println("Solution is not possible!");
          }
     }
}

//GRID WAYS

import java.util.*;
public class Practice{
     public static int gridWays(int grid[][],int row, int col){
          if(row==grid.length-1 || col==grid[0].length-1){
               return 1;
          }
          // if(row==grid.length-1 && col==grid[0].length-1){ // condn for last cell
          //      return 1;
          // }else if(row == grid.length || col == grid[0].length){ // condn for boundary cross
          //      return 0;
          // }
          //                   down                      right
          return gridWays(grid,row+1,col)+ gridWays(grid, row, col+1);
     }
          public static void main(String args[]){
          Scanner sc = new Scanner(System.in);

          System.out.print("Enter Row:");
          int n = sc.nextInt();
          System.out.print("Enter Col:");
          int m = sc.nextInt();

          int grid[][] = new int[n][m];
          System.out.println("Total grid ways:"+ gridWays(grid,0,0));
     }
}

//GRID WAYS TRICK
import java.util.*;
public class Practice{
     public static int factorial(int n){
          if(n==0 || n==1){
               return 1;
          }
          return n*factorial(n-1);
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int n = sc.nextInt();
          int m = sc.nextInt();
          System.out.println("Toatal ways:"+factorial(n-1+m-1)/(factorial(n-1)*factorial(m-1)));
     }
}

// fns for grid ways with obstacles int the path 

class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        return totalWays(obstacleGrid, 0,0);
    }
    public int totalWays(int grid[][], int row, int col){
        if(row==grid.length-1 && col==grid[0].length-1){
            return 1;
        }
        if(row==grid.length || col==grid[0].length){
            return 0;
        }
        if(grid[row][col]==1){
            return 0;
        }
        return totalWays(grid, row+1, col) + totalWays(grid, row, col+1);
    }
}


// SUDOKU SOLVER

import java.util.*;
public class Practice{
     public static boolean Sudoku(int grid[][], int row, int col){
          // Base Case
          if(row == 9 && col == 0){
               return true;
          }
          //recursion 
          int nextrow = row, nextcol = col+1;
          if(col+1 ==9){
               nextrow = row+1;
               nextcol = 0;
          }
          // already set elements
          if(grid[row][col]!=0){
              return Sudoku(grid, nextrow, nextcol);
          }

          for(int val =1; val<=9; val++){
               if(isSafe(grid, val, row, col)){
                    grid[row][col] = val;
                    if(Sudoku(grid,nextrow,nextcol)){ // solution exist
                         return true;
                    }
                    // if soln not exists     
                    grid[row][col] = 0; // backtrack and try next number
               }
          }
               
          return false;
     }
     public static boolean isSafe(int grid[][], int val, int row, int col){
          // col
          for(int i=0; i<=8; i++){
               if(grid[i][col]==val){
                    return false;
               }
          }
          // row
          for(int j = 0;j<=8; j++){
               if(grid[row][j]==val){
                    return false;
               }
          }
          // 3X3 grid
          int sr = (row/3)*3;
          int sc = (col/3)*3;
          for(int i=sr; i<sr+3; i++){
               for(int j=sc; j<sc+3; j++){
                    if(grid[i][j]==val){
                         return false;
                    }
               }
          }
          return true;
     }
     public static void printSudoku(int grid[][]){
          System.out.println();
          for(int i=0; i<grid.length; i++){
               for(int j =0; j<grid[0].length; j++){
                    System.out.print(grid[i][j]+" ");
               }
               System.out.println();
          }
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int grid[][] = {{5,3,0,0,7,0,0,0,0},
                          {6,0,0,1,9,5,0,0,0},
                          {0,9,8,0,0,0,0,6,0},
                          {8,0,0,0,6,0,0,0,3},
                          {4,0,0,8,0,3,0,0,1},
                          {7,0,0,0,2,0,0,0,6},
                          {0,6,0,0,0,0,2,8,0},
                          {0,0,0,4,1,9,0,0,5},
                          {0,0,0,0,8,0,0,7,9} };

          if(Sudoku(grid, 0, 0)){
               System.out.println("Solution exist👇🏻");
               printSudoku(grid);
          }else{
               System.out.println("Solution d'ont exist 🙅🏻‍♂️");
          }
     }
}
 */