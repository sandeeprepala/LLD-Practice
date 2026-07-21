interface Car{
    void drive();
}
class Nexa implements Car{
    public void drive(){
        System.out.println("This is Nexa Tata car");
    }
}
class Tiago implements Car{
    public void drive(){
        System.out.println("This is Tiago Tata car");
    }
}
class Fortuner implements Car{
    public void drive(){
        System.out.println("This is Fortuner Toyota car");
    }
}

class Innova implements Car{
    public void drive(){
        System.out.println("This is Innova Toyota car");
    }
}

interface CarFactory{
    Car createCar(String model);
}

class TataFactory implements CarFactory{
    public Car createCar(String model){
        if(model.equals("Nexa")){
            return new Nexa();
        }else if(model.equals("Tiago")){
            return new Tiago();
        }
        throw new IllegalArgumentException("Invalid Model");
    }
}

class ToyotaFactory implements CarFactory{
    public Car createCar(String model){
        if(model.equals("Fortuner")){
            return new Fortuner();
        }else if(model.equals("Innova")){
            return new Innova();
        }
        throw new IllegalArgumentException("Invalid Model");
    }
}

public class Main
{
	public static void main(String[] args) {
		CarFactory tataFactory = new TataFactory();
		Car nexa = tataFactory.createCar("Nexa");
		nexa.drive();
		Car tiago = tataFactory.createCar("Tiago");
		tiago.drive();
		CarFactory toyotaFactory = new ToyotaFactory();
		Car fortuner = toyotaFactory.createCar("Fortuner");
		fortuner.drive();
		Car innova = toyotaFactory.createCar("Innova");
		innova.drive();
	}
}