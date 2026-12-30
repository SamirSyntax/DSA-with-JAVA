package BinaryTrees;

//                        BINARY TREES

import java.util.*;
import java.util.LinkedList;

import javax.swing.tree.TreeNode;

public class BinaryTree{
     static class Node{
          int data;
          Node left;
          Node right;
          Node(int data){
               this.data = data;
               left = null;
               right = null;
          }
     }
     static class Binarytree{
          static int ind = -1;
          public static Node buildTree(int nodes[]){
               ind++;
               if(nodes[ind]==-1){
                    return null;
               }
               Node newNode = new Node(nodes[ind]);
               newNode.left = buildTree(nodes);
               newNode.right = buildTree(nodes);

               return newNode;
          }
          //Pre- Order Traversal (NLR). TC-O(n)
          public static void PreOrder(Node root){
               if(root == null){
                    System.out.print(-1+" ");
                    return;
               }
               System.out.print(root.data+" ");
               PreOrder(root.left);
               PreOrder(root.right);
          }
          // In- Order Traversal (LNR) TC-O(n)
          public static void InOrder(Node root){
               if(root == null){
                    System.out.print(-1+" ");
                    return;
               }
               InOrder(root.left);
               System.out.print(root.data+" ");
               InOrder(root.right);
          }
          // Post- Order Traversal (LRN). TC-O(n)
          public static void PostOrder(Node root){
               if(root == null){
                    System.out.print(-1+" ");
                    return;
               }
               PostOrder(root.left);
               PostOrder(root.right);
               System.out.print(root.data+" ");
          }
          // Level Order Traversal TC- O(N)
          public static void LevelOrder(Node root){
               if(root == null){
                    return;
               }
               Queue<Node> q = new LinkedList<>();
               q.add(root);q.add(null);
               while(!q.isEmpty()){
                    Node currNode = q.remove();
                    if(currNode == null){
                         System.out.println();
                         if(q.isEmpty()){
                              break;
                         }else{
                              q.add(null);
                         }
                    }else{
                         System.out.print(currNode.data+" ");
                         if(currNode.left != null){
                              q.add(currNode.left);
                         }
                         if(currNode.right != null){
                              q.add(currNode.right);
                         }
                    }
               }
          }
          // level order traversal  O(n)
          public static ArrayList<ArrayList<Integer>> levelOrder(Node root){
               ArrayList<ArrayList<Integer>> result = new ArrayList<>();
               if(root == null){
                    return result;
               }
               Queue<Node> q = new LinkedList<>();
               q.add(root);
               while(!q.isEmpty()){
                    int size = q.size();
                    ArrayList<Integer> level = new ArrayList<>();
                    for(int i=0; i<size; i++){
                         Node currNode = q.poll();
                         level.add(currNode.data);
                         if(currNode.left != null){
                              q.add(currNode.left);
                         }
                         if(currNode.right!= null){
                              q.add(currNode.right);
                         }
                    }
                    result.add(level);
               }
               return result;
          }
          //Height or maxDepth of a Binary Tree.   TC- O(n)
          public static int Height(Node root){
               if(root == null){
                    return 0;
               }
               int lh = Height(root.left);
               int rh = Height(root.right);
               return Math.max(lh, rh)+1;
          }

          // Count of Nodes. TC- O(n)
          public static int CountNodes(Node root){
               if(root == null){
                    return 0;
               }
               int lc = CountNodes(root.left);
               int rc = CountNodes(root.right);
               return (lc + rc) + 1;
          }

          // Sum of Nodes TC-O(n)
          public static int SumNodes(Node root){
               if(root == null){
                    return 0;
               }
               int lsum = SumNodes(root.left);
               int rsum = SumNodes(root.right);
               return lsum + rsum + root.data;
          }

