// //                    Object Oriented Programming
// import java.util.*;

// public class OOPs{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         //created a Pen (class) object named p1
//         Pen p1 = new Pen(); // Pen() is called Constructor

//         System.out.print("Enter colour:");
//         p1.colour = sc.nextLine();
//         //p1.colour = "Mid Night";
//         //p1.setColour("Space Grey");
//         System.out.println("Colour is:"+p1.colour);

//         System.out.print("Enter Tipsize:");
//         p1.tip = sc.nextInt();
//         //p1.setTip(10);
//         //p1.tip = 5;
//         System.out.println("Tip size is:"+p1.tip);
//     }
// }
// class Pen{
//     String colour;
//     int tip;

//     void setColour(String newColour){
//         colour = newColour;
//     }
//     void setTip (int tipsize){
//         tip = tipsize;
//     }
// }

// class Student{
//     String name;
//     int age;
//     float cgpa;

//     void name(String newName){
//         name = newName;
//     }
//     void age(int new_age){
//         age =new_age;
//     }    
// }




// // Access modifier or Specifiers
// import java.util.*;

// public class OOPs{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         BankAccount myAcc = new BankAccount();
//         System.out.print("Enter Username:");
//         myAcc.username = sc.nextLine();
//         System.out.println("Username is:"+myAcc.username);

//         //myAcc.password = "abcd"; // gives error as private access modifier
//         myAcc.setPassword("Samir@811");

//     }
// }

// class BankAccount{
//     public String username;
//     private String password;
//     protected void setPassword(String pwd){
//         password = pwd;
//     }

// }



// // Getters and Setters
// public class OOPs{
//     public static void main(String args[]){
//         // created pen class object p1
//         Pen p1 = new Pen();

//         p1.setColor("Space Grey");
//         System.out.println("color is:"+p1.getColor());

//         p1.setTip(5);
//         System.out.println("tip is:"+p1.getTip());

//         p1.setColor("Starlight");
//         System.out.println("new Color is:"+p1.getColor());

//         BankAccount myAcc = new BankAccount();
//         myAcc.Username = "Samir Chauhan";
//         System.out.println("Name is :"+myAcc.Username);
//         myAcc.setPassword("Samir@811");
//         System.out.println("Pwd is:"+myAcc.getPwd());
//     }
// }
// class Pen{
//     //this - keyword used to access current object
//     private String color;
//     private int tip;
//     //Getters - used to return the value
//     String getColor(){
//         return this.color;
//     }
//     int getTip(){
//         return this.tip;
//     }
//     //Setters - to modify the value
//     void setColor(String newColor){
//         this.color = newColor;
//     }
//     void setTip(int newTip){
//         this.tip = newTip;
//     }
// }
// class BankAccount{
//     String Username;
//     private String Password;
    
//     String getPwd(){
//         return this.Password;
//     }
//     void setPassword(String pwd){
//         this.Password = pwd;
//     }

// }



// //Constructors 
// public class OOPs{
//     public static void main(String args[]){
//         // initialised constructors
//         Student s2 = new Student();
        
//         Student s1 = new Student("Samir");
//         System.out.println("Name is :"+s1.name);
        
//         Student s3 = new Student(20);
//         System.out.println("Age is :"+s3.age);
        
//         // Student s4 = new Student("Sashank",21);(Not Possible)
        
//     }
// }
// class Student{
//     //when we do not define constuctor by itself ,java makes a default constructor ,but in that we can't do any initialization.
//     String name;
//     int age;
//     // this is called constructor overloading and it is a ex. of Polymorphism
//     // non-Parameterized cons
//     Student(){
//         System.out.println("Student Details!");
//     }
//     //Parameterized cons
//     Student(String name){
//         this.name = name;
//     }
//     Student(int age){
//         this.age = age;
//     }   
// }



