import java.util.ArrayList;
import java.util.Iterator;

public class Contacts implements Iterable<Student> {
    private ArrayList<Student> students = new ArrayList<>();

    public Contacts() {

    }

    public void addStudent(Student a) {
        students.add(a);
    }

    @Override
    public Iterator<Student> iterator() {
        return students.iterator();
    }





    @Override
    public String toString() {
        return "ClassRoom{" +
                "students=" + students +
                '}';
    }
}