          // Diameter of a Tree. TC- O(n²)
          //no. of nodes in the longest path between two
          public static int Diameter(Node root){
               if(root == null){
                    return 0;
               }
               int ldiam = Diameter(root.left);
               int rdiam = Diameter(root.right);
               int diamRoot = (Height(root.left)+Height(root.right)+1);
               return Math.max((Math.max(ldiam,rdiam)),diamRoot);
          }
          // find diameter of a tree and Height in TC - O(n)
          static class Info{
               int diam;
               int ht;
               Info(int diam, int ht){
                    this.diam = diam;
                    this.ht = ht;
               }
          }
          public static Info diameterInfo(Node root){
               if(root == null){
                    return new Info(0, 0);
               }
               Info leftInfo = diameterInfo(root.left);
               Info rightInfo = diameterInfo(root.right);
               int diam = Math.max(Math.max(leftInfo.diam,rightInfo.diam),(leftInfo.ht + rightInfo.ht + 1));
               int ht = Math.max(leftInfo.ht,rightInfo.ht)+1;
               return new Info(diam, ht);
          }

          // Tree contains a subTree
          public static boolean isSubtree(Node root, Node subRoot){
               if(root == null){
                    return false;
               }
               if(root.data == subRoot.data){
                    if(isSame(root,subRoot)){
                         return true;
                    }
               }
               boolean leftSubtree = isSubtree(root.left, subRoot);
               boolean rightSubtree = isSubtree(root.right, subRoot);
               return leftSubtree || rightSubtree;
          }

          // Compares two trees ,if there structure and val. are same
          public static boolean isSame(Node p, Node q){
               if(p == null && q == null){
                    return true;
               }
               if(p == null || q == null || p.data != q.data){
                    return false;
               }
               boolean curr = p.data == q.data;
               boolean leftPart = isSame(p.left, q.left);
               boolean rightPart = isSame(p.right, q.right);
               return curr && leftPart && rightPart;
          }

