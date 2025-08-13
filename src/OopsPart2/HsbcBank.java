package OopsPart2;

public class HsbcBank implements UsBank,BrazilBank{// We are achieving multiple inheritance
	
	// Is a relationship
	
	//If a class is implementing a interface, then its mandatory to define/override all the methods of a Interface

	
	public void credit() {
		System.out.println("Hsbc Credit");
		
	}

	
	public void debit() {
		System.out.println("Hsbc debit");
		
	}


	public void transferMoney() {
		System.out.println("Hsbc transferMoney");
		
	}
	
	public void carLoan() {
		System.out.println("Hsbc car Loan");
		
	}
	
	public void educationLoan() {
		System.out.println("Hsbc Education Loan");
		
	}


	
	public void mutualFund() {
		System.out.println("Hsbc Mutual Funds");
		
	}
	

}