// //Copy Constructor
// public class OOPs{
//     public static void main(String args[]){
//         Student s1 = new Student();
//         s1.name = "Samir";
//         s1.age = 20;
//         s1.pwd = "Samir@811";
//         s1.marks[0] = 100;
//         s1.marks[1] = 99;
//         s1.marks[2] = 98;

//         Student s2 = new Student(s1); //copy
//         s2.pwd = "Sashank@811";
//         s1.marks[2] = 88;
//         // here changes should not occur,as we are below copy statement,but changes occur as arrays are passed by refernce
//         //output
//         System.out.print("marks are:");
//         for(int i=0; i<3; i++){
//             System.out.print(s2.marks[i]+" ");
//         }
//         System.out.println();
//         System.out.println("Name :"+s2.name);
//         System.out.println("Age is:"+s2.age);
//         System.out.println("Pwd is:"+s2.pwd);
//     }
// }
// class Student{
//     String name;
//     int age;
//     String pwd;
//     int marks[] = new int[3];
    
//     // copy constructor 
//     Student(Student s1){
//         marks = new int[3];
//         this.name = s1.name;
//         this.age = s1.age;
//         this.marks = s1.marks;
//     }
//     Student(){
//         marks = new int[3];
//         System.out.println("Student details->");
//     }
// }




//Shallow copy v/s Deep copy
// public class OOPs{
//     public static void main(String args[]){
//         Student s1 = new Student();
//         s1.name = "Samir";
//         s1.age = 20;
//         s1.marks[0] = 100;
//         s1.marks[1] = 99;
//         s1.marks[2] = 88;

//         Student s2 = new Student(s1);
//         s1.marks[2] = 89;
//         System.out.print("Marks are:");
//         for(int i=0; i<3; i++){
//             System.out.print(s2.marks[i]+" ");
//         }
//         System.out.println();

//     }
// }
// class Student{
//     String name;
//     int age;
//     int marks[] = new int[3];

//     Student(){
//         marks = new int[3];
//         System.out.println("Student details->");
//     }
//     // //Shallow copy
//     // Student(Student s1){
//     //     marks = new int[3];
//     //     this.name = s1.name;
//     //     this.age  = s1.age;
//     //     this.marks = s1.marks;
//     // }

//     //Deep Copy
//     Student(Student s1){
//         marks = new int[3];
//         this.name = s1.name;
//         this.age = s1.age;
//         for(int i=0; i<marks.length; i++){
//             this.marks[i] = s1.marks[i];
//         }
//     }

// }



//Inheritance

//Single level Inheritance
// public class Practice{
//     public static void main(String args[]){
//         Fish shark = new Fish();
//         shark.eat();
//     }
// }
// //Base class
// class Animal{
//     String skinColor;
//     void eat(){
//         System.out.println("eats!");
//     }
//     void Breathes(){
//         System.out.println("Breathes");
//     }
// }

// // Derived class / Sub class
// class Fish extends Animal{
//     int fins;
// }


// // //Multi level Inheritance
// public class OOPs{
//     public static void main(String args[]){
//         Dogs d1 = new Dogs();
//         d1.eat();
//         d1.color = "Black";
//         System.out.println(d1.color);
//     }
// }
// class Animal{
//     String color;
//     void eat(){
//         System.out.println("eats");
//     }
//     void Breathes(){
//         System.out.println("breathes");
//     }
// }
// class Mammal extends Animal{
//     int legs;
// }
// class Dogs extends Mammal{
//     String breed;
// }



// //Hierarchial Inheritance
// public class Practice{
//     public static void main(String args[]){
//         Mammal human = new Mammal();
//         human.eats();
        
//     }
// }
// //Base class
// class Animal{
//     String SkinColor;
//     void eats(){
//         System.out.println("eats");
//     }
//     void breathe(){
//         System.out.println("Breathes");
//     }
// }
// //derived class 1
// class Fish extends Animal{
//     void swim(){
//         System.out.println("Swims");
//     }
// }
// //Derived class 2
// class Bird extends Animal{
//     void fly(){
//         System.out.println("Flies");
//     }
// }
// //Derived Class 3
// class Mammal extends Animal{
//     void walks(){
//         System.out.println("Walks");
//     }
// }




