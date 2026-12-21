 
public class Student extends Person implements Gradable{

	private double marks; 
	
	public double  getMarks() {
		return marks;
	}
	
	public void setMarks(double marks) throws InvalidMarksException{
		if(marks>=0 && marks<=100) {
			this.marks = marks;
		}else {
			throw new InvalidMarksException("The marks must be in between 0-100");
		}
	}
	
	@Override
	public String getGrade() {
		if(marks>=90) {
			return "A";
		}else if(marks>=75) {
			return "B";
		}else if(marks>=50) {
			return "C";
		}
		else return "F";
		
	}
	
	@Override
	public void display() {
		System.out.println(getId() +" | " + getName()  +" | " + getDepartment() + " | " + marks);
	}

	public Student(int id,String name ,String department,double marks) throws InvalidMarksException{
		super(id,name,department);
		setMarks(marks);
		
	}
	
}