          // left view of binary tree Optimised Approach 
          public static void LeftViewTree(Node root){
               ArrayList<Integer> list = new ArrayList<>();
               TraverseLTree(root,0,list);
               System.out.println(list);
          }
          public static void TraverseLTree(Node root, int level, ArrayList<Integer> list){
               if(root == null){
                    return;
               }
               if(list.size() == level){
                    list.add(root.data);
               }
               TraverseLTree(root.left, level+1, list);
               TraverseLTree(root.right, level+1, list);
          }
          // right view of binary tree Optimised Approach 
          public static void RightViewTree(Node root){
               ArrayList<Integer> list = new ArrayList<>();
               TraverseRTree(root,0,list);
               System.out.println(list);
          }
          public static void TraverseRTree(Node root, int level, ArrayList<Integer> list){
               if(root == null){
                    return;
               }
               if(list.size() == level){
                    list.add(root.data);
               }
               TraverseRTree(root.right, level+1, list);
               TraverseRTree(root.left, level+1, list);
          }
          // Class for Vertical order traversal & top/Bottom View Of Binary Tree
          static class NodeInfo{
               Node node; // refersences to the current node
               int hd; // horizontal distance of this node from root
               public NodeInfo(Node node, int hd){
                    this.node = node;
                    this.hd = hd;
               }
          }
          // VERTICAL ORDER TRAVERSAL
          public static void verticalOrderTraversal(Node root){
               ArrayList<ArrayList<Integer>> result = new ArrayList<>();
               if(root == null){
                    return; // if tree is empty, nothing to do
               }
               // Queue for BFS traversal (stores node + horizontal distance)
               Queue<NodeInfo> q = new LinkedList<>();

               // Map to store list of nodes for each horizontal distance (hd)
               HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

               // To track the leftmost (min) and rightmost (max) horizontal distances
               int max = 0,min = 0;

               // Start with root node at hd = 0
               q.add(new NodeInfo(root, 0));
               while(!q.isEmpty()){
                    int size = q.size();
                    for(int i=0; i<size; i++){
                         // Get current node info from queue
                         NodeInfo currInfo = q.poll();

                         // If this horizontal distance doesn't exist, create a new list
                         map.putIfAbsent(currInfo.hd, new ArrayList<>());

                         // Add current node's value to its corresponding hd list
                         map.get(currInfo.hd).add(currInfo.node.data);
                         
                         // If left child exists, add it to queue with hd - 1
                         if(currInfo.node.left != null){
                              q.add(new NodeInfo(currInfo.node.left, currInfo.hd-1));
                              min = Math.min(min, currInfo.hd-1);
                         }
                         // If right child exists, add it to queue with hd + 1
                         if(currInfo.node.right != null){
                              q.add(new NodeInfo(currInfo.node.right, currInfo.hd+1));
                              max = Math.max(max, currInfo.hd+1);
                         }
                    }
               }
               // Prepare final result list in correct order (from min hd → max hd)
               for(int i=min; i<= max; i++){
                    result.add(map.get(i));
               }
               System.out.println(result);
          }
          // TOP VIEW OF BINARY TREE
          public static void TopViewTree(Node root){
               if(root == null){
                    return;// nothing to do if tree is empty
               }
               // Queue for BFS traversal (stores node + horizontal distance)
               Queue<NodeInfo> q = new LinkedList<>();

               // Map to store first node at each horizontal distance (hd)
               HashMap<Integer,Node> map = new HashMap<>();

               // To track leftmost and rightmost horizontal distances
               int min =0,max = 0;
               // Start BFS with root node at hd = 0
               q.add(new NodeInfo(root,0));

               while(!q.isEmpty()){
                    int size = q.size();
                    for(int i=0; i<size; i++){
                         NodeInfo currInfo = q.poll();
                         // if(!map.containsKey(currInfo.hd)){
                         //      map.put(currInfo.hd,currInfo.node);
                         // }
                         // For top view → only store the FIRST node seen at this hd
                         map.putIfAbsent(currInfo.hd,currInfo.node);

                         // Add left child with hd - 1
                         if((currInfo.node).left != null){
                              q.add(new NodeInfo((currInfo.node).left, currInfo.hd-1));
                              min = Math.min(min,currInfo.hd-1);
                         }

                         // Add right child with hd + 1
                         if((currInfo.node).right != null){
                              q.add(new NodeInfo((currInfo.node).right, currInfo.hd+1));
                              max = Math.max(max,currInfo.hd+1);
                         }
                    }
               }
               // Collect results from leftmost to rightmost hd
               ArrayList<Integer> TopViewlist = new ArrayList<>();
               for(int i=min; i<=max; i++){
                    Node topNode = map.get(i);
                    if(topNode != null){
                         TopViewlist.add(topNode.data);
                    }
               }
               System.out.println(TopViewlist);
          }
          // BOTTOM VIEW OF BINARY TREE
          public static void BottomViewTree(Node root){
               if(root == null){
                    return;  // nothing to do if tree is empty
               }
               // Queue for BFS traversal (stores node + horizontal distance)
               Queue<NodeInfo> q = new LinkedList<>();

               // Map to store last (deepest) node at each horizontal distance
               HashMap<Integer, Node> map = new HashMap<>();

               // To track leftmost and rightmost horizontal distances
               int min =0,max = 0;

               // Start BFS with root node at hd = 0
               q.add(new NodeInfo(root,0));
               while(!q.isEmpty()){
                    int size = q.size();
                    for(int i=0; i<size; i++){
                         NodeInfo currInfo = q.poll();

                         // For bottom view → always overwrite with the LATEST node at this hd
                         map.put(currInfo.hd,currInfo.node);

                         // Add left child with hd - 1
                         if((currInfo.node).left != null){
                              q.add(new NodeInfo((currInfo.node).left, currInfo.hd-1));
                              min = Math.min(min,currInfo.hd-1);
                         }

                         // Add right child with hd + 1
                         if((currInfo.node).right != null){
                              q.add(new NodeInfo((currInfo.node).right, currInfo.hd+1));
                              max = Math.max(max,currInfo.hd+1);
                         }
                    }
               }
               // Collect results from leftmost to rightmost hd
               ArrayList<Integer> BottomViewlist = new ArrayList<>();
               for(int i=min; i<=max; i++){
                    Node bottomNode = map.get(i);
                    if(bottomNode != null){
                         BottomViewlist.add(bottomNode.data);
                    }
               }
               System.out.println(BottomViewlist);
          }
             
          
          // Kth level of Binary Tree (Recursive Approach)TC - O(n)
          public static void KthLevel(Node root, int level, int k){
               if(root == null){
                    return;
               }
               if(level == k){
                    System.out.print(root.data+" ");
                    return;
               }
               KthLevel(root.left, level+1, k);
               KthLevel(root.right, level+1, k);
          }

