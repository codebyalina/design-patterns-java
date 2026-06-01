package patterns.university;

public class BasicStudentParticipant implements StudentParticipant {

    private final Student student;

    public BasicStudentParticipant(Student student) {
        this.student = student;
    }

    @Override
    public void showAbilities() {
        System.out.println(student.getName()
                + " is taking the exam.");
    }
}