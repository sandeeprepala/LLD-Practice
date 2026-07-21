/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
interface Notification{
    void send();
}
class Email implements Notification{
    public void send(){
        System.out.println("This is email service");
    }
}
class SMS implements Notification{
    public void send(){
        System.out.println("This is SMS Service");
    }
}

class NotificationFactory{
    public static Notification createNotification(String type){
        if(type.equals("Email")){
            return new Email();
        }else if(type.equals("SMS")){
            return new SMS();
        }else{
            throw new IllegalArgumentException("Invalid Service");
        }
    }
}

public class Factory
{
	public static void main(String[] args) {
		Notification obj1 = NotificationFactory.createNotification("SMS");
		obj1.send();
		Notification obj2 = NotificationFactory.createNotification("Email");
		obj2.send();
	}
}