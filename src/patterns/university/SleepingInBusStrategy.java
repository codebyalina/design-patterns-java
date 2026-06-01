package patterns.university;

public class SleepingInBusStrategy implements ArrivalStrategy {

    @Override
    public void arrive(String studentName) {
        System.out.println(studentName +
                " arrived after sleeping in the bus.");
    }
}
