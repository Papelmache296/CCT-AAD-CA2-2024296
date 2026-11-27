/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package schoolproject;

/**
 *
 * @author sanch
 */
public class BinaryTree {
    
    public class Node {
    
        String name;
        String StaffRole;
        String Department;
        
        Node left;
        Node right;
        
        public Node (Staff staff){
        
            name = staff.getFullName();
            staffRole = staff.getJobTitle();
            department = staff.getDepartment();
        }
    }
    
    Node root;
    
    //insert staff using level order
    public void insert(Staff staff){
    
        Node newNode = new Node(staff);
        
        //if the tree is empty the node becomes the root
        if(root == null){
            root = newNode;
            return;
        }
        
        NodeQueue = new NodeQueue();
        queue.enqueue(root);
        
        //finds the first empty position
        while(!queue.isEmpty()){
        
            Node current = queue.dequeue();
            
            if(current.left == null){
                current.left = newNode;
                return;
            }else{
                queue.enqueue(current.left);
            }
            
            if(current.right == null){
                current.right = newNode;
                return;
            }else{
                queue.enqueue(current.right);
            }
        }
    }
    
    //Display the tree
    public void displayTree(){
        if(root == null){
            System.out.println(" The three is empty");
            return;
        }
        
        NodeQueue queue = new NodeQueue();
        queue.enqueue(root);
        
        while(!queue.isEmpty()){
            
            Node current = queue.dequeue();
            
            System.out.println("Name: " + current.name + " Position: " + current.staffRole + " Department: " + current.Department);
            
            if(current.left != null){
                queue.enqueue(current.left);
            }
            
            if(current.right != null){
                queue.enqueue(current.right);
            }
        }     
    }
    
    public int getHeight(Node node){
        if(node == null){
            return 0;
        }
        
        int leftHeight = getHeight(node.left);
        int rightHeight = getHeight(node.right);
        
        return 1 + Math.max(leftHeight, rightHeight);
    }
    
    public int getHeight(){
        return getHeight(root);
    }
    
    public int countNodes(Node node){
        if(node == null){
            return 0 ;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }
    
    public int countNodes(){
        return countNodes(root);
    }
    
}
