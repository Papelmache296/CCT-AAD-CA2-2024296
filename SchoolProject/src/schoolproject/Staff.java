/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package schoolproject;

/**
 *
 * @author sanch
 */
public class Staff {
    
    //Data needed for each staff
    private String firstName;
    private String lastName;       
    private String gender;
    private String email;       
    private double salary;       
    private String department;       
    private String position;      
    private String jobTitle;       
    private String company;       
 
    //Constructor for each staff
    public Staff(String firstName, String lastName, String gender,String email, double salary, String department,
                 String position, String jobTitle, String company){
        
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;
        this.salary = salary;
        this.department = department;
        this.position = position;
        this.jobTitle = jobTitle;
        this.company = company;
    
    }
       
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    
    public String getFullName(){
            return firstName + " " + lastName;
    }
    
    public String getJobTitle(){
        return jobTitle;
    }
    
    public String getDepartment(){
        return department;
    }
}

    