// //Hybrid Inheritance
// public class Practice{
//     public static void main(String args[]){
//         Peacock p1 = new Peacock();
//         p1.personality();
//         p1.eats();
//         p1.fly();
//         p1.SkinColor = "Colourful";
//         System.out.println(p1.SkinColor);
//     }
// }
// //Base class
// class Animal{
//     String SkinColor;
//     void eats(){
//         System.out.println("eats");
//     }
//     void breathe(){
//         System.out.println("Breathes");
//     }
// }
// //derived class 1
// class Fish extends Animal{
//     void swim(){
//         System.out.println("Swims");
//     }
// }
// //Derived class 2
// class Bird extends Animal{
//     void fly(){
//         System.out.println("Flies");
//     }
// }
// //Derived class 3
// class Peacock extends Bird{
//     void personality(){
//         System.out.println("National Bird");
//     }
// }



//Polymorphism

// Compile-time polymorphism

// public class Practice{
//     public static void main(String args[]){
//         Calculator myCal = new Calculator();
        
//         System.out.println("Sum is:"+myCal.sum(5,3));
//         System.out.println("Sum is:"+myCal.sum(5.19f,3.25f));
//         System.out.println("Sum is:"+myCal.sum(5,3,8));
        
//     }
// }
// class Calculator{
//     int sum(int a , int b){
//         return a + b;
//     }
//     float sum(float a, float b){
//         return a + b;
//     }
//     int sum (int a, int b, int c){
//         return a + b+ c;
//     }
// }



//Runtime- polymorphism
// public class Practice{
//     public static void main(String args[]){
//         Deer d = new Deer();
//         d.eat();
//     }
// }
// class Animal{
//     void eat(){
//         System.out.println("Eats anything");
//     }
// }
// class Deer extends Animal{
//     void eat(){
//         System.out.println("Eats grass");
//     }
//}



//Packages in Java
// to create a package
// // File: MyPackage/MyClass.java
// package MyPackage;

// public class MyClass {
//     public void displayMessage() {
//         System.out.println("Hello from MyPackage!");
//     }
// }

//to use a package
// File: Main.java
// import MyPackage.MyClass;

// public class Main {
//     public static void main(String[] args) {
//         MyClass obj = new MyClass();
//         obj.displayMessage();
//     }
// }



//Abstraction
//Abstract classes
// public class OOPs{
//     public static void main(String args[]){
//         Dog d = new Dog();
//         d.sound();
//         d.eat();

//         Lion l = new Lion();
//         l.eat();
//         l.sound();
//     }
// }
// abstract class Animal{
//     //gives idea
//     abstract void sound(); //abstract method 

//     void eat(){  // non-abstract method
//         System.out.println("Eats");
//     }
// }

// class Dog extends Animal{
//     //it is necessary to implement a abstract method in subclass
//     void sound(){
//         System.out.println("Barks");
//     }
// }
// class Lion extends Animal{
//     //implemented idea
//     void sound(){
//         System.out.println("Roars");
//     }
// }



// // to initialze an variable of class in sub classes using constructor
// public class Practice{
//      public static void main(String args[]){
//           Horse h = new Horse();
//           h.eat();
//           h.walks();
//           System.out.println(h.color);
          
//           Chicken c = new Chicken();
//           c.eat();
//           c.walks();
//      }
// }
// abstract class Animal{
//      String color;
//      Animal(){
//           color = "Brown";
//      }
//      void eat(){
//           System.out.println("Eats");
//      }
//      abstract void walks();
// }
// class Horse extends Animal{
//      void setColor(){
//           color = "Dark Brown";
//      }
//      void walks(){
//           System.out.println("walks on 4 legs");
//      }
// }
// class Chicken extends Animal{
//      void setColor(){
//           color = "Yellow";
//      }
//      void walks(){
//           System.out.println("Walks on 2 legs");
//      }
// }



