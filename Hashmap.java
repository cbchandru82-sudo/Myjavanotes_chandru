package collection;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {
    public static void main(String[] args){

        Map<Integer,String> employees = new HashMap<>();

        employees.put(101,"Chandru");
        employees.put(102,"nivetha");
        employees.put(103,"Keerthi");
        System.out.println(employees);
        employees.put(null,"Balu");
        employees.put(104,null);
        employees.put(105,null);
        employees.put(null,"valli"); //accept only one null key
        System.out.println(employees);
        System.out.println(employees.get(101));
        employees.put(105,"babu"); //replaces with latest
        System.out.println(employees);
        System.out.println(employees.hashCode());
        employees.put(103,"chandru");
        System.out.println(employees);
    }
}
