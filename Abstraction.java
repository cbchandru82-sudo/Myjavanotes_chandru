package oops;

interface  Notificationservice{
    void sendNotification();
}

class SmsNotify implements Notificationservice{


    @Override
    public void sendNotification() {
        System.out.println("SMS sent");
    }
}

class Emailnotify implements Notificationservice{

    @Override
    public void sendNotification() {
        System.out.println("Email sent");
    }
}

public class Abstraction {
    public static void main(String[] args){
        SmsNotify obj = new SmsNotify();
        Emailnotify obj1 = new Emailnotify();
        obj.sendNotification();
        obj1.sendNotification();
    }
}
