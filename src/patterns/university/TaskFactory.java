package patterns.university;

public final class TaskFactory {

    private TaskFactory() {
    }

    public static Task createTask(Student student) {

        if (student instanceof WunderkindStudent) {
            return new FunTask();
        }

        if (student instanceof FitnessManiacStudent) {
            return new ConfusingTask();
        }

        return new EasyTask();
    }
}
