class Vehicle{
	void display(){
		System.out.println("Vehicle speed unknown;");
	}
	
}
class car extends Vehicle {
	@Override
	void display(){
		System.out.println("Car speed  120 km/h");
	}
}

class Bike extends Vehicle{
	@Override
	void display(){
		System.out.println("Bike speed 80km/h");
	}
}

class Ques17{
	public static void main(String[] args){
		Vehicle c=new car();
		Vehicle b=new Bike();
		c.display();
		b.display();
	}
}