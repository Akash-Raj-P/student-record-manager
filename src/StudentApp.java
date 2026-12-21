import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.*;

public class StudentApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Integer,Student> students = new HashMap<>();


		Scanner scan = new Scanner(System.in);

		boolean running = true;

		try {
			Scanner reader = new Scanner(new File("students.txt"));

			while(reader.hasNextLine()) {


				String line = reader.nextLine();


				try {

					String[] details = line.split(",");
					int id = Integer.parseInt(details[0]);
					double marks = Double.parseDouble(details[3]);



					Student s =new Student(id,details[1],details[2],marks);
					students.put(id,s);

				}catch (InvalidMarksException e) {

					System.out.println(e.getMessage());
				}catch(NumberFormatException e) {
					System.out.println("Skipping the bad lines.");
				}catch(ArrayIndexOutOfBoundsException e) {
					System.out.println("Skipping bad line (missing details).");
				}
			}

			reader.close();
		} catch (FileNotFoundException e) {

			System.out.println("No Saved File Yet.");
		} 

		Worker w = new Worker(students);
		w.setDaemon(true);
		w.start();
		
		while(running) {

			try {

				System.out.println("1.Add , 2.View all , 3.Search , 4.Delete , 5.Exit ");

				System.out.print("Choice: ");
				int choice = scan.nextInt();



				switch(choice) {
				case 1 : {
					System.out.println("Student ID :"); 
					int id = scan.nextInt();
					scan.nextLine();



					if(!students.containsKey(id)) {
						System.out.println("Student Name :"); 
						String name = scan.nextLine();

						System.out.println("Student Department :"); 
						String department  = scan.nextLine();

						System.out.println("Student Marks :"); 
						double marks  = scan.nextDouble();

						Student s1 = new Student(id,name,department,marks);


						students.put(id, s1);
						System.out.println("Added");
					}else {

						System.out.println("ID already Exists");
					}


				}

				break;




				case 2 : {
					for(Student s : students.values()) {
						s.display();
					}
				}
				break;


				case 3 :{

					System.out.println("ID to Search : ");
					int searchId = scan.nextInt();

					if(students.containsKey(searchId)) {

						Student found  = students.get(searchId);
						found.display();

						// students.get(searchId).display();
					}else {
						System.out.println("Student Not Found");
					}	
				}

				break;

				case 4 :{
					System.out.println("ID to Delete :"); 
					int deleteId = scan.nextInt();

					if(students.containsKey(deleteId)) {
						students.remove(deleteId);
						System.out.println("Student Was Deleted Successfully");
					}else {
						System.out.println("Student Not Found");
					}
				}
				break;

				case 5 : System.out.println("Bye"); 
				System.out.println("saving.....");

				try {
					FileWriter fw = new FileWriter("students.txt");
					for(Student s : students.values()) {
						fw.write(s.getId()+"," + s.getName() +"," + s.getDepartment()+"," +s.getMarks() +  "\n");
					}
					fw.close();
				} catch (IOException e) {

					System.out.println("Could not save");
				}

				running = false; break;

				default : System.out.println("Invalid choice");
				}

			}catch(InputMismatchException e) {
				System.out.println("Please enter numbers only");
				scan.nextLine();
			}catch(InvalidMarksException e) {
				System.out.println(e.getMessage());
			}
		}
	}
}


