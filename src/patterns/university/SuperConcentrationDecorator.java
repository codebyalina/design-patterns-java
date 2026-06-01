package patterns.university;

public class SuperConcentrationDecorator extends AbilityDecorator {

    public SuperConcentrationDecorator(StudentParticipant participant) {
        super(participant);
    }

    @Override
    public void showAbilities() {
        super.showAbilities();
        System.out.println("Superpower: Super Concentration");
    }
}
