// PATTERNS

//Solid Rectangle
// import java.util.*;

// public class Patterns{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("no. of rows:");
//         int n = sc.nextInt();

//         System.out.print("no. of columns:");
//         int m = sc.nextInt();

//         for(int i=1; i<=n; i++){
//             for(int j=0; j<=m; j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }



//Hollow Rectangle

// import java.util.*;

// public class Patterns{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         System.out.print("col m:");
//         int m = sc.nextInt();

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=m; j++){
//                 if(i==1||j==1||i==n||j==m){
//                     System.out.print("* ");
//                 }else{
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }



//Half Pyramid

// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         System.out.print("col m:");
//         int m = sc.nextInt();

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=i; j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }

//Inverted Half Pyramid
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         System.out.print("col m:");
//         int m = sc.nextInt();

//         for(int i=n; i>=1; i--){
//             for(int j=1; j<=i; j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }

//                           OR
// for(int i=1; i<=n; i++){
//     for(int j=1; j<=n+1-i; j++){
//         System.out.print("* ");
//     }
//     System.out.println();
// }


//Half Pyramid with no.
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         System.out.print("col m:");
//         int m = sc.nextInt();

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=i; j++){
//                 System.out.print(j+" ");
//             }
//             System.out.println();
//         }
//     }
// }


//character Pattern
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         System.out.print("col m:");
//         int m = sc.nextInt();

//         char ch = 'A';

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=i; j++){
//                 System.out.print(ch+" ");
//                 ch++;
//             }
//             System.out.println();
//         }
//     }
// }

//Floyds triangle

// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         System.out.print("col m:");
//         int m = sc.nextInt();

//         int num =1;

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=i; j++){
//                 System.out.print(num+" ");
//                 num++;
//             }
//             System.out.println();
//         }
//     }
// }


// 0-1 Triangle
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=i; j++){
//                 if((i+j)%2==0){
//                     System.out.print("1 ");
//                 }else{
//                     System.out.print("0 ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }


//inverted Half Pyramid inverted by 180 degree
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=n-i; j++){
//                System.out.print("  "); 
//             }
//             for(int j=1; j<=i; j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }



//Butterfly Pattern
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=i; j++){
//                 System.out.print("* ");
//             }
//             for(int j=1; j<=2*(n-i); j++){
//                 System.out.print("  ");
//             }
//             for(int j=1; j<=i; j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }

//         for(int i=n; i>=1; i--){
//             for(int j=1; j<=i; j++){
//                 System.out.print("* ");
//             }
//             for(int j=1; j<=2*(n-i); j++){
//                 System.out.print("  ");
//             }
//             for(int j=1; j<=i; j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }


//Solid Rhombus
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=n-i; j++){
//                 System.out.print("  ");
//             }
//             for(int j=1; j<=n; j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }

//Hollow Rhombus
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("rows n:");
//         int n = sc.nextInt();

//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=n-i; j++){
//                 System.out.print("  ");
//             }
//             for(int j=1; j<=n; j++){
//                 if(i==1||i==n||j==1||j==n){
//                     System.out.print("* ");
//                 }else{
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }



//Diamond Pattern
// import java.util.*;

// public class Practice{
//     public static void printPattern(int nRows, int nCol){
//         //upper Half
//         for(int i=1; i<=nRows; i++){
//             //space
//             for(int j=1; j<=nCol-i; j++){
//                 System.out.print("  ");
//             }
//             //Stars
//             for(int j=1; j<=(2*i)-1; j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//         //Lower Half
//         for(int i=nRows; i>=1; i--){
//             //Space
//             for(int j=1; j<=nCol-i; j++){
//                 System.out.print("  ");
//             }
//             //Stars
//             for(int j=1; j<=(2*i)-1; j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
//     public static void main (String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter rows:");
//         int rows =sc.nextInt();
//         System.out.print("Enter col:");
//         int col = sc.nextInt();
        
//         printPattern(rows, col);
//     }
// }