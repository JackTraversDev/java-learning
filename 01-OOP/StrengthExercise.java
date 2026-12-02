public class StrengthExercise extends Exercise{
    private double weight;
    private int reps;
    
    public StrengthExercise(String name, String muscleGroup, double weight, int reps){
        super(name, muscleGroup);
        this.weight = weight;
        this.reps = reps;
    }

    public double getWeight(){
        return this.weight;
    }

    public int getReps(){
        return this.reps;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.printf("Weight: %.2fkg \n", this.weight);
        System.out.printf("Reps: %d\n", this.reps);
    }

    @Override
    public String getExerciseType(){
        return "Strength";
    }
}
