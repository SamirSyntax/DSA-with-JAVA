package BinaryTrees;

import java.util.*;
public class BinarySearchTree {
     static class Node{
          int data;
          Node left;
          Node right;
          Node(int data){
               this.data = data;
               this.left = null;
               this.right = null;
          }
     }
     static class BSearchTree{
          // search min in BST
          public static int findMin(Node root){
               if(root == null){
                    return -1;
               }
               Node curr = root;
               while(curr.left != null){
                    curr = curr.left;
               }
               return curr.data;
          }
          //search max in BST
          public static int findMax(Node root){
               if(root == null){
                    return -1;
               }
               Node curr = root;
               while(curr.right != null){
                    curr = curr.right;
               }
               return curr.data;
          }
          // search a key in BST. O(H)
          public static boolean searchBST(Node root,int key){
               if(root == null){
                    return false;
               }
               if(root.data == key){
                    return true;
               }
               if(key < root.data){
                    return searchBST(root.left, key);
               }else{ // key > root.data
                    return searchBST(root.right, key);
               }
          }
          // Insertion in BST
          public static Node insert(Node root, int val){
               if(root == null){
                    root = new Node(val);
                    return root;
               }
               if(val < root.data){
                    root.left = insert(root.left, val);
               }else{ // val > root.data
                    root.right = insert(root.right,val);
               }
               return root;
          }
          // Deletion IN BST
          public static Node delete(Node root, int val){
               if(root == null){
                    return null;
               }
               if(val < root.data){
                    root.left = delete(root.left, val);
               }else if(val > root.data){
                    root.right = delete(root.right, val);
               }else{ // root.data == val (Voila)

                    //Case 1 Child Node
                    if(root.left == null && root.right == null){
                         return null;
                    }

                    // Case 2: One Child
                    if(root.left == null){
                         return root.right;
                    }else if(root.right == null){
                         return root.left;
                    }

                    // Case 3: Two Child
                    int ISucc = findMin(root.right);
                    root.data = ISucc;
                    root.right = delete(root.right, ISucc);
               }
               return root;
          }
          // Convert a Sorted Array To Balanced Bianry Search tree
          public static Node balanceTree(int arr[], int si, int ei){
               if(si > ei){
                    return null;
               }
               int mid = (si+ei)/2;
               Node root = new Node(arr[mid]);
               root.left = balanceTree(arr, si, mid-1);
               root.right = balanceTree(arr, mid+1, ei);
               return root;
          }
          // inorder traversal in BST gives sorted sequence
          public static void InOrder(Node root){
               if(root == null){
                    return;
               }
               InOrder(root.left);
               System.out.print(root.data+" ");
               InOrder(root.right);
          }

     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          BSearchTree tree = new BSearchTree();
          Node root = null;
          //int values[] = {5,1,3,4,2,7};
          int values[] = {8,5,3,1,4,6,10,11,14};
          for(int i=0; i<values.length; i++){
               root = tree.insert(root,values[i]);
          }
          // if insertion is correct,then Inorder Traversal of BST will give sorted sequence
          tree.InOrder(root); 

          System.out.println();
          // System.out.println("Minimum :"+ tree.findMin(root));
          // System.out.println("maximum :"+ tree.findMax(root));
          // System.out.println(tree.searchBST(root, 5));
          tree.delete(root, 10);
          tree.InOrder(root);
          System.out.println();

          int arr[] = {3,5,6,8,10,11,12};
          Node newRoot = tree.balanceTree(arr, 0, arr.length-1);
          tree.InOrder(newRoot);


     }
}
