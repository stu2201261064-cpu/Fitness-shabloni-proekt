public class FitnessGym {
    private static FitnessGym instance;

    private String currentMode;

    private FitnessGym() {
        currentMode = "Standard Program";
    }

    public static FitnessGym getInstance() {
        if (instance == null) {
            instance = new FitnessGym();
        }
        return instance;
    }

    public String getCurrentMode() {
        return currentMode;
    }

    public void setCurrentMode(String currentMode) {
        this.currentMode = currentMode;
    }
}