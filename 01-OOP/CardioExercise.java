public class CardioExercise extends Exercise{
    private int duration;
    private double distance;

    public CardioExercise(String name, String muscleGroup, int duration, double distance){
        super(name, muscleGroup);
        this.duration = duration;
        this.distance = distance;
    }
    public int getDuration(){
        return this.duration;
    }

    public double getDistance(){
        return this.distance;
    }

    @Override 
    public void displayInfo(){
        super.displayInfo();
        System.out.printf("Duration: %d minutes\n", this.duration);
        System.out.printf("Distance: %.1fkm\n", this.distance);
    }

    @Override
    public String getExerciseType(){
        return "Cardio";
    }
}
