// public class Function{
//     public static void printHW(){
//         for(int i=1; i<=3; i++){
//             System.out.println("Hello World");
//         }
//         return;
//     }
//     public static void main(String args[]){
//         printHW();//Function call
//     }
// }



//Sum of 2 numbers

// import java.util.*;

// public class Practice{
//     public static int calSum(int num1, int num2){//parameters
//         return num1 +num2;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a:");
//         int a = sc.nextInt();

//         System.out.print("Enter b:");
//         int b = sc.nextInt();

//         System.out.print("Sum is:"+calSum(a,b));//arguments
//     }
// }

//Call by value--Swapping 2 numbers
// import java.util.*;

// public class Practice{
//     //Function define
//     public static void swapNum(int num1, int num2){
//         int temp= num1;
//         num1 = num2;
//         num2 = temp;
//         System.out.println("After swapping");
//         System.out.println("a is:"+num1);
//         System.out.println("b is:"+num2);
//     }
    

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a:");
//         int a = sc.nextInt();

//         System.out.print("Enter b:");
//         int b = sc.nextInt();

//         swapNum(a, b);//Function call
        
//     }
// }


//Find product of a and b
// import java.util.*;

// public class Practice{
//     //Function define
//     public static int calProduct(int num1, int num2){
//         int product = num1*num2;
//         return product;
//     }
   
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a:");
//         int a = sc.nextInt();

//         System.out.print("Enter b:");
//         int b = sc.nextInt();

//         System.out.print("Product of a and b is:"+calProduct(a,b));
//     }
// }



//Find Factorial
// import java.util.*;

// public class Practice{
//     //Function define
//     public static int calFact(int n){
//         int fact=1;
//         for(int i=1; i<=n; i++){
//             fact = fact*i;
//         }
//         return fact;
//     }
    
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter n:");
//         int n= sc.nextInt();

//         System.out.print("Factorial is:"+calFact(n));

//     }
// }


//Find Binomial Coefficient
// import java.util.*;

// public class Practice{
//     //Function define
//     public static void calBinomial(int n,int r){
//         //factorial n
//         int factN = 1;
//         for(int i=1; i<=n; i++){
//             factN = factN*i;
//         }
//         System.out.print("Factorial n:"+factN);
//         System.out.println();

//         //factorial r
//         int factR = 1;
//         for(int i=1; i<=r; i++){
//             factR = factR*i;
//         }
//         System.out.print("Factorial r:"+factR);
//         System.out.println();
//         //factorial n-r
//         int d =n-r;
//         int factD =1;
//         for(int i=1; i<=d; i++){
//             factD = factD*i;
//         }
//         System.out.print("Factorial n-r:"+factD);
//         System.out.println();

//         //binomial
//         int binomial =(factN)/(factR*factD);
//         System.out.print("binomial is:"+binomial);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter n:");
//         int n = sc.nextInt();

//         System.out.print("Enter r:");
//         int r = sc.nextInt();

//         calBinomial(n, r);


//     }
// }

//                        or
// import java.util.*;

// public class Function{
//     //Function for Factorial
//     public static int calFact(int n){
//         int fact = 1;
//         for(int i=1; i<=n; i++){
//             fact = fact*i;
//         }
//         return fact;
//     }
//     public static int calBinomial(int n, int r){
//         int factN = calFact(n);
//         int factR = calFact(r);
//         int factD = calFact(n-r);

//         int binomial = (factN)/(factR*factD);
//         return binomial;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter n:");
//         int n = sc.nextInt();

//         System.out.print("Enter r:");
//         int r = sc.nextInt();

//         int binomial = calBinomial(n, r);
//         System.out.print("Binomial is:"+binomial);

//     }
// }



//Function overloading by no . of parameters

// import java.util.*;

// public class Practice{
    
//     public static int calSum(int a, int b){
//         return a+b;
//     }
//     public static int calSum(int a, int b, int c){
//         return a+b+c;
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter a:");
//         int a = sc.nextInt();

//         System.out.print("Enter b:");
//         int b = sc.nextInt();

//         System.out.print("Enter c:");
//         int c = sc.nextInt();

//         System.out.println(calSum(a,b));
//         System.out.println(calSum(a,b,c));


//     }
// }


//Function overloading by data types
// import java.util.*;

// public class Practice{
    
//     public static int calSum(int a, int b){
//         return a+b;
//     }
//     public static float calSum(float a, float b){
//         return a+b;
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.println(calSum(8,5));
//         System.out.println(calSum(3.14f,5.54f));


//     }
// }


//to check that the no. is Prime or not
// import java.util.*;

// public class Practice{
//     //Function define
//     public static void checkPrime(int n){
//         for(int i=2; i<=Math.sqrt(n) ; i++){
//             if(n % i ==0){
//                 System.out.println("Not Prime");
//                 break;
//             }else{
//                 System.out.println("Prime!");
//                 break;
//             }
//         }

//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter n:");
//         int n = sc.nextInt();
        
//         checkPrime(n);

//     }
// } 
//                           OR
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter n:");
//         int n = sc.nextInt();

//         boolean isPrime = true;
//         if(n==0||n==1){
//             System.out.println("Neither prime nor composite");
//         }else{
//             for(int i=2; i<=Math.sqrt(n); i++){
//                 if(n % i ==0){
//                     isPrime =false;
//                 }else{
//                     isPrime = true;
//                 }
//         }

//             if(isPrime){
//                 System.out.println(n+" is Prime!");
//             }else{
//                 System.out.println("Composite");
//             }
//         } 
//     }
// }
// Check prime best approach
// public static boolean isPrime(int n){
//         if (n <= 1)
//             return false;
//         if (n == 2)
//             return true;
//         if (n % 2 == 0)
//             return false;

