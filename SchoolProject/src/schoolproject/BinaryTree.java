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
    //this class reptesents one staff member in the tre
    public class Node {
    
        String name;
        String staffRole;
        String department;
        
        //Reference to the left and right child 
        Node left;
        Node right;
        
        //creates the node with the staff object
        public Node (Staff staff){
        
            name = staff.getFullName();
            staffRole = staff.getJobTitle();
            department = staff.getDepartment();
        }
    }
    //the first node in our tree
    Node root;
    
    //insert staff using level order insertion
    public void insert(Staff staff){
        //creates a new node
        Node newNode = new Node(staff);
        
        //if the tree is empty the node becomes the root
        if(root == null){
            root = newNode;
            return;
        }
        //queue used to visit each node by level
        NodeQueue queue = new NodeQueue();
        queue.enqueue(root);
        
        //finds the first empty position
        while(!queue.isEmpty()){
        
            //removes the first node from the queue to inspect
            Node current = queue.dequeue();
            //inserts a new node in the left child if empty
            if(current.left == null){
                current.left = newNode;
                return;
            }else{
                //adds the left child to the queue
                queue.enqueue(current.left);
            }
            //if child is empty, add a new node
            if(current.right == null){
                current.right = newNode;
                return;
            }else{
                //add the right child to the queue
                queue.enqueue(current.right);
            }
        }
    }
    
    //Display the tree in a traversal way (node, left, right)
    public void displayTree(){
        //checks if tree is empty
        if(root == null){
            System.out.println(" The three is empty");
            return;
        }
        //queue used to visit ndoes from left to right
        NodeQueue queue = new NodeQueue();
        queue.enqueue(root);
        
        int level = 1;
        
        //loops until all the nodes have been visited
        while(!queue.isEmpty()){
            
            int nodeLevel = queue.size();
            
            System.out.println("\nLevel " + level + ":");
            
            //Process the nodes per level
            for(int i = 0; i < nodeLevel; i++){
            
            Node current = queue.dequeue();
            //display the infor stored in the current node
            System.out.println("Name: " + current.name + " Position: " + current.staffRole + " Department: " + current.department);
            
            //adds the left child to the queue if it exists
            if(current.left != null){
                queue.enqueue(current.left);
            }
            //adds the right child to the queue if exists
            if(current.right != null){
                queue.enqueue(current.right);
            }
        }
            level++;
    }
}
    //calculates the height of the tree
    public int getHeight(Node node){
        //if a node is empty, the height is zero
        if(node == null){
            return 0;
        }
        //calculets the height of the subtrees, right and left
        int leftHeight = getHeight(node.left);
        int rightHeight = getHeight(node.right);
        
        //Returns the height plus the current node
        return 1 + Math.max(leftHeight, rightHeight);
    }
    //Calculate the height starting from the root
    public int getHeight(){
        return getHeight(root);
    }
    //count the nodes recursively
    public int countNodes(Node node){
        
        if(node == null){
            return 0 ;
        }
        //count all the nodes in the tree and subtrees
        return 1 + countNodes(node.left) + countNodes(node.right);
    }
    //count nodes from the root
    public int countNodes(){
        return countNodes(root);
    }
    
}
