package Personnel;
import java.util.ArrayList;
public class StudentPool {
    private ArrayList<Student> students = new ArrayList<>();
    public void addStudent(Student s){
        students.add(s);
    }
    public String searchStudentNameByID(String id){
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return "ID: " + s.getId() + ", Name: " + s.getName();
            }
        }
        return "Student with ID " + id + " not found.";
    }
    public ArrayList<Student> getStudents() {
        return students;
    }
    public String displayStudentInfo() {
        if (students.isEmpty()) {
            return "No students in the list.";
        }
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < students.size()) {
            Student s = students.get(i);
            result.append("ID: ").append(s.getId())
                    .append(", Name: ").append(s.getName())
                    .append(", Score: ").append(s.getScore())
                    .append("\n");
            i++;
        }
        // เพิ่มบรรทัดแสดงจำนวนรวม
        result.append("Total students: ").append(students.size());
        return result.toString();
    }
}
