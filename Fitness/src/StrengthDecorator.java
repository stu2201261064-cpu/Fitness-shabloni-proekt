public class StrengthDecorator extends WorkoutDecorator {

    public StrengthDecorator(Workout workout) {
        super(workout);
    }

    @Override
    public String getDescription() {
        return workout.getDescription() +
                " + Strength exercises";
    }
}