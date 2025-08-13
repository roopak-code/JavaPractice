package OopsConcepts;

public class LocalGlobalVaraiables {

	//Class or Instance Variables - These will be available for all the functions in a class
	String name="Harry";
	int age=27;
	
	public static void main(String[] args) {
		int i=10; // Local Variables
		
		System.out.println(i);
		
		LocalGlobalVaraiables obj=new LocalGlobalVaraiables(200,100);
		obj.display();
		
		String s = obj.name;
		System.out.println(s);
	}

	public void sum() {
		int i=15;
		int j=25;
	
	}
	
	int x,y;
	
	LocalGlobalVaraiables(int x, int y){
		this.x=x;
		this.y=y;
	}
	
	void display() {
		System.out.println(x-y);
	}
}
