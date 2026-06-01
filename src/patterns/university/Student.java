package patterns.university;

public abstract class Student {

    private final String name;
    private final ArrivalStrategy arrivalStrategy;

    protected Student(String name, ArrivalStrategy arrivalStrategy) {
        this.name = name;
        this.arrivalStrategy = arrivalStrategy;
    }

    public String getName() {
        return name;
    }

    public void arrive() {
        arrivalStrategy.arrive(name);
    }
}
