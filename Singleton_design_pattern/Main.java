class Logger{
    private Logger(){
        System.out.println("Logger instance created Successfully");
    }
    private static Logger instance;
    
    public static Logger getInstance(){
        if(instance == null){
            instance = new Logger();  
        } 
        return instance;
    }
    
    public void log(String message){
        System.out.println("[LOG]"+" "+message);
    }
}


public class Main
{
	public static void main(String[] args) {
	    Logger obj = Logger.getInstance();
	    obj.log("This is a log message");
	    Logger obj1 = Logger.getInstance();
	    obj.log("This is a1 log message");
	    Logger obj2 = Logger.getInstance();
	    obj.log("This is a2 log message");
	}
}