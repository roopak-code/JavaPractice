package OopsConcepts;

public class Test {
	
	
	// Class Variables
	int model;
	String wheels;
	
	public static void main(String[] args) {
		
		Test abc=new Test();
		Test def=new Test();
		Test ghi=new Test();
		
		abc.model=2024;
		abc.wheels="4 Wheels";
		
		def.model=2023;
		def.wheels="3 Wheels";
		
		ghi.model=2022;
		ghi.wheels="2 Wheels";
		
		System.out.println("Before Assigning the Values");
		
		System.out.println(abc.model);
		System.out.println(abc.wheels);
		
		System.out.println(def.model);
		System.out.println(def.wheels);
		
		System.out.println(ghi.model);
		System.out.println(ghi.wheels);
		
		System.out.println("After Shifting the Values");
		
		abc=def;
		def=ghi;
		ghi=abc;
		
		abc.model=2;
		System.out.println(abc.model);
		ghi.model=6;
		System.out.println(abc.model);
		
		
	}

}
