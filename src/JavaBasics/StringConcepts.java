package JavaBasics;

public class StringConcepts {

	public static void main(String[] args) {
		
	String s="Welcome";
	
	String r=new String("Hello");
	
	System.out.println(s);
	System.out.println(r);
	
	// Length of a String or number of characters
	
	System.out.println(s.length());
	System.out.println(r.length());
	
	// concat() - joining strings
	
	String s1="Automation";
	
	System.out.println(r+s);
	
	System.out.println(r.concat(s));
	
	System.out.println(r+s+s1);
	System.out.println(r.concat(s).concat(s1));
	
	// trim - remove spaces right and left side
	
	String p="   Java   ";
	
	System.out.println(p.length());
	System.out.println(p);
	System.out.println(p.trim());
	System.out.println(p.trim().length());
	
	//charAt() - returns character from a string based on index
	
	System.out.println(s.charAt(5));
	System.out.println(s.charAt(0));
	
	// contains() - check if a specified characters or string present in actual String
	
	String S2="Java Automation";
	String S3 ="Java";
	
	System.out.println(S2.contains(S3));
	
	// equals(), equalsIgnoreCase()
	String S4="Welcome";
	String S5="welcome";
	
	System.out.println(S4.equals(S5));
	System.out.println(S4.equalsIgnoreCase(S5));
	
	// replace() - replace single/multiple sequence of characters
	
	System.out.println(S4.replace('W','P'));
	
	String S6="Welcome to my world";
	
	System.out.println(S6.replace("world","Java Training" ));
	
	// substring() - extract substring from the main string
	
	String q="Selenium";
	
	System.out.println(q.substring(0,1));
	System.out.println(q.substring(3,4));
	
	// toUpperCase or toLowerCase
	
	System.out.println(q.toLowerCase());
	System.out.println(q.toUpperCase());
	
	// split() - to split the string into multiple parts based on delimeter
	
	String o="abc@gmail.com";
	
	System.out.println(o.substring(0,3));
	
	String g[]=o.split("@");
	
	System.out.println(g[0]);
	System.out.println(g[1]);
	
	String y="$15,20,536";
	
	System.out.println(y.replace("$", "").replaceAll(",", ""));
	

	String sa="welcome";
	String sb="welcome";
	
	System.out.println(sa==sb);
	System.out.println(sa.equals(sb));
	
	String sc=new String("Welcome");
	String sd=new String("Welcome");
	
	System.out.println(sc==sd);
	System.out.println(sc.equals(sd));
	
	
 
	}

}
