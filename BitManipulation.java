//                      Bit Manipulation
// import java.util.*;

// public class BitManipulation{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         System.out.println(5 & 6);
//         System.out.println(5 | 6);
//         System.out.println(5 ^ 6);
//         System.out.println(~5);
//         System.out.println(5<<2);
//         System.out.println(5>>2);
//     }
// }




//check if the no. is odd or even
// import java.util.*;

// public class Practice{
//     public static void OddorEven(int n){
//         int bitmask= 1;
//         if((n & bitmask)== 0){ //LSB is 0 
//             System.out.println("Even no.");
//         }else{
//             System.out.println("Odd no.");
//         }
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter num:");
//         int num = sc.nextInt();

//         OddorEven(num);
//     }
// }




// all operation usin bitwise operator
// import java.util.*;

// public class Practice{
//     public static void OddorEven(int n){
//         int bitmask= 1;
//         if((n & bitmask)== 0){ //LSB is 0 
//             System.out.println("Even no.");
//         }else{
//             System.out.println("Odd no.");
//         }
//     }
//     public static int GetithBit(int n, int i){
//         int bitmask = 1 << i;
//         if((n & bitmask) == 0){
//             return 0; //index is 0
//         }else{
//             return 1; //index is 1
//         }
//     }
//     public static int SetithBit(int num, int i){
//         int bitmask = 1<<i;
//         return num |bitmask;
//     }
//     public static int ClearithBit(int num, int i){
//         int bitmask = ~(1<<i);
//         return num & bitmask;
//     }
//     public static int UpdateithBit(int num, int i, int newBit){
//         // if(newBit==0){
//         //     return num &(~(1<<i));
//         // }else{
//         //     return num | (1<<i);
//         // }
//         //      or
//         num = ClearithBit(num, i);
//         int bitmask = newBit<<i;
//         return num | bitmask;
//     }
//     public static int ClearLastiBits(int num, int i){
//         int bitmask = (~0)<<i;
//         return num & bitmask;
//     }
//     public static int ClearRangeBits(int num, int i, int j){
//         int a = ((~0)<<j+1);
//         int b = (1<<i)-1;
//         int bitmask = a|b;
//         return num & bitmask;
//     }
//         public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter num:");
//         int num = sc.nextInt();

//         System.out.print("Enter index i:");
//         int i = sc.nextInt();
//         System.out.print("Enter index j:");
//         int j = sc.nextInt();

//         // System.out.print("Enter newBit:");
//         // int newBit = sc.nextInt();

//         //OddorEven(num);
//         //System.out.println(GetithBit(num, i));
//         //System.out.println(SetithBit(num, i));
//         //System.out.println(ClearithBit(num, i));
//         //System.out.println(UpdateithBit(num, i, newBit));
//         //System.out.println(ClearLastiBits(num, i));
//         System.out.println(ClearRangeBits(num, i, j));
//     }
// }




// check if a no. is power of 2 or not
// import java.util.*;

// public class Practice{
//     public static void Power(int num){
//         if ((num & num-1)==0){
//             System.out.println("Power of 2!");
//         }else{
//             System.out.println("Not a power of 2!");
//         }
//     }
    
//         public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter num:");
//         int num = sc.nextInt();

//         Power(num);
//     }
// }




// //Count SetBits in a number
// import java.util.*;

// public class Practice{
//     public static int CountBit(int n){
//         int count =0;
//         while(n >0){
//             if((n & 1)==1){
//                 count++;
//             }
//             n = n>>1;
//         }
//         return count;
//     }
    
//         public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter num:");
//         int num = sc.nextInt();

//         System.out.println("Count of 1 is:"+CountBit(num));
       
//     }
// }




// Fast Exponentiation ,It reduces TC from O(n) to O(log n),makes more optimesd way
// import java.util.*;

// public class Practice{
//     public static int FastExpo(int a, int n){
//         int ans =1;
//         while(n>0){
//             if((n & 1)!=0){
//                 ans = ans * a;
//             }
//             a = a * a;
//             n = n >> 1;
//         }
//         return ans;
//     }
//         public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter num:");
//         int num = sc.nextInt();
//         System.out.print("Enter Power:");
//         int power = sc.nextInt();

//         System.out.println(FastExpo(num,power ));
       
//     }
// }

/*

n & n-1 == 0 means its power of two
 */