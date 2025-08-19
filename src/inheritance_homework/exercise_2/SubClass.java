package inheritance_homework.exercise_2;

public class SubClass extends SuperClass{
    String message ="Hello SubClass class";

    public static void main(String[] args) {
        SubClass subClass= new SubClass();
        System.out.println(subClass.getMessage());
        System.out.println(subClass.message);
    }
}
