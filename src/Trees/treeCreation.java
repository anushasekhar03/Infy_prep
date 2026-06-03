package Trees;

import javax.swing.tree.TreeNode;
import java.util.LinkedList;
import java.util.Queue;

public class treeCreation {
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        System.out.print(root.data);
        System.out.print(root.left.data);
        System.out.print(root.right.data);
        System.out.print(root.left.left.data);
        System.out.print(root.left.right.data + " ");
//        preOrder(root);
//        inOrder(root);
//        postOrder(root);
       // levelOrder(root);
//        int h=height(root);
//        System.out.println(h);
        int bal=Balanced(root);
        System.out.println(bal);
        if(Balanced(root) == -1){
            System.out.println("Not Balanced");
        }
        else{
            System.out.println("Balanced");
        }
        int d=diameter(root,0);
        System.out.println(d);
    }

    public static void preOrder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public static void inOrder(Node root) {
        if (root == null) return;
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }
    public static void postOrder(Node root) {
        if (root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }
    public static void levelOrder(Node root){
        if (root == null) return;
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node temp=q.poll();
            System.out.println(temp.data+" ");
            if(temp.left!=null){
                q.add(temp.left);
            }
            if(temp.right!=null){
                q.add(temp.right);
            }
        }

    }
    public static int height(Node root){
        if(root==null){
            return 0;
        }
        int lh=height(root.left);
        int rh=height(root.right);
        return Math.max(lh,rh)+1;
    }
    public static int Balanced(Node root){
        if(root==null){
            return 0;
        }
        int lh=height(root.left);
        if(lh == -1){
            return -1;
        }
        int rh=height(root.right);
        if(rh == -1){
            return -1;
        }
        if(Math.abs(lh-rh)>1){
            return -1;
        }
        return Math.max(lh,rh)+1;
    }
    public static int diameter(Node root,int max){
         max=0;
         if(root==null){
             return 0;
         }
         int lh=diameter(root,max);
         int rh=diameter(root,max);
         max=Math.max(max,lh+rh);
         return Math.max(lh,rh)+1;
    }
}
     class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }
