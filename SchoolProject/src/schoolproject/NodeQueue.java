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
            capacity = capacity * 2;
            
            BinaryTree.Node[] newItem = new BinaryTree.Node[capacity];
            
            //copie tbe nodes in the the array
            for(int i = 0; i < size; i++){
                newItem[i] = item[(front + i) % item.length];
            }
            
            item = newItem;
            front = 0;
            rear = size - 1;
        }
        
        //adds new node
        rear = (rear + 1) % capacity;
        item[rear] = node;
        size++;
    
    }
    
    //removes the first node
    
    public BinaryTree.Node dequeue(){
        if(size == 0){
            return null;
        }
        
        BinaryTree.Node removeNode = item[front];
        
        item[front] = null;
        front = (front + 1) % capacity;
        size--;
        
        return removeNode;
    }
    
    //Checks if queue is empty
    public boolean isEmpty(){
        return size == 0;
    }
    
    
}