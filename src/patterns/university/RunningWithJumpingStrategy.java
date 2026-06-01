package patterns.university;

public class RunningWithJumpingStrategy implements ArrivalStrategy {

    @Override
    public void arrive(String studentName) {
        System.out.println(studentName +
                " arrived by running and jumping.");
    }
}
