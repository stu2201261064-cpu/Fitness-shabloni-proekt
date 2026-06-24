public abstract class WorkoutDecorator implements Workout {

    protected Workout workout;

    public WorkoutDecorator(Workout workout) {
        this.workout = workout;
    }
}