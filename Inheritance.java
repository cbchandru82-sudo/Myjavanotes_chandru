package oops;

class Employee {

    void login(){
        System.out.println("employee logined");
    }
}

class Manager extends Employee{

    void manager(){
        System.out.println("Approved leave");
    }
}

public class Inheritance {
    public static void main(String[] args){
        Manager obj = new Manager();
        obj.manager();
        obj.login();
    }
}