import java.util.HashMap;

public class ThreadTest {
	public static void main(String args[]) {

		System.out.println("Main started.");
		
		HashMap<Integer,Student> students = new HashMap<>();
		
		Worker w = new Worker(students);
		w.setDaemon(true);
		w.start();
		
		try {
			Student s = new Student(1, "akash", "cse", 90);
			students.put(1, s);
		} catch (InvalidMarksException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Main ended.");

	}
}
