/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package schoolproject;

/**
 *
 * @author sanch
 */
public class NodeQueue {
    
    private BinaryTree.Node[] item;
    private int front;
    private int rear;
    private int size;
    private int capacity;
    
    //Creates a queue
    public NodeQueue(){
        capacity = 20;
        item  = new BinaryTree.Node[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }
    
    public void enqueue(BinaryTree.Node node){
    
        //checks if queue is full
        if(size == capacity){
            //doubles the capacity if needed
            capacity = capacity * 2;
            
            BinaryTree.Node[] newItem = new BinaryTree.Node[capacity];
            
            //copie tbe nodes in the the array in the original order
            for(int i = 0; i < size; i++){
                newItem[i] = item[(front + i) % item.length];
            }
            //Replaces the old array with the larger 
            item = newItem;
            front = 0;
            rear = size - 1;
        }
        
        //finds next available position in the circular queue
        rear = (rear + 1) % capacity;
        
        //Stores the ne node at the rear and increases the queue size
        item[rear] = node;
        size++;
    
    }
    
    //removes and return the first node
    public BinaryTree.Node dequeue(){
        //checks if queue is empty
        if(size == 0){
            return null;
        }
        //stores node that will be removed
        BinaryTree.Node removeNode = item[front];
        //clears position and moves the new node to the front
        item[front] = null;
        front = (front + 1) % capacity;
        size--;
        
        return removeNode;
    }
    
    //Checks if queue is empty
    public boolean isEmpty(){
        return size == 0;
    }
    
    public int size(){
        return size;
    }
       
}