package collection;

import java.util.ArrayList;
import java.util.List;

public class Arraylist {
    public static void main(String[] args){
        List<String> employees = new ArrayList<>();

        employees.add("Chandru");
        employees.add("nivetha");
        employees.add("keerthi");
        System.out.println(employees);
        employees.add(1,"DAD");
        System.out.println(employees);
        employees.remove(3);
        System.out.println(employees);
        System.out.println(employees.contains("dad")); // case sensitive
        System.out.println((employees.get(1)));


    }
}