          // Lowest Common Ancestor of nodes   TC- O(n)
          public static Node lca(Node root, int n1, int n2){
               ArrayList<Node> path1 = new ArrayList<>();
               ArrayList<Node> path2 = new ArrayList<>();

               getPath(root, n1, path1);
               getPath(root, n2, path2);
               int i = 0;
               while(i < path1.size() && i< path2.size()){
                    if(path1.get(i) != path2.get(i)){
                         break;
                    }
                    i++;
               }
               return path1.get(i-1);
          }
          // Root to node path in Binary tree
          public static boolean getPath(Node root, int n, ArrayList<Node> path){
               if(root == null){
                    return false;
               }
               path.add(root);

               if(root.data == n){
                    return true;
               }
               boolean leftPart = getPath(root.left, n, path);
               boolean rightPart = getPath(root.right, n, path);
               if(leftPart || rightPart){
                    return true;
               }
               path.remove(path.size()-1); // when both left and right part are false,means curr root is not the part of path
               return false;
          }
          //Least Common Ancestor (Optimised Approach)
          public static Node leastCommonAncestor(Node root, int n1,int n2){
               if(root == null){
                    return null;
               }
               if(root.data == n1 || root.data == n2){
                    return root;
               }
               Node leftLCA = leastCommonAncestor(root.left, n1, n2);
               Node rightLCA = leastCommonAncestor(root.right, n1, n2);
               if(leftLCA == null){
                    return rightLCA;
               }
               if(rightLCA == null){
                    return leftLCA;
               }
               return root;
          }
          // Kth Ancestor of node
          public int kthAncestor(Node root, int k, int node) {
               if(root == null){
                   return -1;
               }
               if(root.data == node){
                   return 0;
               }
               int leftAnc = kthAncestor(root.left,k,node);
               int rightAnc = kthAncestor(root.right,k,node);
               if(leftAnc == -1 && rightAnc == -1){
                   return -1;
               }
               int max = Math.max(leftAnc,rightAnc);
               if(max+1 == k){
                   return (root.data);
               }
               return max+1;
          }
          //Find Distance of a node from root

          public static int findDist(Node root, int n, int level) {
               if (root == null) {
                  return -1;
               }
               // If current node is the one we're searching for
               if (root.data == n) {
                  return level;   // return its distance from root
               }
               // Recursively search in the left subtree
               int leftDist = findDist(root.left, n, level + 1);
               // If found in left subtree, return the distance
               if (leftDist != -1) {
                   return leftDist;
               }
               // Otherwise, search in the right subtree
               return findDist(root.right, n, level + 1);
          }

