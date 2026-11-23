/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package schoolproject;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author sanch
 */
public class School {
    
    private ArrayList<Staff> staffMembers;
    
    //constructor
    public School(){
        staffMembers = new ArrayList<>();
    }
    
    //Reads the file with the staff information
    public void readFile(String filename){
        
        try{
            //Imports a BufferedReader and a FileReader
            BufferedReader reader = new BufferedReader(new FileReader(filename));
               
            String line;
            
            //Skips the first line with the column names
            reader.readLine();
            
            while((line = reader.readLine()) != null){
                
                //Skip empty lines
                if(line.trim().isEmpty()){
                    continue;
                }   
            
                String[] data = line.split(",");
                
                //Check if the line contains all 9 fields
                if(data.length != 9){
                    System.out.println("There has been a problem with line: " + line);
                    continue;
                }
                
                //Create a new Staff object using the file info
                Staff staff = new Staff(
                        
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        data[3].trim(),
                        Double.parseDouble(data[4].trim()),
                        data[5].trim(),
                        data[6].trim(),
                        data[7].trim(),
                        data[8].trim()
                );
                
                // Add the staff member to the ArrayList
                staffMembers.add(staff);
            }
            
            reader.close();
            
            System.out.println("The File has been read Successfully");
                       
        } catch(IOException e){
            System.out.println("An error ocurred while reading file: " + e.getMessage());
            
        }catch (NumberFormatException e){
            
            System.out.println("Invalid salary format in the file");
        
        }
    }
    
    public ArrayList<Staff> getStaffMembers(){
        return staffMembers;
    }
    //method that will be called in the main to sort
    public void sortStaffByAlphabet(){
        staffMembers = mergeSort(staffMembers);
    }
    
    private ArrayList<Staff> mergeSort(ArrayList<Staff> list){
        //if the list has 0 or 1 element, it count as sorted and return the list
        if(list.size() <= 1){
            return list;
        }
        
        //finds the middle point of the list
        int middle = list.size() / 2;
        
        //divide the list into 2 smaller lists
        ArrayList<Staff> left = new ArrayList<>(list.subList(0, middle));
        ArrayList<Staff> right = new ArrayList<>(list.subList(middle, list.size()));
        
        //sort both halves recursively
        left = mergeSort(left);
        right = mergeSort(right);
        
        //combine both sorted halves
        return merge(left, right);
    }
    
    private ArrayList<Staff> merge(ArrayList<Staff> left, ArrayList<Staff> right){
        ArrayList<Staff> sorted = new ArrayList<>();
        
        int i = 0;
        int j = 0;
        
        //compared the names from both lists
        while(i < left.size() && j < right.size()){
            
            if(left.get(i).getFullName().compareToIgnoreCase(right.get(j).getFullName()) <= 0){
               sorted.add(left.get(i));
               i++;
            }else{
                sorted.add(right.get(j));
                j++;
                
            }
        }
            
            //add any remaining elements  from the left list
            while(i < left.size()){
                sorted.add(left.get(i));
                i++;
            }
            
            //add any remanining elements from the right list
            while(j < right.size()){
                sorted.add(right.get(j));
                j++;
            }
            
            return sorted;
        }
    
    public Staff searchStaff(String name, int left, int right){
        //Find the middle position in the list
        int middle = (left + right) / 2;
        
        // Get the staff member in the middle
        Staff staff = staffMembers.get(middle);
        
        //Compare the result with the middle name
        int compare = name.compareToIgnoreCase(staff.getFullName());
        
        if (compare == 0){
        return staff;
        }
        
        if(compare < 0){
            return searchStaff(name, left, middle - 1);
        }
        
        return searchStaff(name, middle + 1, right);
    }
}

