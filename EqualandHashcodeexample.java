package oops;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Employe{
    int employee_id;
    String employee_name;

    public Employe(int employee_id, String employee_name) {
        this.employee_id = employee_id;
        this.employee_name = employee_name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employe employe = (Employe) o;
        return employee_id == employe.employee_id && Objects.equals(employee_name, employe.employee_name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employee_id, employee_name);
    }
}

public class EqualandHashcodeexample {
    public static void main(String[] args){
        Employe emp1 = new Employe(101, "Rahul");
        Employe emp2 = new Employe(101, "Rahul");
        Employe emp3 = new Employe(102, "Priya");

        Set<Employe> employees = new HashSet<>();
        employees.add(emp1);
        employees.add(emp2);
        employees.add(emp3);

        System.out.println(employees.size());
    }
}
