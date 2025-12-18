package studentManager;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();
    private Integer nextId = 1;

    public void addStudent(String name, String group, Double score) {
        Student student = new Student();
        student.setActive(true);
        student.setId(nextId++);
        student.setName(name);
        student.setGroup(group);
        student.setAverageScore(score);
        students.add(student);
    }

    public void removeStudent(Integer id) {
        Student student = getStudentById(id);
        if (student != null) {
            students.remove(student);
        } else {
            System.out.println("Student not found");
        }
    }

    public void updateStudent(int id, String newName, String newGroup, double newScore) {
        Student student = getStudentById(id);
        if (student != null) {
            student.setName(newName);
            student.setGroup(newGroup);
            student.setAverageScore(newScore);
        }
    }

    private Student getStudentById(Integer id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }

    public void deactivateStudent(Integer id) {
        Student student = getStudentById(id);
        if (student != null) {
            student.setActive(false);
            System.out.println("Student deactivated");
        }
    }

    public List<Student> search(String keyword) {
        ArrayList<Student> students1 = new ArrayList<>();
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                    student.getGroup().toLowerCase().contains(keyword.toLowerCase())) {
                students1.add(student);
            }
        }
        return students1;
    }

    public List<Student> showAll() {
        return students;
    }

    public void clearAll() {
        students.clear();
    }

    public Student findStudentById(Integer id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }
}
