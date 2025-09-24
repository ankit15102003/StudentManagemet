import com.Student.entiti.Student;

import java.io.NotActiveException;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import javax.sound.midi.Soundbank;
import javax.swing.plaf.basic.BasicInternalFrameTitlePane.IconifyAction;

public class Student_Curd_Oprestion {
	private static ArrayList<Student> students = new ArrayList<>();
	private static Scanner scanner = new Scanner(System.in);
	static int choice;

	public static void main(String[] args) {
		do {
			System.out.println("_________________STUDENT MANAGEMENT SYSTEM_______________");
			System.out.println("enter 1 for AddStudent");
			System.out.println("enter 2 for update Student");
			System.out.println("enter 3 for view all Student");
			System.out.println("enter 4 for delete for user");

			System.out.println("enter the choice");
			choice = Integer.parseInt(String.valueOf(scanner.nextInt()));
			switch (choice) {
			case 1:
				AddStudent();
				break;
			case 2:
				UpdateData();
				break;

			case 3:
				viewData();

				break;
			case 4:
				deleteStudent();
				break;
			default:
				System.out.println("please enter the valid input choice");
			}

		} while (choice != 5);
	}

	public static void AddStudent() {
		System.out.println("_________________________________Add TO  Student____________________________");
		System.out.println("enter the Student id");
		int id = Integer.parseInt(String.valueOf(scanner.nextInt()));
		System.out.println("enter the Student Name ");
		String name = scanner.next();
		System.out.println("enter the Student Marks ");
		int marks = Integer.parseInt(String.valueOf(scanner.nextInt()));
		students.add(new Student(id, name, marks));
		System.out.println("data is Sucessfully insert");
		
		
		     
		}
	
					


	public static void viewData() {
		System.out.println("___________________________________All RECORD IS_____________________________");
		for (Student student : students) {
			if (student!=null) {
				System.out.println(" YOUR ID IS    :  " + student.getId());
				System.out.println("YOUR NAME IS   :" + student.getName());
				System.out.println("YOUR MARK'S IS :" + student.getMarks());
				System.out.println("_________________________________________________________________________");
				
			}
			
		
		}
		
		
   
	}

	public static void UpdateData() {
		System.out.println("____UPDATE DATA ");
		System.out.println("enter the id ");
		int id = Integer.parseInt(String.valueOf(scanner.nextInt()));
		System.out.println("enter the name");
		String name = scanner.nextLine();
		System.out.println("enter the Student Marks ");
		int marks = Integer.parseInt(String.valueOf(scanner.nextInt()));
		for (Student student : students) {
			student.setId(id);
			student.setMarks(marks);
			student.setName(name);
			System.out.println("Sucessfully updated your data ");

		}

	}

	public static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = scanner.nextInt();
        Student studentToDelete = null;

        for (Student s : students) {
            if (s.getId() == id) {
                studentToDelete = s;
                break;
            }
        }

        if (studentToDelete != null) {
            students.removeIf(s->s.getId()==id);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

	    }
}

