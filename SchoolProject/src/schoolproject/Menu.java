/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package schoolproject;

import java.util.Scanner;

/**
 *
 * @author sanch
 */
public class Menu {
   
     Scanner myKb = new Scanner(System.in);
    
     //displays the menu and handle user's choice
    public void menu(School school){
        boolean running = true;
        //loops until the users press 5 to exit
        while(running){
            
        System.out.println("=WELCOME TO THE MENU!======");
        System.out.println("==WELCOME TO THE MENU!======");
        System.out.println("===WELCOME TO THE MENU!======");
        
        //Gets the options from the Enum
        MenuOption[] options = MenuOption.values();
        
        //display the options
        for(int i = 0; i < options.length; i++){
        
            System.out.println((i + 1) + ". " + options[i]);
            
        }
            System.out.println("Select an option:");
            //checks if users entered a number
            if(!myKb.hasNextInt()){
                    System.out.println("Please enter a valid number.");
                    myKb.nextLine();
                    continue;
                
            }
            
            int choice = myKb.nextInt();
            myKb.nextLine();
            
            //checks if the number is withing the options
            if(choice < 1 || choice > options.length){
                System.out.println("Invalid option.");
                continue;
            }
            
            //gets the selected option from the Enum
            MenuOption selectedOption = options[choice - 1];
            //Executes the selected option
            switch(selectedOption){
            
                case SORT:
                    sortMenu(school);
                    break;
                    
                case SEARCH:
                    searchMenu(school);
                    break;
                    
                case ADD_RECORDS:
                    addStaffMenu(school);
                    break;
                    
                case BINARY_TREE:
                    //create a binary tree object
                    BinaryTree tree = new BinaryTree();
                    
                    //insert all the staff into the tree
                    for(int i = 0; i < school.getStaffMembers().size(); i++){
                        tree.insert(school.getStaffMembers().get(i));
                    }
                    
                    //Dsiplays the tree in traversal order(node, left, right)
                    System.out.println("\nBinary Tree: ");
                    tree.displayTree();
                    
                    //Dislay the height of the tree and the total amount 
                    System.out.println("\nTree height: " + tree.getHeight());
                    System.out.println("Total nodes: " + tree.countNodes());
                    
                    break;
                    
                case EXIT:
                    System.out.println("Exiting the program...");
                    running = false;
                    break;
            }
        }
    }
    //sort the staff and display the first 20 records
    private void sortMenu(School school){
        
        school.sortStaffByAlphabet();
        
        System.out.println("\nStaff sorted by alphabethical order:");
        
        for(int i = 0; i < 20 && i < school.getStaffMembers().size(); i++){
            System.out.println(school.getStaffMembers().get(i).getFullName());
        }
    }
    //Search using the full name
    private void searchMenu(School school){
        
        //sort the list before performing the binary searcg
        school.sortStaffByAlphabet(); 
        
        System.out.println("Enter the full name:");
        String name = myKb.nextLine();
        
        //search for the staff in the list
        Staff result = school.searchStaff(name, 0, school.getStaffMembers().size() - 1);
        
        //if staff member is found, displays the info
        if(result != null){
            System.out.println("Name: " + result.getFullName());
            System.out.println("Job Title: " + result.getJobTitle());
            System.out.println("Department: " + result.getDepartment());
        }else{
            System.out.println("Staff member not found.");
        }
    }
    // gets input form user to add a new staff member
    private void addStaffMenu(School school){
    
        System.out.println("Enter the frist name: ");
        String firstName = myKb.nextLine();
        
        System.out.println("Enter the last name: ");
        String lastName = myKb.nextLine();
        
        System.out.println("Enter Staff Role: ");
        String staffRole = myKb.nextLine();
        
        //checks if new staff already exists
        while(!school.staffRoleExists(staffRole)){
            
            System.out.println("Invalid staff role. Try again. ");
            System.out.println("Enter staff role: ");
            staffRole = myKb.nextLine();
        }
        
        System.out.println("Enter Departmet:");
        String department = myKb.nextLine();
        
        //checks if department exists
        while(!school.departmentExists(department)){
        
            System.out.println("Invalid Department. Try again.");
            System.out.println("Enter Department: ");
            department = myKb.nextLine();
        }
        
        //add the new staff to the school
        school.addStaff(firstName, lastName, staffRole, department);
        
        //display the new record in the output
        school.displayNewStaff();
    }
}
