import java.util.Vector;

public class Student extends Person {
	private String _studentNumber;
	private Vector<Enrollment> _enrollments = new Vector<Enrollment>();
	private StudyGroup _group;

	public void viewCourses() {
		throw new UnsupportedOperationException();
	}

	public void viewGrades() {
		throw new UnsupportedOperationException();
	}
}