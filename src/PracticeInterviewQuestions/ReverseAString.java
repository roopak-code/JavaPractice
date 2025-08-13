package PracticeInterviewQuestions;

public class ReverseAString {

	public static void main(String[] args) {

		// Approach 1
		String s = "welcome";
		String rev = "";

		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}

		System.out.println(rev);

		// Approach 2

		String sr = "welcome";

		String rs = "";

		char arr[] = sr.toCharArray();

		for (int i = sr.length() - 1; i >= 0; i--) {
			rs = rs + arr[i];
		}

		System.out.println(rs);

		// Approach 3 - Using built in methods

		StringBuffer pq = new StringBuffer("Selenium");

		System.out.println(pq);
		System.out.println(pq.reverse());

		// Approach 3 - Using built in methods

		StringBuilder p = new StringBuilder("Selenium");

		System.out.println(p);
		System.out.println(p.reverse());

	}
}
