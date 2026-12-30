// //                          STRING
// //Method to declare String
// import java.util.*;

// public class Strings{
//     public static void main(String args[]){ 
//         Scanner sc = new Scanner(System.in);
//         char arr[] = {'a','b','c','d'};

//         //declaring String
//         String str = "Samir";
//         String str1 = new String("Chauhan");
        
//         //String are IMMUTABLE
//     }
// }




// //Input and Putput String
// import java.util.*;

// public class StringLec{
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter String:");
//         String name = sc.nextLine();
//         System.out.println("Name is: "+name);
//         //sc.next-> only takes words ,and sc.nextLine takes whole line
        
//     }
// }



//String Length and Concatenation
// import java.util.*;

// public class Practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         //String Length
//         String str = new String("Samir");
//         System.out.println("length is:"+str.length());

//         //Concatenation
//         //joining of 2,3 single string to form a single String is concatenation
//         String FirstName = "Samir";
//         String LastName = "Chauhan";
//         String FullName = FirstName+" "+LastName;
//         System.out.println("Name is:"+FullName);
        
//     }
// }



// //check if a string is a Palindrome
// import java.util.*;

// public class Practice{
//     public static boolean isPalindrome(String str){
//         for(int i=0; i<str.length()/2; i++){
//             if(str.charAt(i) != str.charAt(str.length()-1-i)){
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter String:");
//         String str = sc.nextLine();

//         System.out.print("String is:");
//         for(int i=0; i<str.length(); i++){
//             System.out.print(str.charAt(i));
//         }
//         System.out.println();

//         isPalindrome(str);//Function call
//         if(isPalindrome(str)){
//             System.out.println("Palindrome!");
//         }else{
//             System.out.println("Not a Palindrome");
//         }
//     }
// }



// // Shortest Path to reach Destination
// import java.util.*;

// public class Practice{
//     public static void Coardinates(String str){
//         int x =0;
//         int y =0;
//         for(int i=0; i<str.length(); i++){
//             if(str.charAt(i)=='N'){ //North
//                 y++;
//             }else if(str.charAt(i)=='S'){ //South
//                 y--;
//             }else if(str.charAt(i)=='E'){ //East
//                 x++;
//             }else if(str.charAt(i)=='W'){ //West
//                 x--;
//             }
//         }
//         System.out.println("Destination coardinate is:("+x+","+y+")");
//         int Nx = (int)Math.pow(x,2);
//         int Ny = (int)Math.pow(y,2);
//         int Sum = Nx + Ny;
//         int Path = (int)Math.sqrt(Sum);
//         System.out.println("Shortest path is:"+Path);
//     }
    
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter Path:");
//         String str = sc.nextLine();

//         System.out.print("Path is:");
//         for(int i=0; i<str.length(); i++){
//             System.out.print(str.charAt(i));
//         }
//         System.out.println();

//         Coardinates(str);
//     }       
// }



// // String function - compare (x.equals(y))returns true when equal
// import java.util.*;

// public class Practice{
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         String s1 = "Samir";
//         String s2 = "Samir";
//         String s3 = new String("Samir");

//         if(s1 == s2){
//             System.out.println("String are Equal!");
//         }else{
//             System.out.println("String are not Equal!");
//         }
//         if(s1 == s3){
//             System.out.println("String are Equal!");
//         }else{
//             System.out.println("String are not Equal!");
//         }

//         if(s1.equals(s3)){
//             System.out.println("String are Equal!");
//         }else{
//             System.out.println("String are not Equal!");
//      
//   }
//     }       
// }



// //Sub String Function
// import java.util.*;

// public class Practice{
//     public static String SubString(String str, int si, int ei){
//         String substr =""; //empty string
//         for(int i=si; i<ei; i++){
//             substr += str.charAt(i);
//         }
//         return substr;
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         System.out.print("Enter String:");
//         String str = sc.nextLine();

//         System.out.print("String is:");
//         for(int i=0; i<str.length(); i++){
//             System.out.print(str.charAt(i));
//         }
//         System.out.println();

