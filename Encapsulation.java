package oops;

class Example1 {

    private double salary;

    public double getSalary(){
        return salary;
    }

    public void setSalary(double salary){

        if(salary>1000){
            this.salary=salary;
        }else{
            System.out.println("invalid salary");
        }


    }
}
public class Encapsulation {
    public static void main(String[] args) {
        Example1 employee = new Example1();
        //employee.salary = 70000;
        employee.setSalary(50000);
        System.out.println(employee.getSalary());
        //System.out.println(employee.salary);

        Example1 employee1 = new Example1();

        employee1.setSalary(500);
        System.out.println(employee1.getSalary());
    }
}

