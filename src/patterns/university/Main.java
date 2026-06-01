package patterns.university;

public class Main {
    public static void main(String[] args) {

        Student wunderkind = new WunderkindStudent(
                "Ivan",
                new RunningWithJumpingStrategy()
        );

        Student fitnessManiac = new FitnessManiacStudent(
                "Georgi",
                new TeleportationStrategy()
        );

        Student luckyGuy = new LuckyStudent(
                "Petar",
                new SleepingInBusStrategy()
        );

        University university = University.getInstance();

        university.conductExam(wunderkind);
        System.out.println();

        university.conductExam(fitnessManiac);
        System.out.println();

        university.conductExam(luckyGuy);
    }
}