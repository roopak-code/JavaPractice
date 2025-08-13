package OopsPart2;

public class TestBank {

	public static void main(String[] args) {
		
		System.out.println(UsBank.min_bal);
		
		
		HsbcBank bank=new HsbcBank();
		
		bank.credit();
		bank.debit();
		bank.transferMoney();
		bank.carLoan();
		bank.educationLoan();
		bank.mutualFund();
		
		UsBank b=new HsbcBank();
		b.credit();
		b.debit();
		b.transferMoney();
	

	}

}
