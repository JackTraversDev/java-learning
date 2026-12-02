

public class Main{
    public static void main(String[] args){
        // Member member1 = new Member("Jack", 19);



        

        // System.out.println(benchPress.getMuscleGroup());
        // System.out.println(benchPress.getReps());
        // System.out.println(benchPress.getWeight());
        // System.out.println(benchPress.getName());


        Exercise benchPress = new StrengthExercise("Bench Press", "Chest", 80, 8);
        Exercise deadlift = new StrengthExercise("DeadLift", "Back", 130, 6);

        Exercise treadmill = new CardioExercise("Treadmill", "Legs", 30, 5.0);
        Exercise walking = new CardioExercise("Walking", "Legs", 40, 3.0);

        Exercise[] exercises = {benchPress, deadlift, treadmill, walking};

        for(Exercise exercise : exercises){
            exercise.displayInfo();
            System.out.println("Type: " + exercise.getExerciseType());
        }

        

    }
}