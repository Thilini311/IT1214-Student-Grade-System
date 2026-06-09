import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeSystem{
    static ArrayList<Student> students=new ArrayList<>();

    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=====Student Grade Management System=====");
            System.out.println("1.Add a student");
            System.out.println("2.Display all students");
            System.out.println("3.Search for a student by ID");
            System.out.println("4.Calculate and display the average marks");
            System.out.println("5.Exit");
            System.out.print("Enter your choice: ");

            choice=input.nextInt();
            input.nextLine();

            if(choice==1){
                System.out.print("Enter Student ID: ");
                String id=input.nextLine();

                System.out.print("Enter Student Name: ");
                String name=input.nextLine();

                System.out.print("Enter Marks: ");
                double marks=input.nextDouble();

                students.add(new Student(id,name,marks));

                System.out.println("Student Added Successfully!");
            }
			
			else if(choice==2){
                if(students.isEmpty()){
                    System.out.println("No student records available.");
                }
				
				else{
                    for(Student s : students){
                        s.displayStudent();
                    }
                }
            } 
			
			else if(choice==3){
                System.out.print("Enter Student ID to Search: ");
                String searchId=input.nextLine();

                boolean found=false;

                for(Student s : students){
                    if(s.getStudentId().equals(searchId)){
                        s.displayStudent();
                        found=true;
                        break;
                    }
                }
				
                if(!found){
                    System.out.println("Student not found.");
                }
            } 
			
			else if(choice==4){
                if (students.isEmpty()){
                    System.out.println("No records available.");
                } 
				
				else{
                    double total=0;
                    for (Student s : students){
                        total+=s.getMarks();
                    }
                    double average=total/students.size();
                    System.out.println("Average Marks: " + average);
                }
            } 
			
			else if(choice==5){
                System.out.println("Program Ended.");
            }
			
			else{
                System.out.println("Invalid Choice!");
            }
        }
		
		while(choice!=5);
    }
}