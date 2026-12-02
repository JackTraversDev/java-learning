public abstract class Exercise {
    private String name;
    private String muscleGroup;

    public Exercise(String name, String muscleGroup){
        this.name = name;
        this.muscleGroup = muscleGroup;
    }

    public String getName(){
        return this.name;
    }

    public String getMuscleGroup(){
        return this.muscleGroup;
    }

    public void displayInfo(){
        System.out.println("Excercise: " + this.name);
        System.out.println("Muscle Group: " + this.muscleGroup);
    }

    public abstract String getExerciseType();
}
