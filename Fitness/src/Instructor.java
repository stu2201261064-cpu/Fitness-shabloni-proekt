import java.util.ArrayList;
import java.util.List;

public class Instructor implements Subject {

    private List<Observer> observers = new ArrayList<>();
    private String trainingMode;

    public void changeTrainingMode(String mode) {
        this.trainingMode = mode;

        FitnessGym.getInstance().setCurrentMode(mode);

        System.out.println("\nInstructor changed mode to: " + mode);

        notifyObservers();
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(trainingMode);
        }
    }
}