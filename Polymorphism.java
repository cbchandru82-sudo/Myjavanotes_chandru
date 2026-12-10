package oops;

class calculator{
    int add(int a,int b){
        return(a+b);
    }

    int add(int a, int b, int c){
        return(a+b+c);
    }
}

class calculator2 extends calculator{

    int add(int a, int b){
        return(a*b);
    }
}

public class Polymorphism {
    public void main(String[] args){
        calculator obj = new calculator();
        System.out.println(obj.add(2,4));
        System.out.println(obj.add(5,6,7));

        calculator obj1 = new calculator2();
        System.out.println(obj1.add(3,4));
    }

}