//         for (int i = 3; i <= Math.sqrt(n); i += 2) {
//             if (n % i == 0)
//                 return false;
//         }
//         return true;
//     }


//Print all Prime no. in a Range 

// import java.util.*;

// public class Practice{
//     // Function to check if a number is prime
//     public static boolean checkPrime(int num){
//         if(num<=1){
//             return false; // 0 and 1 are not prime
//         }
//         boolean isPrime = true;
//         for(int i=2; i<=num-1; i++){
//             if(num % i ==0){
//                 return false;
//             }
//         }
//         return true;
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter start range:");
//         int start = sc.nextInt();

//         System.out.print("Enter end range:");
//         int end = sc.nextInt();

//         System.out.print("Prime no. between "+start+"and"+ end+": ");

//         for(int i=start; i<=end; i++){
//             if(checkPrime(i)){
//                 System.out.print(i+" ");
//             }
//         }
//     }
// }



//Binary to decimal code
// import java .util.*;

// public class Function{
//     //Function define
//     public static void binTodec(int binN){
//         int pow= 0;
//         int dec= 0;
//         int Mynum = binN;

//         while(binN >0){
//             int lastDigit = binN % 10;
//             dec = dec + lastDigit * (int)Math.pow(2,pow);
//             pow++;
//             binN = binN/10;
//         }
//         System.out.print("Decimal of binary no.("+Mynum+") is: "+dec);
//     }

//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter binary no:");
//         int binN = sc.nextInt();

//         binTodec(binN);//Function call

//     }
// }


//Decimal to Binary
// import java.util.*;

// public class Function{
//     //Function define
//     public static void decTobin(int dec){
//         int pow = 0;
//         int bin = 0;
//         int myDec = dec;
//         while(dec >0){
//             int rem = dec % 2;
//             bin = bin + rem * (int)Math.pow(10,pow);
//             pow++;
//             dec = dec/2;
//         }
//         System.out.print("Binary of decimal no("+myDec+") is:"+bin);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter decimal no:");
//         int dec = sc.nextInt();

//         decTobin(dec);//Function call

//     }
// }

// Decimal to hexadecimal
// import java.util.*;
// public class Practice{
//      public static String base16(int num){
//           if(num==0){
//                return "0";
//           }
//           char arr[] = "0123456789ABCDEF".toCharArray();
//           StringBuilder b16 = new StringBuilder("");
//           while(num > 0){
//                int rem = num%16;
//                b16.append(arr[rem]);
//                num = num/16;
//           }
//           return b16.reverse().toString();
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner(System.in);
//           int num = sc.nextInt();
//           String ans = base16(num);
//           System.out.println(ans);
//      }
// }

//decimal to base 36
// import java.util.*;
// public class Practice{
//      public static String base36(int num){
//           if(num==0){
//                return "0";
//           }
//           char arr[] = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
//           StringBuilder b36 = new StringBuilder("");
//           while(num > 0){
//                int rem = num%36;
//                b36.append(arr[rem]);
//                num = num/36;
//           }
//           return b36.reverse().toString();
//      }
//      public static void main(String args[]){
//           Scanner sc = new Scanner(System.in);
//           int num = sc.nextInt();
//           String ans = base36(num);
//           System.out.println(ans);
//      }
// }

// Write a method named is Even that accepts an int argument.
//The method  should return true if the argument is even,or false otherwise.
//Also write a program to test your method
// import java.util.*;

// public class Practice{  
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter n:");
//         int n = sc.nextInt();

//         if(isEven(n)){ //Function call
//             System.out.print("true");
//         }else{
//             System.out.print("false");
//         }
//     }
//     //Function define
//     public static boolean isEven(int num){
//         if(num % 2 ==0){
//             return true;
//         }else{
//             return false;
//         }
//     }
// }



//Write a Java program to check if a number is a palindrome in Java?
// import java.util.*;

// public class Practice{ 
//     public static int checkPalindrome(int n){
//         int rev =0;
//         while(n > 0){
//             int lastDigit = n % 10;
//             rev = (rev * 10)+ lastDigit;
//             n = n / 10;
//         }
//         return rev;
//     } 
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter n:");
//         int n = sc.nextInt();
        
//         int rev = checkPalindrome(n);
//         if (rev == n){
//             System.out.println("Palindrome!");
//         }else{
//             System.out.println("Not a Palindrome!");
//         }
//     }
// }


//Maths methods library
// import java.util.*;

// public class Practice{ 
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in); 
//         System.out.print("Enter angle:");
//         int angle = sc.nextInt();
        
//         // Trignometric Functions
//         double radian = Math.toRadians(angle);   
//         System.out.println("Sin("+angle+") = "+Math.sin(radian));
//         System.out.println("Cos("+angle+") = "+Math.cos(radian));
//         System.out.println("Tan("+angle+") = "+Math.tan(radian));
        
//         //Logarithmic and exponential
//         System.out.print("Enter num:");
//         int num = sc.nextInt();

//         System.out.println("Log of ("+num+") is:"+Math.log(num));
//         System.out.println("Log base 10 of ("+num+") is:"+Math.log(num));
//         System.out.println("exp of ("+num+") is:"+Math.exp(num));

        
//     }
// }

//Write a Java method to compute the sum of the digits in an integer.
// import java.util.*;

// public class Practice{
//     public static int digitSum(int n){
//         int sum = 0;
//         while(n > 0){
//             int lastDigit = n % 10;
//             sum = sum + lastDigit;
//             n = n / 10;
//         }
//         return sum;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter n:");
//         int n = sc. nextInt();
//         //Function call
//         System.out.println("Sum of digits of no.("+n+") is:"+ digitSum(n));

//     }
// }















