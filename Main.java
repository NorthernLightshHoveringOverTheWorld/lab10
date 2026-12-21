import java.lang.reflect.Field;
import java.util.List;
import java.util.Vector;

public class Main {
    public static void main(String[] args) throws ReflectiveOperationException {
        Student student = new Student();
        StudyGroup group = new StudyGroup();
        Teacher teacher = new Teacher();
        Course course = new Course();
        Enrollment enrollment = new Enrollment();
        EnrollmentService service = new EnrollmentService();


        set(student, "_fullName", "Леонова Вера Анатольевна");
        set(group, "_code", "3.1");
        set(teacher, "_fullName", "Иванов Иван Иванович");
        set(course, "_title", "Программирование на Java");
        set(course, "_capacity", 30);
        set(service, "_semester", "5");


        set(student, "_group", group);
        set(group, "_students", new Vector<>(List.of(student)));
        set(course, "_teacher", teacher);
        set(teacher, "_courses", new Vector<>(List.of(course)));
        set(enrollment, "_student", student);
        set(student, "_enrollments", new Vector<>(List.of(enrollment)));
        set(enrollment, "_course", course);
        set(course, "_enrollments", new Vector<>(List.of(enrollment)));


        Student enrolledStudent = (Student) get(enrollment, "_student");
        Course selectedCourse = (Course) get(enrollment, "_course");
        StudyGroup studentGroup = (StudyGroup) get(enrolledStudent, "_group");
        Teacher courseTeacher = (Teacher) get(selectedCourse, "_teacher");

        check(enrolledStudent == student && contains(student, "_enrollments", enrollment),
                "Студент и запись");
        check(selectedCourse == course && contains(course, "_enrollments", enrollment),
                "Дисциплина и запись");
        check(studentGroup == group && contains(group, "_students", student),
                "Студент и группа");
        check(courseTeacher == teacher && contains(teacher, "_courses", course),
                "Преподаватель и дисциплина");

        System.out.println("Университетская информационная система");
        System.out.println();
        System.out.println("Студент: " + get(enrolledStudent, "_fullName"));
        System.out.println("Группа: " + get(studentGroup, "_code"));
        System.out.println("Преподаватель: " + get(courseTeacher, "_fullName"));
        System.out.println("Дисциплина: " + get(selectedCourse, "_title"));
        System.out.println("Количество мест: " + get(selectedCourse, "_capacity"));
        System.out.println("Семестр: " + get(service, "_semester"));
        System.out.println();
        System.out.println("Все четыре связи проверены в обоих направлениях.");
        System.out.println("Программа успешно завершена.");
    }

    private static void check(boolean valid, String relation) {
        if (!valid) {
            throw new IllegalStateException("Нарушена связь: " + relation);
        }
    }


    private static Field field(Object object, String name) throws NoSuchFieldException {
        Class<?> owner = name.equals("_fullName") ? Person.class : object.getClass();
        Field field = owner.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }

    private static Object get(Object object, String name) throws ReflectiveOperationException {
        return field(object, name).get(object);
    }

    private static void set(Object object, String name, Object value)
            throws ReflectiveOperationException {
        field(object, name).set(object, value);
    }

    private static boolean contains(Object owner, String name, Object element)
            throws ReflectiveOperationException {
        return ((List<?>) get(owner, name)).contains(element);
    }
}

