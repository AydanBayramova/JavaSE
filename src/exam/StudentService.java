package exam;

import java.util.ArrayList;

public class StudentService {
    ArrayList<Student> arrayList = new ArrayList<>();
    private Integer nextId = 1;

    public void addStudent(Student student) {
        Student student1 = new Student();
        student1.setId(nextId++);
        student1.setName(student.getName());
        student1.setExams(student.getExams());
        arrayList.add(student1);
    }
    public Student findStudentById(int id){
        for (Student student:arrayList){
            if (student.getId().equals(id)){
              return arrayList.get(id);
            }
        }
        return null;
    }
    public Student findTopStudent(){
        double averageTarget=0;
        Integer id=0;
     if (!arrayList.isEmpty()){
         for (Student student:arrayList){
             id = student.getId();
             double averageScore = student.calculateAverageScore();
             if (averageScore>averageTarget){
                 averageTarget=averageScore;
             }
         }
         return arrayList.get(id);
     }
     else {
         return null;
     }

    }
    public void printStudentsWithStatus(){
        for (Student student:arrayList){
            if (student.isPassed()){
                System.out.println(student.getName()+"PASS");
            }else {
                System.out.println(student.getName()+"FAIL");
            }
        }
    }

}