//         System.out.print("Enter si:");
//         int si = sc.nextInt();

//         System.out.print("Enter ei:");
//         int ei = sc.nextInt();
        
//         // System.out.println("SubString is:"+SubString(str, si, ei));
     
//         System.out.println("Substring is:"+str.substring(si,ei)); // inbuilt substring function
//     }       
// }




// Print the largest string
// import java.util.*;

// public class Practice{
//     public static void Largest(String str){
        
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);

//         String fruit[]= {"Mango","banana","Apple"};
        
//         String largest = fruit[0];
//         for(int i=1; i<fruit.length; i++){
//             if(largest.compareToIgnoreCase(fruit[i]) < 0){
//                 largest = fruit[i];
//             }
//         }
//         System.out.println("Largest string is:"+largest);
//     }
// }



//String Builder
// import java.util.*;

// public class Practice{
        
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);
//         // here TC-O(26*string length) in worst case O(n^2);
//         String str = "Tony";
//         for(char ch ='a' ; ch<='z'; ch++){
//             str += ch;
//         }
//         System.out.println("String is:"+str);

//         // declaring string builder,here TC-O(26)
//         StringBuilder sb = new StringBuilder("");
//         for(char ch='a'; ch<='z'; ch++){
//             sb.append(ch);
//         }
//         System.out.println("String is:"+sb);
//         System.out.println("Length is:"+sb.length());
//         System.out.println("String:"+sb.toString());

//     }
// }



//convert  each first letter of each word to uppercase
// import java.util.*;

// public class Practice{
//     public static String Uppercase(String str){
//         StringBuilder sb = new StringBuilder("");
//         char ch = Character.toUpperCase(str.charAt(0));
//         sb.append(ch);
//         for(int i=1; i<str.length(); i++){
//             if(str.charAt(i)==' '&& i<str.length()-1){
//                 sb.append(str.charAt(i));
//                 i++;
//                 char upper = Character.toUpperCase(str.charAt(i));
//                 sb.append(upper);
//             }else{
//                 sb.append(str.charAt(i));
//             }
//         }
//         return sb.toString();
//     }
        
//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);
        
//         System.out.print("Enter String:");
//         String str = sc.nextLine();

//         System.out.println("String is:"+Uppercase(str));
        
//     }
// } 




// //how  to convert string to upercase or lowercase
// import java.util.*;

// public class StringLec{
//     public static String Lowercase(String str){
//         // StringBuilder sb = new StringBuilder("");
//         // for(int i=0; i<str.length(); i++){
//         //     sb.append(Character.toLowerCase(str.charAt(i)));
//         // }
//         //return sb.toString();
//         return str.toLowerCase();
//     }
//     public static String Uppercase(String str){
//         // StringBuilder sb = new StringBuilder("");
//         // for(int i=0; i<str.length(); i++){
//         //     sb.append(Character.toUpperCase(str.charAt(i)));
//         // }
//         // return sb.toString();
//         return str.toUpperCase();
//     }


//     public static void main(String args[]){
//         Scanner sc = new Scanner (System.in);
        
//         System.out.print("Enter String:");
//         String str = sc.nextLine();

//         System.out.println("String is:"+Lowercase(str));
//         System.out.println("String is:"+Uppercase(str));
        
//     }
// }

//Reverse a String
// import java.util.*;

// public class Practice{
//     public static void Reverse(String str){
//         StringBuilder sb = new StringBuilder("");
//         for(int i= str.length()-1; i>=0; i--){
//             sb.append(str.charAt(i));
//         }
//         System.out.println("String is:"+sb);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter String:");
//         String str = sc.nextLine();
         
//         Reverse(str);
//     }
// }



// // Write a program to find highest frequency character in a string
// import java.util.*;

// public class Practice{
//     public static void Frequency(String str){
//         int MaxCount = 0;
//         char MaxrepeatedChar =' ';
        
