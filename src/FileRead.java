import java.util.Scanner;
import java.io.*;

public class FileRead {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Scanner reader = new Scanner(new File("students.txt"));

			while(reader.hasNextLine()) {
				String line = reader.nextLine();
				try {
					System.out.println(line);


					String[] details = line.split(",");
					int id = Integer.parseInt(details[0]);
					double marks = Double.parseDouble(details[3]);
					Student s = new Student(id,details[1],details[2],marks);
					s.display();
				}catch (InvalidMarksException e) {
					// TODO Auto-generated catch block

					System.out.println(e.getMessage());

				}catch(NumberFormatException e){
					System.out.println("skipping the bad line.");
				}catch(ArrayIndexOutOfBoundsException e) {
					System.out.println("skipping the bad line (missing details). ");
				}


				//				System.out.println(id+1);
				//				System.out.println(details[1]);
				//				System.out.println(details[2]);
				//				System.out.println(marks+1);

			}
			reader.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File not found");
		} 
	}

}
