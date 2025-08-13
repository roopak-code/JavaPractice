package JavaBasics;

public class LoopsConcept {

	public static void main(String[] args) {
		
		//while loop
		//disadvantage of while loop is it will generate infinite loop if we don't give incremental or decremental part
		
		int a=1; // initializing
		while(a<=10) {// condition
			System.out.println(a);
			a++;// incremental or decremental	
		}
		
		System.out.println("-----------");
		// a++ = a+1
		
		//for loop
		for(int i=1; i<=10; i++) {
			System.out.println(i);
		}
		
		for (int c=2; c<=10;c+=2) {
			System.out.println(c);
		}
		
		// Do While Loop and will provide first  value as output
		
		int b=1;
		do {
			System.out.println(b);
			b++;
		}while (b<=10);
		
		for (int d=1; d<=10;d++) {
			
			if (d==6) {
				break;
			}
			System.out.println(d);
		}
		
for (int d=1; d<=10;d++) {
			
			if (d==6) {
				continue;
			}
			System.out.println(d);
		}
		

	}

}
