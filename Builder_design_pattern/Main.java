class Car{
    String brand;
    int cost;
    int seats;
    String color;
    boolean sunroof;
    Car(CarBuilder builder){
        this.brand = builder.brand;
        this.cost = builder.cost;
        this.seats = builder.seats;
        this.color = builder.color;
        this.sunroof = builder.sunroof;
    }
    
    public static class CarBuilder{
        private String brand = "Default";
        private int cost = 100;
        private int seats = 4;
        private String color = "Black";
        private boolean sunroof = false;
        
        public CarBuilder setBrand(String brand){
            this.brand = brand;
            return this;
        }
        public CarBuilder setCost(int cost){
            this.cost = cost;
            return this;
        }
        public CarBuilder setSeats(int seats){
            this.seats = seats;
            return this;
        }
        public CarBuilder setColor(String color){
            this.color = color;
            return this;
        }
        public CarBuilder SetSunroof(boolean sunroof){
            this.sunroof = sunroof;
            return this;
        }
        public Car build(){
            return new Car(this);
        }
    }
}



public class Main
{
	public static void main(String[] args) {
	    Car.CarBuilder builder = new Car.CarBuilder();
		Car car1 = builder.setBrand("Tata")
		                         .setColor("Brown")
		                         .setSeats(6)
		                         .setCost(100000)
		                         .SetSunroof(true)
		                         .build();
		 System.out.println(car1.brand);
		 System.out.println(car1.color);
	}
}