package inheritance_homework.exercise_1;

public class Child extends Parent{
    void showMessage() {
        super.showMessage();
        System.out.println("Hello Child class");
    }

    public static void main(String[] args) {
        Child p = new Child();
        p.showMessage();

    }
}
