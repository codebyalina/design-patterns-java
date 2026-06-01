package patterns.university;

public class TelepathyDecorator extends AbilityDecorator {

    public TelepathyDecorator(StudentParticipant participant) {
        super(participant);
    }

    @Override
    public void showAbilities() {
        super.showAbilities();
        System.out.println("Superpower: Telepathy");
    }
}