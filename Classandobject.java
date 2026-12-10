package oops;

class example {

    int employee_id;
    String employee_name;
    double employee_salary;

    void display(){
        System.out.println(employee_id);
        System.out.println(employee_name);
        System.out.println(employee_salary);
    }
}

public class Classandobject {
    public static void main(String[] args) {

        example employee = new example();

        employee.employee_id = 1234;
        employee.employee_name = "Chandru";
        employee.employee_salary = 50000;

        employee.display();

    }
}