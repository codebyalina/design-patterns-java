package patterns.university;

public class TeleportationStrategy implements ArrivalStrategy {

    @Override
    public void arrive(String studentName) {
        System.out.println(studentName +
                " arrived by teleportation.");
    }
}
