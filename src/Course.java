import java.util.Vector;

public class Course {
	private String _title;
	private int _capacity;
	private Vector<Enrollment> _enrollments = new Vector<Enrollment>();
	private Teacher _teacher;

	public boolean hasSeat() {
		throw new UnsupportedOperationException();
	}
}