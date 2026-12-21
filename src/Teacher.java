import java.util.Vector;

public class Teacher extends Person {
	private String _department;
	private Vector<Course> _courses = new Vector<Course>();

	public void viewRoster() {
		throw new UnsupportedOperationException();
	}

	public void assignGrade() {
		throw new UnsupportedOperationException();
	}
}