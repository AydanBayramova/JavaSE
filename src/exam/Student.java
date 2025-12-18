package exam;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student {

    private Integer id;
    private String name;
    private List<Exam> exams=new ArrayList<>();

    public Student(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Student(String name) {

        this.name = name;
    }

    public Student() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Exam> getExams() {
        return exams;
    }

    public void setExams(List<Exam> exams) {
        this.exams = exams;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", exams=" + exams +
                ", avargeScore" + calculateAverageScore()+
                ", PASS/FAIL status "+ isPassed() +
                '}';
    }


    public void addExam(Exam exam) {
        exams.add(exam);
    }

    public double calculateAverageScore() {
        double avarege = 0.0;
        if (!exams.isEmpty()) {
            for (Exam exam : exams) {
                avarege += exam.getScore();
            }
            return avarege / exams.size();
        }
        return 0;
    }
    public boolean hasPassedAllExams(){
     if (!exams.isEmpty()){
         for (Exam exam : exams) {
             if (exam.isPassed()){
                 return true;
             }
         }
     }
     return false;
    }
    public boolean isPassed(){
        if (calculateAverageScore()>=60 && hasPassedAllExams()){
            return true;
        }
        return false;
    }
}
