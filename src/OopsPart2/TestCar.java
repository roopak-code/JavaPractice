package OopsPart2;

public class TestCar {

	public static void main(String[] args) {
		
		
		// static Polymorphism or compile time polymorphism
		Bmw b= new Bmw();
		
		b.start();
		b.stop();
		b.theftProtect();
		b.reFuel();
		b.engine();
		
		car c=new car();
		
		c.start();
		c.stop();
		c.reFuel();
		
		// This is called Top Casting
		car d=new Bmw(); // Child class object can be referred by parent class reference variable -- dynamic polymorphism or run time polymorphism
		// here d can access only parent class methods or variables
		d.start();
		d.stop();
		d.reFuel();
		
		// Down Casting
		
		//Bmw e=(Bmw) new car();// Class Cast exception
			

	}

}
