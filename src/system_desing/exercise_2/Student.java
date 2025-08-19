package system_desing.exercise_2;

public abstract class Student {
    private String name;
    private int id;

    public Student(String name, int id){
        this.name=name;
        this.id=id;
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    Course course = new Course("FirstCourse",15);

    public void enroll(Course course){

    }

}
