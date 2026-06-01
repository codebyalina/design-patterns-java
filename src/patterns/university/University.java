package patterns.university;

public class University {

    private static final University INSTANCE = new University();

    private University() {
    }

    public static University getInstance() {
        return INSTANCE;
    }

    public void conductExam(Student student) {

        student.arrive();

        Task task = TaskFactory.createTask(student);

        System.out.println(student.getName()
                + " received task: "
                + task.getDescription());

        StudentParticipant participant = new BasicStudentParticipant(student);

        if (student instanceof WunderkindStudent) {
            participant = new SuperConcentrationDecorator(participant);
        } else if (student instanceof FitnessManiacStudent) {
            participant = new FastWritingDecorator(participant);
        } else {
            participant = new TelepathyDecorator(participant);
        }

        participant.showAbilities();
    }
}