//Constructor hierarchy
// public class Practice{
//      public static void main (String args[]){
//           Mustang m = new Mustang();
//      }
// }
// class Animal{
//      Animal(){
//           System.out.println("Animal Constructor called");
//      }
// }
// class Horse extends Animal{
//      Horse(){
//           System.out.println("Horse constructor called");
//      }
// }
// class Mustang extends Horse{
//      Mustang(){
//           System.out.println("Mustang constructor called");
//      }
// } 




// INTERFACES
// public class Practice{
//      public static void main (String args[]){
//           King k = new King();
//           k.moves();
//           System.out.println(k.PlayerName);

//           Queen q = new Queen();
//           q.moves(); 

//      }
// }
// interface ChessPlayer{
//      // variables in interface are final,public,static
//      String PlayerName = "Samir";
//      // methods are by default public & abstract
//      void moves();
// }
// class King implements ChessPlayer{
//      public void moves(){
//           System.out.println("moves(up,down,left,right)&diagonally (by 1 place)");
//      }
// }
// class Queen implements ChessPlayer{
//      public void moves(){
//           System.out.println("Moves (up,down ,left, right)& diagonally in all directions");
//      }
// }
// class Rook implements ChessPlayer{
//      public void moves(){
//           System.out.println("moves(up,down ,left, right)");
//      }
// }
// class Bishop implements ChessPlayer{
//      public void moves(){
//           System.out.println("moves (diagonally)");
//      }
// }
// class Knight implements ChessPlayer{
//      public void moves(){
//           System.out.println("moves (at L position)in all directions");
//      }
// }
// class Pawn implements ChessPlayer{
//      public void moves(){
//           System.out.println("moves(1 step)in front and diagonally");
//      }
// }



//Multiple Inheritance using Interfaces
// public class OOPs{
//      public static void main(String args[]){
//           Bear b = new Bear();
//           b.grass();
//           b.meat();
//      }
// }
// interface Herbivore{
//      void grass();
// }
// interface Carnivore{
//      void meat();
// }
// class Bear implements Herbivore,Carnivore{
//      public void grass(){
//           System.out.println("Eats grass");
//      }
//      public void meat(){
//           System.out.println("Eats meat");
//      }
// }



//Static keyword
//public class Practice{
     //      public static void main(String args[]){
     //           //Student.SchoolName = "Prelude";
     //           Student s1 = new Student();
     //           s1.SchoolName = "Prelude";
     //           System.out.println("School name is:"+s1.SchoolName);
     //           System.out.println("Percentage is:"+s1.percentage(50, 96, 94));
     
     //           Student s2 = new Student();
     //           System.out.println("Percentage is:"+s2.percentage(88, 94, 95));
     //           System.out.println(s2.SchoolName);
     //      }
     // }
     // class Student{
     //      String name;
     //      int roll;
     //      //static variable
     //      static String SchoolName;
     
     //      //static method
     //      static int percentage(int math, int phy, int chem){
     //           return (math +phy +chem)/3;
     //      }
     
     //      void setName(String name){
     //           this.name = name;
     //      }
     //      String getName(){
     //           return this.name;
     //      }
     // }

     


//Super keyword in java is used to refer immediate parent class metods,variables and constructor
//public class Practice{
     //      public static void main(String args[]){
     //           Horse h = new Horse();
     //           System.out.println(h.color);
     //      }
     // }
     // class Animal{
     //      String color; 
     //      public static void eats(){
     //           System.out.println("Eats");
     //      }
     //      Animal(){
     //           System.out.println("Animal constructor called!");
     //      }
     // }
     // class Horse extends Animal{
     //      Horse(){
     //           super.eats();// refers parent class method
     //           //super.color = "Brown"; // refers parent class properties
     //           //super(); //refers immediate Parent class constructor
     //           System.out.println("Horse constructor called!");
     //      }
     // }



