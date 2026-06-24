public class Main {

    public static void main(String[] args) {

        System.out.println("===== FITNESS CENTER =====");

        Instructor instructor = new Instructor();

        Trainee ivan = new Trainee("Ivan");
        Trainee maria = new Trainee("Maria");
        Trainee georgi = new Trainee("Georgi");

        instructor.addObserver(ivan);
        instructor.addObserver(maria);
        instructor.addObserver(georgi);

        instructor.changeTrainingMode("Cardio Focus");

        System.out.println();

        TrainingProgram program =
                new TrainingProgram(new CardioStrategy());

        program.executeTraining();

        System.out.println();

        Workout workout = new BasicWorkout();

        workout = new CardioDecorator(workout);
        workout = new StrengthDecorator(workout);

        System.out.println("Customized workout:");
        System.out.println(workout.getDescription());

        System.out.println();
        System.out.println("Current gym mode: "
                + FitnessGym.getInstance().getCurrentMode());
    }
}