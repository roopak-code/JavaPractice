package OopsPart2;

public interface UsBank {
	
	public void credit();
	public void debit();
	public void transferMoney();
	
	int min_bal=100;
	
	/*
	 * only method declaration with no body
	we can declare the variables and are by default static in nature
	variable values can't be changed
	no static method in interfaces
	No main method in Interface
	we cannot create the objects
	Interface is abstract in nature means cannot be instantiated
	Variables value will not be changed, its final or constant in nature
	*/
}
