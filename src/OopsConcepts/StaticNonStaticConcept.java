package OopsConcepts;

public class StaticNonStaticConcept {

	String name="Tom"; // Non Static Global Variable
	static int age=25; // Static Global Variable
	
	public static void main(String[] args) {
		
		//Static methods & variables can be called directly

		sum();
		StaticNonStaticConcept.sum();
		
		System.out.println(age);
		System.out.println(StaticNonStaticConcept.age);
		
		StaticNonStaticConcept obj=new StaticNonStaticConcept();
		
		System.out.println(obj.name);
		obj.sendMail();
		
		obj.sum();
		
		
	}
	
	public void sendMail() {
		System.out.println("mail method");
	}
	
	public static void sum() {
		System.out.println("sum method");
	}


}
