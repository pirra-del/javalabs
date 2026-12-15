import java.util.Comparator;
import java.util.List;

public class StudentSort implements Sorting<Student> {

    
    private void insertionSort(List<Student> list, Comparator<Student> cmp) {
        for (int i = 1; i < list.size(); i++) {
            Student el = list.get(i);
            int j;
            for (j = i - 1; j >= 0; j--) {
                Student left = list.get(j);
                if (cmp.compare(el, left) < 0) {
                    list.set(j + 1, left);
                } else break;
            }
            list.set(j + 1, el);
        }
    }

    @Override
    public void sort(List<Student> students) {
        if (students.size() <= 1) return;

        
        insertionSort(students, Comparator.comparingInt(Student::getAge));

        
        insertionSort(students, Comparator.comparing(Student::getName));
    }
}
