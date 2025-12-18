package exam;

public class Exam {
    private Student student;
    private String subject;
    private Integer score;

    public Exam(Student student, String subject, Integer score) {
        this.student = student;
        this.subject = subject;
        this.score = score;
    }

    public Exam(String subject, Integer score) {
        this.subject = subject;
        this.score = score;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public boolean isPassed() {
        if (score >= 50) {
            return true;
        }
        return false;
    }

}
