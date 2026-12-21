
public class Teacher extends Person {
	
	private String subject;
	
	public String getSubject() {
		return subject;
		
	}
	
	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	public Teacher(int id,String name ,String department ,String subject) {
		super(id,name,department);
		this.subject = subject;
	}
	
	@Override
	public void display() {
		System.out.println(getId() +" | " + getName()  +" | " + getDepartment() + " | Teaches :" + subject);
	}
}
