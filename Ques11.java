class Account{
	public int accountNo;
	public int balance;
	Account(int accountNo,int balance){
		this.accountNo=accountNo;
		this.balance=balance;
	}
}

class SavingAccount extends Account{
	public float intrestRate;
	SavingAccount(int accountNo,int balance,float intrestRate){
		super(accountNo,balance);
		this.intrestRate=intrestRate;
	}
	//getter
	public int getAccount(){
		return accountNo;
	}
	public int getBalance(){
		return balance;
	}
	public float getintrest(){
		return intrestRate;
	}
	
}
class CurrentAccount extends Account{
	public int overdraftLimit;
	CurrentAccount(int accountNo,int balance,int overdraftLimit){
		super(accountNo,balance);
		this.overdraftLimit=overdraftLimit;
	}
	//getter
	public int getAccount(){
		return accountNo;
	}
	public int getBalance(){
		return balance;
	}
	public int getDraft(){
		return overdraftLimit;
	}
}

class Ques11{
	public static void main(String[] args){
		SavingAccount sa= new SavingAccount(101,5000,5.0f);
		CurrentAccount ca=new CurrentAccount(102,10000,2000);
		System.out.println("Saving->"+sa.getAccount()+", Balance="+sa.getBalance()+", Intrest="+sa.getintrest()+"%");
		System.out.println("Current->"+ca.getAccount()+", Balance="+ca.getBalance()+", Overdraft="+ca.getDraft());
	}
}