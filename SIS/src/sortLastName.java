import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class sortLastName 
{
    public static void sortLastName(ArrayList<Student> students) {
        Collections.sort(students, new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                String last1 = s1.getLastName().trim();
                String last2 = s2.getLastName().trim();
                return last1.compareToIgnoreCase(last2);
            }
        });

        for (Student s : students) {
            System.out.println(s.getFirstName() + " " + s.getLastName());
        }
    }
}