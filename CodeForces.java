
/* 

//Is your horseshoe on the other hoof?

import java.util.*;
public class Practice{
     public static void Count(int arr[]){
          int max = Integer.MIN_VALUE;
          for(int i=0; i<4; i++){
               int count =1;
               int num = arr[i];
               while(i<arr.length-1 && num == arr[i+1]){
                    count++;i++;
               }
               if(count>max){
                    max = count;
               }
          }
          System.out.println(max-1);
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int arr[] = new int[4];
          for(int i=0; i<4; i++){
               arr[i] = sc.nextInt();
          }
          Count(arr);
     }
}


//YES or YES
import java.util.*;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int n = sc.nextInt();
          String strs[] = new String[n];
          for(int i=0; i<n; i++){
               strs[i] = sc.next();
          }
          System.out.println();
          for(int i=0; i<strs.length; i++){
               String str = strs[i].toLowerCase();
               if(str.equals("yes")){
                    System.out.println("YES");
               }else{
                    System.out.println("NO");
               }
          }
     }
}



//Sereja and Dima

import java.util.*;
public class Practice{
     public static void countSort(int arr[]){
          int max = Integer.MIN_VALUE;
          for(int i=0; i<arr.length; i++){
               if(arr[i]>max){
                    max = arr[i];
               }
          }
          int count[] = new int[max+1];
          for(int i=0; i<arr.length; i++){
               count[arr[i]]++;
          }
          int j=0;
          for(int i =0; i<count.length; i++){
               while(count[i]>0){
                    arr[j] = i;
                    j++;
                    count[i]--;
               }
          }
         
     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int size  = sc.nextInt();
          int arr[] = new int[size];
          for(int i=0; i<arr.length; i++){
               arr[i] = sc.nextInt();
          }
          countSort(arr);
          int S =0;int D =0;
          for(int i=0; i<arr.length; i++){
               if(i%2!=0){
                    D += arr[i];
               }else{
                    S += arr[i];
               }
          }
          System.out.print(S);
          System.out.print(D);
     }
}


// polycarp and coins
import java.util.*;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int t = sc.nextInt();
          int grid[][] = new int[t][2];
          int row = 0;
          while(t!=0){
               long n = sc.nextLong();
               int c2 = (int)Math.floor(n/3);
               int c1 = (int)(n - (2*c2)); 
               grid[row][0] = c1;
               grid[row][1] = c2;
               row++;
               t--;
          }
          for(int i=0; i<grid.length; i++){
               System.out.println(grid[i][0]+" "+grid[i][1]);
          }
     }
}


// osu!mania

import java.util.*;
public class Practice{
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int t = sc.nextInt();
          String strs[] = new String[t];
          int k = 0;
          while(t != 0){
               int row = sc.nextInt();
               char grid[][] = new char[row][4];
               for(int i=0; i<row; i++){
                    for(int j=0; j<4; j++){
                         grid[i][j] = sc.next().charAt(0);
                    }
               }
               StringBuilder sb = new StringBuilder("");
               for(int i=grid.length-1; i>=0; i--){
                    for(int j= grid[0].length-1; j>=0; j--){
                         if(grid[i][j]=='#'){
                              sb.append((j + 1) + " ");
                         }
                    }
               }
               strs[k++] = sb.toString();
               t--;
          }
          for(int i=0; i<strs.length; i++){
               System.out.println(strs[i]);
          }
     }
}

// Cards for friends
import java.util.*;
public class Practice{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        String strs[] = new String[t];
        int p = 0;
        while(t != 0){
            int w = sc.nextInt();
            int h = sc.nextInt();
            int n = sc.nextInt();
            int nop = 0;
            if(w%2!=0 && h %2!=0){
                nop = 1;
            }
            while(w%2==0 && h%2==0){
                w = w/2;
                h = h/2;
                nop += 4;
            }
            while(w%2==0){
                w = w/2;
                nop += 2;
            }
            while(h%2==0){
                h = h/2;
                nop += 2;
            }
            if(nop>=n){
                strs[p++] = "YES";
            }else{
                strs[p++] = "NO";
            }
            t--;
        }
        for(String str: strs){
            System.out.println(str);
        }
    }
}

 */

