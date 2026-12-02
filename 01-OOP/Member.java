public class Member {
    // Name and Age are both attributes (or fields)
    // We use the keyword private to prevent other classes from directly accessing them
    private String name;
    private int age;

    public Member(String name, int age){ // Contstructor initialises an object when it is created
        // Constructor has the same name as the class
        // Has no return type, not even void
        this.name = name; // this.name refers to THIS objects attribute | Name refers to the parameter passed into the constructor
        this.age = age;
    }

    public String getName(){ // A getter is a method that returns a value | This returns a String
        return this.name; 
    }

    public void setName(String name){ // This is a setter, returns nothing but changes a value.
        this.name = name;
    }
}
