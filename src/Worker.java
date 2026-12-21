import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

public class Worker extends Thread{
	
	
	private HashMap<Integer,Student> students;
	
	
	public Worker(HashMap<Integer,Student> students) {
		this.students = students;
	}
	
	
	@Override
	public void run() {
		
	int counter = 1;
		
		while(true) {
		try {
			Thread.sleep(30000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			FileWriter fw = new FileWriter("students.txt");
			for(Student s : students.values()) {
				fw.write(s.getId()+"," + s.getName() +"," + s.getDepartment()+"," +s.getMarks() +  "\n");
			}
			fw.close();
		} catch (IOException e) {

			System.out.println("Could not save");
		}
		
		System.out.println("Auto-Saved.");
		counter++;
		
		}
	}

}

