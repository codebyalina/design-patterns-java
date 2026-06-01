package patterns.university;

public abstract class AbilityDecorator implements StudentParticipant {

    protected final StudentParticipant participant;

    protected AbilityDecorator(StudentParticipant participant) {
        this.participant = participant;
    }

    @Override
    public void showAbilities() {
        participant.showAbilities();
    }
}
