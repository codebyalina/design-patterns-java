package patterns.university;

public class FastWritingDecorator extends AbilityDecorator {

    public FastWritingDecorator(StudentParticipant participant) {
        super(participant);
    }

    @Override
    public void showAbilities() {
        super.showAbilities();
        System.out.println("Superpower: Fast Writing");
    }
}
