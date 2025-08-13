package JavaBasics;

public class FindDuplicatesInArray {

	public static void main(String[] args) {
		

		 int a[]={1,2,3,4,5,1,8,1,4,5,9};
		 
		 int num=4;
		 int count=0;
		 
		 for (int value:a)
			 if (value==num) {
				 count++;
			 }
		 System.out.println(count);

	}

}
