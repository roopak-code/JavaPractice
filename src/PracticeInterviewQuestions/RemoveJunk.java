package PracticeInterviewQuestions;

public class RemoveJunk {

	public static void main(String[] args) {
		
		
		String s="latin String 457415474 #$%^&&&";
		
		// Regular Expression: [^a-zA-Z0-9]
		
		System.out.println();
		
		String st=s.replaceAll("[^a-zA-Z0-9]", "");
		
		System.out.println(st);
		
		

	}

}
