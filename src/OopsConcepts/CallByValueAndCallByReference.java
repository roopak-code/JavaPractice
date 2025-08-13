package OopsConcepts;

public class CallByValueAndCallByReference {
	
	int p,q;

	public static void main(String[] args) {

		CallByValueAndCallByReference obj=new CallByValueAndCallByReference();
		
		int x=9;
		int y=8;
		
		obj.test(x,y); // call by value or pass by value
		
		obj.p=40;
		obj.q=20;
		
		obj.swap(obj);
		// after swap
		System.out.println(obj.p);
		System.out.println(obj.q);
		
	}
	
	public int test(int a, int b) {
		int c=a+b;
		return c;
		
	}
	
	// call by reference
	
	public void swap(CallByValueAndCallByReference t) {
		
		int temp;
		temp=t.p;
		t.p=t.q;
		t.q=temp;
		
		
	}

}