//Accessing Parent Class Variables   
//public class Practice{
     //      public static void main(String args[]){
     //           Child c = new Child();
     //           c.displayNames();
     //      }
     // }
     // class Parent{
     //      String name = "Parent";
     // }
     // class Child extends Parent{
     //      String name = "Child";
     //      void displayNames(){
     //           System.out.println("Child name:"+name);
     //           System.out.println("Parent name:"+super.name);
     //      }
     // }


//Calling Parent Class Methods
//public class Practice{
     //      public static void main(String args[]){
     //           Child c = new Child();
     //           c.show();
     //           c.display();
     //      }
     // }
     // class Parent{
     //      void display(){
     //           System.out.println("Display from Parent class");
     //      }
     // }
     // class Child extends Parent{
     //      void display(){
     //           System.out.println("display from child class");
     //      }
     //       void show(){
     //           super.display();
     //      }
     // }     


//invoke Parent class Constructor
// public class OOPs{
//      public static void main(String args[]){
//           Child c = new Child();
//      }
// }     
// class Parent{
//      Parent(){
//           System.out.println("Parent constructor called!");
//      }
// }
// class Child extends Parent{
//      Child(){
//           super();
//           System.out.println("Child constructor called!");
//      }
// }


//basic concept
// public class Practice{
//      public static void main(String args[]){   
//           Person s = new Student(); //can access only Parent's properties
//           Student s1 = new Student(); //can access both Parent's and Child properties
//           Person p = new Person(); // can access only Parent's properties
          
//      }
// }
// class Person{
//      String name;
//      int age;
// }
// class Student extends Person{
//      String SchoolName;
//      int RollNo;
// }


// public class Practice{
//      public static void main(String args[]){
//           Vehicle v = new Vehicle();
//           v.print();
//           Vehicle v1 = new Car();
//           v1.print(); //fnx overriding happens
//      }
// }
// class Vehicle{
//      void print(){
//           System.out.println("Base Class (Vehicle)");
//      }
// }
// class Car extends Vehicle{
//      void print(){
//           System.out.println("Derived class (Car)");
//      }
// }


//Practice Question
//Print the sum,difference and product of two complexnumbersbycreatingaclassnamed'Complex'withseparatemethodsforeachoperationwhoserealandimaginaryparts are entered by the user.
//import java.util.*;
// public class Practice{
//      public static void main(String args[]){
//           Scanner sc = new Scanner (System.in);
//           int a1, a2, b1, b2;
//           System.out.println("Complex 1->");
//           System.out.print("Enter a1:");
//           a1 = sc.nextInt();
//           System.out.print("Enter b1:");
//           b1 = sc.nextInt();
//           System.out.println("Complex 2->");
//           System.out.print("Enter a2:");
//           a2 = sc.nextInt();
//           System.out.print("Enter b2:");
//           b2 = sc.nextInt();
//           Complex c = new Complex();
//           c.Sum(a1, a2, b1, b2);
//           c.Difference(a1, a2, b1, b2);
//           c.Product(a1, a2, b1, b2);
//      }
// }
// class Complex{
//      void Sum(int a1, int a2, int b1, int b2){
//           int real = a1 + a2;
//           int imaginary = b1 + b2;
//           System.out.println("Sum is:("+real+")+i("+imaginary+")");
//      }
//      void Difference(int a1, int a2, int b1, int b2){
//           int real = a1 - a2;
//           int imaginary = b1 - b2;
//           System.out.println("Difference is:("+real+")+i("+imaginary+")");
//      }
//      void Product(int a1, int a2, int b1, int b2){
//           System.out.println("Product is:("+((a1*a2)-(b1*b2))+")+i("+((a1*b2)+(b2*a1))+")");
//      }
// }