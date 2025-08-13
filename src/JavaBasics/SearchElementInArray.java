package JavaBasics;

public class SearchElementInArray {

	public static void main(String[] args) {
		
		 int a[]={1,2,3,4,5};
		 
		 int search_element=1;
		 
		 boolean status=false; // false-not found, true -found
		 
		 for(int i=0;i<a.length;i++) {
			 if (a[i] == search_element) {
				 System.out.println("Element Found");
				 status=true;
				 break;
			 }			 
		 }
		 if (status==false) {
			 System.out.println("Element Not Found");
		 }

	}

}
