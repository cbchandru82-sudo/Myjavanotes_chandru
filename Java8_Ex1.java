package stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee {
    int emp_id;
    String emp_name;
    String emp_depart;
    Double emp_sal;

    public int getEmp_id() {
        return emp_id;
    }

    public String getEmp_name() {
        return emp_name;
    }

    public String getEmp_depart() {
        return emp_depart;
    }

    public Double getEmp_sal() {
        return emp_sal;
    }

    public Employee(int emp_id, String emp_name, String emp_depart, Double emp_sal) {
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.emp_depart = emp_depart;
        this.emp_sal = emp_sal;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "emp_id=" + emp_id +
                ", emp_name='" + emp_name + '\'' +
                ", emp_depart='" + emp_depart + '\'' +
                ", emp_sal=" + emp_sal +
                '}';
    }
}

public class Java8_Ex1 {
    public static void main(String[] args){
        List<Employee> emp = new ArrayList<>();

        Employee emp1 = new Employee(101,"Chandru","IT",75000.0);
        Employee emp2 = new Employee(102,"Nivetha","HR",60000.0);
        Employee emp3 = new Employee(103,"Hari","Admin",20000.0);
        Employee emp4 = new Employee(104,"Balu","IT",30000.0);
        Employee emp5 = new Employee(105,"valli","Manager",70000.0);
        Employee emp6 = new Employee(106,"Babu","IT",40000.0);
        emp.add(emp1);
        emp.add(emp2);
        emp.add(emp3);
        emp.add(emp4);
        emp.add(emp5);
        emp.add(emp6);
        System.out.println(emp);


        List<String> result = emp.stream()
                .filter(res -> res.getEmp_depart().equals("IT"))
                .map(Employee::getEmp_name)
                .toList();
        System.out.println(result);

        List<String> result2 = emp.stream()
                .filter(res -> res.getEmp_sal() > 50000)
                .map(Employee::getEmp_name)
                .toList();
        System.out.println(result2); // sal greater than 50000

        List<String> result3 = emp.stream()
                .map(res-> res.getEmp_name())
                .toList();
        System.out.println(result3); // collected all names using map

        List<String> result4 = emp.stream()
                .sorted(Comparator.comparing(Employee::getEmp_sal))
                .map(Employee::getEmp_name)
                .toList();
        System.out.println(result4); //sorting by emp salary


        Double result5 = emp.stream()
                .mapToDouble(Employee::getEmp_sal)
                .average()
                .orElse(0.0);
        System.out.println(result5); //calculating avg using maptodouble and average







    }

}
