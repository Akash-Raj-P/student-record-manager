import java.io.FileWriter;
import java.io.IOException;

public class FileTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			FileWriter fw = new FileWriter("students.txt");
			fw.write("1,akash,cse,90.0\n");
			fw.write("2,raj,cse,500\n");
			fw.write("3,dhruv,cse,75\n");
			
			fw.write("hello\n");
			fw.write("5,x\n");
			fw.close();
		} catch (IOException e) {

			System.out.println("Couldnt open the file.");
		}

	}

}
