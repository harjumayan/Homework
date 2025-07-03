//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        City Yerevan = new City();
        Yerevan.code = 'y';
        Yerevan.population = 11000000;

        City Moscow = new City();
        Moscow.code = 'M';
        Moscow.population = 11000000;

        City New_York = new City();
        New_York.code = 'N';
        New_York.population = 11000000;

        City Paris = new City();
        Paris.code = 'P';
        Paris.population = 11000000;


        Rectangle rectangle=new Rectangle();
        rectangle.width=14;
        rectangle.length=5;

        int area = rectangle.calculateArea();
        System.out.println(area);

        Employee Armen=new Employee();
        Armen.departmentNumber=1;
        Armen.age=25;
        Employee Saqo=new Employee();
        Saqo.departmentNumber=2;
        Saqo.age=39;
        Employee Ruzan=new Employee();
        Ruzan.departmentNumber=1;
        Ruzan.age=25;

        Car BMW=new Car();
        BMW.model="Bmw";
        BMW.modelNumber="M8";
        BMW.color="matte green";


        Car RollceRoyce=new Car();
        BMW.model="RollceRoyce";
        BMW.modelNumber="Phantom";
        BMW.color="matte black";
    }
}