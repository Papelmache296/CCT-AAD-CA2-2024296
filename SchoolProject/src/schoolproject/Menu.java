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
    
    //menu options
    public enum MenuOption{
    
        SORT,
        SEARCH,
        ADD_RECORDS,
        BINARY_TREE,
        EXIT
    }
    
     Scanner myKb = new Scanner(System.in);
    
    public void menu(School school){
        boolean running = true;
        
        while(running){
            
        System.out.println("=WELCOME TO THE MENU!======");
        System.out.println("==WELCOME TO THE MENU!======");
        System.out.println("===WELCOME TO THE MENU!======");
        
        MenuOption[] options = MenuOption.values();
        
        for(int i = 0; i < options.length; i++){
        
            System.out.println((i + 1) + ". " + options[i]);
            
        }
            System.out.println("Select an option:");
            
            if(!myKb.hasNextInt()){
                    System.out.println("Please enter a valid number.");
                    myKb.nextLine();
                    continue;
                
            }
            
            int choice = myKb.nextInt();
            myKb.nextLine();
            
            if(choice < 1 || choice > options.length){
                System.out.println("Invalid option.");
                continue;
            }
            
            MenuOption selectedOption = options[choice - 1];
            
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
                    
                    BinaryTree tree = new BinaryTree();
                    
                    //insert all the staff into the tree
                    for(int i = 0; i < school.getStaffMembers().size(); i++){
                        tree.insert(school.getStaffMembers().get(i));
                    }
                    
                    //Dsiplays the tree
                    System.out.println("\nBinary Tree: ");
                    tree.displayTree();
                    
                    //Dislay the height of the tree
                    System.out.println("\nTree height: " + tree.getHeight());
                    System.out.println("Total nodes: " + tree.coutNodes());
                    
                    break;
                    
                case EXIT:
                    System.out.println("Exiting the program...");
                    running = false;
                    break;
            }
        }
    }
    
    private void sortMenu(School school){
        
        school.sortStaffByAlphabet();
        
        System.out.println("\nStaff sorted by alphabethical order:");
        
        for(int i = 0; i < 20 && i < school.getStaffMembers().size(); i++){
            System.out.println(school.getStaffMembers().get(i).getFullName());
        }
    }
    
    private void searchMenu(School school){
        
        school.sortStaffByAlphabet(); 
        
        System.out.println("Enter the full name:");
        String name = myKb.nextLine();
        
        Staff result = school.searchStaff(name, 0, school.getStaffMembers().size() - 1);
        
        if(result != null){
            System.out.println("Name: " + result.getFullName());
            System.out.println("Job Title: " + result.getJobTitle());
            System.out.println("Department: " + result.getDepartment());
        }else{
            System.out.println("Staff member not found.");
        }
    }
    
    private void addStaffMenu(School school){
    
        System.out.println("Enter the frist name: ");
        String firstName = myKb.nextLine();
        
        System.out.println("Enter the last name: ");
        String lastName = myKb.nextLine();
        
        System.out.println("Enter Staff Role: ");
        String staffRole = myKb.nextLine();
        
        while(!school.staffRoleExists(staffRole)){
            
            System.out.println("Invalid staff role. Try again. ");
            System.out.println("Enter staff role: ");
            staffRole = myKb.nextLine();
        }
        
        System.out.println("Enter Departmet:");
        String department = myKb.nextLine();
        
        while(!school.departmentExists(department)){
        
            System.out.println("Invalid Department. Try again.");
            System.out.println("Enter Department: ");
            department = myKb.nextLine();
        }
        
        school.addStaff(firstName, lastName, staffRole, department);
        
        school.displayNewStaff();
    }
}
