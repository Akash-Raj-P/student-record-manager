import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Person> people = new ArrayList<>();
		people.add(new Student(1, "anand", "aiml", 81));
		people.add(new Student(2, "balaji", "ece", 31));
		people.add(new Teacher(3, "Akash", "CS", "maths"));
		

		HashMap<Integer,Person> map = new HashMap<>();
		for(Person p : people) {
			map.put(p.getId(),p);
		}
//		map.put(2, new Teacher(2, "Zed", "CS", "physics"));
//		map.get(2).display();   // 2 | Zed | CS | Teaches :physics
//		
		
		Person found = map.get(2);
		found.display();
		
		System.out.println(map.containsKey(1));
		System.out.println(map.get(100));
		
		if (map.containsKey(99)) {
			map.get(99).display();
		} else {
			System.out.println("Student not found");
		}
		
		HashSet<String> departments = new HashSet<>();
		departments.add("CS");
		departments.add("AIML");
		departments.add("CS");

		System.out.println(departments.size());
		System.out.println(departments);
		System.out.println(departments.add("CS"));
		
		//map.get(99).display();
		

		//System.out.println("Total: " + people.size());
		

	}

}
