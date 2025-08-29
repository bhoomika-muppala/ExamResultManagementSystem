public class Result {
    private int id;
    private String studentName;
    private String subject;
    private int marks;
    private String grade;

    public Result(String studentName, String subject, int marks, String grade) {
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.grade = grade;
    }

    public Result(int id, String studentName, String subject, int marks, String grade) {
        this.id = id;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getStudentName() { return studentName; }
    public String getSubject() { return subject; }
    public int getMarks() { return marks; }
    public String getGrade() { return grade; }
}