//         for(int i=0; i<str.length(); i++){
//             int count = 0;
//             for(int j=0; j<str.length(); j++){
//                 if(str.charAt(i)==str.charAt(j)){
//                     count++;
//                 }
//             }
//             if(count>MaxCount){
//                 MaxCount =count;
//                 MaxrepeatedChar = str.charAt(i);
//             }
//         }
//         System.out.println("maximum repeated character in string ("+str+") is ("+MaxrepeatedChar+") of count:"+MaxCount);
//     }
   
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter String:");
//         String str = sc.nextLine();
         
//         Frequency(str);
//     }
// }



// //String Compression
// import java.util.*;

// //public class Practice{
//     public static String Occurence(String str){
//         StringBuilder sb = new StringBuilder("");
//         for(int i=0; i<str.length(); i++){
//             int count =1;
//             char ch = str.charAt(i);
//             while(i<str.length()-1 &&ch==str.charAt(i+1)){
//                 count++;
//                 i++;
//             }
//             sb.append(ch);
//             if(count>1){
//                 sb.append(count);
//             }
//         }
//         return  sb.toString();
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("Enter String:");
//         String str = sc.nextLine();
      
//         System.out.println("String is:"+str);

//         System.out.println("compressed string:"+Occurence(str));
//     }




// //Count how many times lowercase vowel so ccurred in a String entered by the user
// import java.util.*;

// public class Practice{
//     public static int Occurence(String str){
//         int count =0;
//         for(int i=0; i<str.length(); i++){
//             char ch = str.charAt(i);
//             if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
//                 count ++;
//             }
//         }
//         return count;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("Enter String:");
//         String str = sc.nextLine();
      
//         System.out.println("String is:"+str);
     
//         System.out.println("lowercase vowels in string are:"+Occurence(str));   
//     }
// }




//                Anagrams
//If two strings contain the same characters but in a different order,they can be said to be anagrams
// import java.util.*;
// import java.util.Arrays;

// public class Practice{
//     public static void Anagrams(String str1, String str2){
//         String s1 = str1.toLowerCase();
//         String s2 = str2.toLowerCase();

//         // First check - if the lengths are the same
//         if(s1.length()==s2.length()){
//             // convert strings into char array
//             char[] arr1 = s1.toCharArray();
//             char[] arr2 = s2.toCharArray();
            
//             // sort the char array
//             Arrays.sort(arr1);
//             Arrays.sort(arr2);
//             System.out.println(arr1);
//             System.out.println(arr2);
            
//             boolean result = Arrays.equals(arr1,arr2);
//             if(result){
//                 System.out.println("("+str1+") and ("+str2+") are anagrams of each other!");
//             }else{
//                 System.out.println("String are not anagrams");
//             }
//         }else{
//             System.out.println("String are not anagrams");
//         }
//     }
    
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("Enter String 1:");
//         String str1 = sc.nextLine();
//         System.out.print("Enter String 2:");
//         String str2 = sc.nextLine();

//         Anagrams(str1, str2);
//     }
// }

/*
// if we wants to convert String to Strig Array
//Brute Force Approach
int sp = 0;
        for(int i=0; i<title.length(); i++){
            if(title.charAt(i)==' '){
                sp++;
            }
        }
        String arr[] = new String[sp+1];
        int j=0;int k=0;
        for(int i= 0; i<title.length(); i++){
            if(title.charAt(i)==' '){
                arr[k++] = title.substring(j,i);
                j = i+1;
            }else if(i==title.length()-1){
                arr[k++] = title.substring(j,i+1);
            }
        }
// Inbuilt Function
          String text = "I wanna become Man";
          String arr[] = text.toLowerCase().split(" ");

          String strs[] = text.trim().split("\\s++");
          
          to check if char is letter or digit
          Character.isLetter(ch) or Character.isDigit(ch)

          sb.reverse()

          // to remove characters from sb at any index (sb class)
          sb.deleteCharAt(i) 

          //if wants to remove spaces from string
          Removes leading and trailing whitespace (both sides)
          -> str.strip();

          Removes only leading whitespace (from the left/start).
          str.stripLeading();

          Removes only trailing spaces
          str.stripTrailing();

          // dont forget to add f and L while initializing float ant long
          


*/        