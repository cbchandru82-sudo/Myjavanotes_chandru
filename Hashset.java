package collection;

import java.util.HashSet;
import java.util.Set;

public class Hashset {
    public static void main(String[] args){
        Set<String> employees = new HashSet<>();
        employees.add("chandru");
        employees.add("nivetha");
        employees.add("chandru");
        employees.add("keerthi");
        System.out.println(employees);
        System.out.println(employees.size());
        employees.remove("nivetha");
        System.out.println(employees);
    }



}
