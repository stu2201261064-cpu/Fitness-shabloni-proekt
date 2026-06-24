public class Trainee implements Observer {

    private String name;

    public Trainee(String name) {
        this.name = name;
    }

    @Override
    public void update(String trainingMode) {
        System.out.println(name +
                " received notification: New training mode -> "
                + trainingMode);
    }
}