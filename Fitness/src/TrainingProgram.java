public class TrainingProgram {

    private TrainingStrategy strategy;

    public TrainingProgram(TrainingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(TrainingStrategy strategy) {
        this.strategy = strategy;
    }

    public void executeTraining() {
        strategy.train();
    }
}