          // another method
          public static int findDistance(Node root, int num){
               if(root == null){
                    return -1;
               }
               if(root.data == num){
                    return 0;
               }
               int leftDist = findDistance(root.left, num);
               int rightDist = findDistance(root.right, num);
               if(leftDist == -1 && rightDist == -1){
                    return -1;
               }else if(leftDist == -1){
                    return rightDist+1;
               }else{
                    return leftDist+1;
               }
          }
          //Find Minimum distance b/w two nodes.    TC-O(n)
          public static int findMinDist(Node root,int a, int b){
               if(root == null){
                    return -1;
               }
               int aDist = findDist(root, a, 0);
               int bDist = findDist(root, b, 0);
               Node lca = leastCommonAncestor(root, a, b);
               int lcaDist = findDist(root, lca.data, 0);
               return aDist + bDist - (2*lcaDist);
               //                 or
               // Node lca = leastCommonAncestor(root, a, b);
               // int adist = findDist(lca, a, 0);
               // int bDist = findDist(lca, b, 0);
               // return (adist+bDist);
          }
          //Transform to SumTree
          public static int transform(Node root){
               if(root == null){
                    return 0;
               }
               int oldVal = root.data;
               int leftSum = transform(root.left);
               int rightSum = transform(root.right);
               // changes the current node
               root.data = leftSum + rightSum;
               // returns total sum of subtree including original node value
               return oldVal + leftSum + rightSum;
          }
          //              or 
          public static int TransformTree(Node root){
               if(root == null){
                    return 0;
               }
               int data = root.data;
               int leftChild = TransformTree(root.left);
               int rightChild = TransformTree(root.right);

               int newLeft = root.left == null ? 0 : root.left.data;
               int newRight = root.right == null ? 0 : root.right.data;

               root.data = leftChild + rightChild + newLeft + newRight;
               return data;
          }
          // Build binary tree from InOrder and PreOrder
          static int preIndx = 0;
          private static HashMap<Integer,Integer> map = new HashMap<>();
          public static Node buildTreeIP(int preOrder[], int inOrder[]){
               for(int i=0; i<inOrder.length; i++){
                    map.put(inOrder[i],i);
               }
               return helper(preOrder,inOrder,0,inOrder.length-1);
          }
          public static Node helper(int preOrder[],int inOrder[], int left, int right){
               if(left > right){
                    return null;
               }
               Node root = new Node(preOrder[preIndx++]);
               int inIndx = map.get(root.data);
               root.left = helper(preOrder, inOrder, left, inIndx-1);
               root.right = helper(preOrder, inOrder, inIndx+1, right);
               return root;
          }
          // Build binary tree from InOrder and PostOrder
          static int postIndx;
          static HashMap<Integer,Integer> m = new HashMap<>();
          public static Node buildTreePI(int postOrder[], int inOrder[]){
               postIndx= postOrder.length-1;
               for(int i=0; i<inOrder.length; i++){
                    m.put(inOrder[i],i);
               }
               return helperPI(postOrder,inOrder,0,inOrder.length-1);
          }
          public static Node helperPI(int postOrder[],int inOrder[], int left, int right){
               if(left > right){
                    return null;
               }
               Node root = new Node(postOrder[postIndx--]);
               int inIndx = m.get(root.data);
               root.right = helperPI(postOrder, inOrder, inIndx+1, right);
               root.left = helperPI(postOrder, inOrder, left, inIndx-1);
               return root;
          }

     }
     public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
          //int nodes[] = {1,2,-1,4,-1,5,-1,6,-1,-1,3,-1,-1};
          //int nodes[] = {1,2,4,-1,5,-1,6,-1,-1,-1,3,9,-1,-1,11,10,-1,-1,-1}; 
          Binarytree tree = new Binarytree();
          
          //Node root = tree.buildTree(nodes);
          //System.out.println(root.data);
          
          //         1
          //        / \
          //       2   3
          //      / \    \
          //     4   5    6

          // tree.PreOrder(root);
          // System.out.println();
          // tree.InOrder(root);
          // System.out.println();
          // tree.PostOrder(root);
          // System.out.println();
          // tree.LevelOrder(root);
          // System.out.println();
          // System.out.println(tree.Height(root));
          // System.out.println(tree.CountNodes(root));
          // System.out.println(tree.SumNodes(root));
          // System.out.println(tree.Diameter(root));
          // System.out.println((tree.diameterInfo(root)).diam);
          //subRoot 2
          //       / \
          //      4   5
          // Node subRoot = new Node(2);
          // subRoot.left = new Node(4);
          // subRoot.right = new Node(5);
          //System.out.println(tree.isSubtree(root,subRoot));

          // vertical order traversal
          //tree.verticalOrderTraversal(root);
          // top View of Binary tree
          //tree.TopViewTree(root);
          // bottom view of binary tree
          //tree.BottomViewTree(root);

          // Right View of Binary tree
          // tree.RightViewTree(root);
          // Left View of Binary Tree
          // tree.LeftViewTree(root);
          // Kth Level of Binary tree
          // tree.KthLevel(root,1,3);

          // LCA of nodes
          // int n1 = 3; int n2 = 6;
          // Node ansNode  = tree.lca(root,n1,n2);
          // System.out.println(ansNode.data);
          // System.out.println(tree.leastCommonAncestor(root,n1,n2).data);
          
          // find Minimum distance
          //int minDist = tree.findMinDist(root, 4, 6);
          //System.out.println(minDist);
          //int anc = tree.kthAncestor(root, 2, 4);
          //System.out.println(anc);
          
          // int[] inorder = {9, 3, 15, 20, 7};
          // int[] preorder = {3, 9, 20, 15, 7};
          // Node newRoot = tree.buildTreeIP(preorder,inorder);
          // tree.InOrder(newRoot);

          int[] inorder = {40, 20, 50, 10, 60, 30};
          int[] postorder = {40, 50, 20, 60, 30, 10};
          Node newRoot = tree.buildTreePI(postorder, inorder);
          tree.InOrder(newRoot);

     }
}

