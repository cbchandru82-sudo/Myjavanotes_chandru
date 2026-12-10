package collection;

import java.util.HashMap;
import java.util.Map;

class Employees {
    String Employee_name;
    String Employee_Department;
    Double Employee_salary;

    public String getEmployee_name() {
        return Employee_name;
    }

    public void setEmployee_name(String employee_name) {
        Employee_name = employee_name;
    }

    public String getEmployee_Department() {
        return Employee_Department;
    }

    public void setEmployee_Department(String employee_Department) {
        Employee_Department = employee_Department;
    }

    public Double getEmployee_salary() {
        return Employee_salary;
    }

    public void setEmployee_salary(Double employee_salary) {
        Employee_salary = employee_salary;
    }


    public Employees(String employee_name, String employee_Department, Double employee_salary) {

        this.Employee_name = employee_name;
        this.Employee_Department = employee_Department;
        this.Employee_salary = employee_salary;
    }

    @Override
    public String toString() {
        return "Employees{" +
                ", Employee_name='" + Employee_name + '\'' +
                ", Employee_Department='" + Employee_Department + '\'' +
                ", Employee_salary=" + Employee_salary +
                '}';
    }
}

public class Hashmapexample {
        public static void main(String[] args) {
            /*Map<Integer, String> employees = new HashMap<>();
            Employees obj = new Employees(101, "chandru", "IT", 50000.0);
            employees.put(obj.Employee_ID, obj.toString());
            System.out.println(employees);*/

            Map<Integer,Employees> employeesMap = new HashMap<>();

            Employees obj = new Employees("chandru","IT", 50000.0);
            Employees obj1 = new Employees("nivetha","Support", 65000.0);
            Employees obj2 = new Employees("Keerthi","Admin", 90000.0);
            Employees obj3 = new Employees("balu","IT", 89000.0);


            employeesMap.put(101, obj);
            employeesMap.put(102, obj1);
            employeesMap.put(103, obj2);
            employeesMap.put(104, obj3);

            System.out.println(employeesMap);

            System.out.println(employeesMap.get(102));
            obj2.setEmployee_salary(10000.0);
            
            System.out.println(employeesMap.get(103));

            employeesMap.forEach((key,Employees)->{
                System.out.println("Employee_ID:" + key + "\nEmployee_Name:" +Employees.getEmployee_name() + "\nEmployee_Department:" +  Employees.getEmployee_Department() + "\nEmployee_Salary:" + Employees.getEmployee_salary());
                System.out.println("");
            });
        }
    }

