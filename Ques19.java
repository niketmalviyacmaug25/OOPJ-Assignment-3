class BankAccount{
	public int accountNumber;
	public String accountHolder;
	public int balance;
	BankAccount(int accountNumber,String accountHolder,int balance){
		this.accountNumber=accountNumber;
		this.accountHolder=accountHolder;
		this.balance=balance;
	}
	void displayBaalance(){
		System.out.println(accountHolder+" "+accountNumber+" "+balance);
	}
}
class SavingAccount extends BankAccount{
	public float interestRate;
	SavingAccount(int accountNumber,String accountHolder,int balance,float interestRate){
		super(accountNumber,accountHolder,balance);
		this.interestRate=interestRate;
	}
	void calculateInterest(){
		float Interest=balance*(interestRate/100);
		System.out.println(accountHolder+"-> Balance="+balance+", Interest="+Interest);
	}
}

class CurrentAccount extends BankAccount{
	public int OverDraft;
	CurrentAccount(int accountNumber,String accountHolder,int balance,int OverDraft){
		super(accountNumber,accountHolder,balance);
		this.OverDraft=OverDraft;
	}
	void checkOverdraft(){
		System.out.println(accountHolder+"-> Balance="+balance+", overdraftLimit="+OverDraft);
	}
}

class Ques19{
	public static void main(String[] args){
		SavingAccount sa=new SavingAccount(101,"Ramesh",5000,5);
		CurrentAccount ca=new CurrentAccount(102,"Anita",2000,1000);
		sa.displayBaalance();
		sa.calculateInterest();
		ca.checkOverdraft();
	}
}