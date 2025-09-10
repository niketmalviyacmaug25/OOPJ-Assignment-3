class BankAccount{
	private double balance;
	public void withdraw(double amount){
		if(amount<=balance){
			balance-=amount;
			System.out.println("Withdraw="+balance);
		}else{
			System.out.println("Amount is greater then balance ");
		}
	}
	public void deposit(double amount){
		if(amount>0){
			balance=amount+balance;
			System.out.println("deposit= "+amount);
		}else{
			System.out.println("Input valid amount");
		}
		
		
	}
	public void cbalance(){
		System.out.println("The current balance is : "+balance);
		
	}
	//getter
	public double getBalance(){
		return balance;
	}
	
}
class Ques1{
	public static void main(String[] args){
		BankAccount b1=new BankAccount();
		b1.deposit(50000.00);
		b1.withdraw(5000.00);
		b1.cbalance();
	}
}