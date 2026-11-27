/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package schoolproject;



/**
 *
 * @author sanch
 */
public class SchoolProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       
        //Creates a School object
        School school = new School();
        
        //Read the staff info from the file
        school.readFile("Applicants_Form.txt");
        
        //Display the total number of staff members
        System.out.println("total staff members: " + school.getStaffMembers().size());
        //Creates a new menu
        Menu menu = new Menu();
        
        menu.menu(school);
        
        /*
        school.sortStaffByAlphabet();
        
        System.out.println("\nStaff sorted by alphabethical order:");
        
        for(int i = 0; i < 20 && i < school.getStaffMembers().size(); i++){
            System.out.println(school.getStaffMembers().get(i).getFullName());
        }
        
        System.out.println("\nSearching staff member:");
        
        Staff result = school.searchStaff("Alex Turner", 0, school.getStaffMembers().size() - 1);
        
        if(result != null){
            System.out.println("Name: " + result.getFullName());
            System.out.println("Job Title: " + result.getJobTitle());
            System.out.println("Department: " + result.getDepartment());
        }else{
            System.out.println("Staff member not found.");
        }
        
        System.out.println("\nAdd a new record");
        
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
    }*/
    
}
}
