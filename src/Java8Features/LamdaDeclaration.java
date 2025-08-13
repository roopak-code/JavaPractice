package Java8Features;

public class LamdaDeclaration {

	public static void main(String[] args) {
	
		
//		WebPage w1=new WebPage(){
//		
//		@Override
//		public void header(String value) {
//			System.out.println("HI " + value);
//		}
//				
//	};
		
		WebPage w1 = (value) -> System.out.println("HI " + value);
//	
	w1.header("Google");

}
}
