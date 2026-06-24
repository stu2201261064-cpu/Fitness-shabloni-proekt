public class CardioDecorator extends WorkoutDecorator {

    public CardioDecorator(Workout workout) {
        super(workout);
    }

    @Override
    public String getDescription() {
        return workout.getDescription() +
                " + Cardio exercises";
    }
}